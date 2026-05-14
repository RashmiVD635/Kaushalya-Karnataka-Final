import kotlin.js.Promise

@JsModule("firebase-admin")
@JsNonModule
external object admin {
    fun initializeApp(): dynamic
    fun firestore(): FirestoreAdmin
    fun messaging(): Messaging
}

external interface FirestoreAdmin {
    fun collection(path: String): CollectionReference
}
external interface CollectionReference {
    fun doc(path: String): DocumentReference
    fun where(fieldPath: String, opStr: String, value: Any): Query
}
external interface Query {
    fun get(): Promise<QuerySnapshot>
}
external interface QuerySnapshot {
    val docs: Array<DocumentSnapshotAdmin>
}
external interface DocumentReference {
    fun set(data: dynamic, options: dynamic): Promise<dynamic>
    fun get(): Promise<DocumentSnapshotAdmin>
}
external interface DocumentSnapshotAdmin {
    val exists: Boolean
    fun data(): dynamic
}
external interface Messaging {
    fun send(payload: dynamic): Promise<dynamic>
}

@JsModule("firebase-functions")
@JsNonModule
external object functions {
    val firestore: FirestoreFunctions
}

external interface FirestoreFunctions {
    fun document(path: String): DocumentBuilder
}
external interface DocumentBuilder {
    fun onWrite(handler: (Change, dynamic) -> dynamic): dynamic
    fun onUpdate(handler: (Change, dynamic) -> dynamic): dynamic
}
external interface Change {
    val before: DocumentSnapshotAdmin
    val after: DocumentSnapshotAdmin
}

val initialized = admin.initializeApp()
val db = admin.firestore()
val messaging = admin.messaging()

val updateRepairStats = functions.firestore
  .document("repair_history/{entryId}")
  .onWrite { change, _ ->
    val entryData = if (change.after.exists) change.after.data() else change.before.data()
    if (entryData == undefined || entryData == null || entryData.workerId == undefined) {
        null
    } else {
        val workerId = entryData.workerId as String

        db.collection("repair_history")
          .where("workerId", "==", workerId)
          .get()
          .then<dynamic> { historySnapshot ->
              var totalJobs = 0
              var totalLabour = 0.0
              var totalValue = 0.0
              
              val deviceTypeCounts = js("{}")
              val partsCounts = js("{}")
              
              for (doc in historySnapshot.docs) {
                  val data = doc.data()
                  totalJobs++
                  if (data.labourCost != undefined && data.labourCost != null) {
                      totalLabour += (data.labourCost as Number).toDouble()
                  }
                  if (data.totalCost != undefined && data.totalCost != null) {
                      totalValue += (data.totalCost as Number).toDouble()
                  }
                  
                  if (data.deviceType != undefined && data.deviceType != null) {
                      val dt = data.deviceType as String
                      if (deviceTypeCounts[dt] == undefined) {
                          deviceTypeCounts[dt] = 0
                      }
                      deviceTypeCounts[dt] = (deviceTypeCounts[dt] as Int) + 1
                  }
                  
                  if (data.partsUsed != undefined && data.partsUsed != null && js("Array.isArray(data.partsUsed)")) {
                      val parts = data.partsUsed as Array<String>
                      for (part in parts) {
                          if (partsCounts[part] == undefined) {
                              partsCounts[part] = 0
                          }
                          partsCounts[part] = (partsCounts[part] as Int) + 1
                      }
                  }
              }
              
              val avgJobValue = if (totalJobs > 0) (totalValue / totalJobs) else 0.0
              
              var mostRepairedDevice = ""
              var maxDeviceCount = 0
              val deviceEntries = js("Object.entries")(deviceTypeCounts) as Array<Array<dynamic>>
              for (entry in deviceEntries) {
                  val count = entry[1] as Int
                  if (count > maxDeviceCount) {
                      maxDeviceCount = count
                      mostRepairedDevice = entry[0] as String
                  }
              }
              
              var mostUsedComponent = ""
              var maxPartCount = 0
              val partEntries = js("Object.entries")(partsCounts) as Array<Array<dynamic>>
              for (entry in partEntries) {
                  val count = entry[1] as Int
                  if (count > maxPartCount) {
                      maxPartCount = count
                      mostUsedComponent = entry[0] as String
                  }
              }
              
              val statsUpdate = js("{}")
              val repairStats = js("{}")
              repairStats.totalJobs = totalJobs
              repairStats.totalLabourEarned = totalLabour
              repairStats.avgJobValue = avgJobValue
              repairStats.mostRepairedDevice = mostRepairedDevice
              repairStats.mostUsedComponent = mostUsedComponent
              repairStats.lastUpdatedMillis = js("Date.now()")
              
              statsUpdate.repairStats = repairStats
              
              val mergeOpt = js("{ merge: true }")
              db.collection("users").doc(workerId).set(statsUpdate, mergeOpt)
          }
          null
    }
  }

val onCertVerified = functions.firestore
  .document("certifications/{certId}")
  .onUpdate { change, _ ->
    val before = change.before.data()
    val after = change.after.data()
    
    val beforeVerified = if (before.isVerifiedByAdmin != undefined) before.isVerifiedByAdmin as Boolean else false
    val afterVerified = if (after.isVerifiedByAdmin != undefined) after.isVerifiedByAdmin as Boolean else false
    
    if (!beforeVerified && afterVerified) {
        val workerId = after.workerId as String
        db.collection("users").doc(workerId).get().then<dynamic> { userDoc ->
            if (!userDoc.exists) {
                console.log("User doc not found for worker:", workerId)
            } else {
                val userData = userDoc.data()
                val fcmToken = if (userData != undefined && userData != null && userData.fcmToken != undefined) userData.fcmToken as String else null
                
                if (fcmToken == null) {
                    console.log("No FCM token available for worker:", workerId)
                } else {
                    val payload = js("{}")
                    val notification = js("{}")
                    notification.title = "🏆 Certification Verified!"
                    notification.body = "Congratulations! Your " + after.name + " certification has been verified by our admins."
                    payload.notification = notification
                    payload.token = fcmToken
                    
                    messaging.send(payload).then<dynamic> { res ->
                        console.log("Verification notification sent to:", workerId)
                        res
                    }.catch { error: dynamic ->
                        console.error("Error sending notification:", error)
                        error
                    }
                }
            }
        }
    }
    null
  }

// Export the functions to CommonJS modules so Firebase can pick them up
fun main() {
    js("exports.updateRepairStats = updateRepairStats;")
    js("exports.onCertVerified = onCertVerified;")
}
