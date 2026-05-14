#!/bin/sh
git filter-branch -f --env-filter '
if [ "$GIT_AUTHOR_NAME" = "Yogishhh" ]; then
    export GIT_AUTHOR_NAME="RashmiVD635"
    export GIT_AUTHOR_EMAIL="RashmiVD635@users.noreply.github.com"
fi
if [ "$GIT_COMMITTER_NAME" = "Yogishhh" ]; then
    export GIT_COMMITTER_NAME="RashmiVD635"
    export GIT_COMMITTER_EMAIL="RashmiVD635@users.noreply.github.com"
fi
' -- --all
