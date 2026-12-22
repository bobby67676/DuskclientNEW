#!/usr/bin/env bash
# Publishes files (logs, screenshots) to the "ci-log" branch so they can be inspected
# without the Actions artifacts API:  git fetch origin ci-log && git show origin/ci-log:<path>
# usage: ci-publish.sh <label> <path> [path...]
set -euo pipefail

label="$1"; shift

git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"

branch="ci-log-${label}"
git checkout -B "$branch"

mkdir -p "ci-logs/${label}"
for path in "$@"; do
	if [ -e "$path" ]; then
		cp -r "$path" "ci-logs/${label}/"
	fi
done

git add -f ci-logs

if git diff --cached --quiet; then
	echo "nothing to publish"
	exit 0
fi

git commit -q -m "ci: ${label} (${GITHUB_SHA:-local})"
git push -f "https://x-access-token:${GITHUB_TOKEN}@github.com/${GITHUB_REPOSITORY}.git" "$branch"
