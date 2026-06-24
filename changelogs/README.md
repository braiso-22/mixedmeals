# Changelogs

One file per release, named by its version number: `changelogs/<version>.md`
(e.g. `0.1.0.md`). The contents of each file are the release notes for that
version.

These files are the **source of truth** for releases: when a `v<version>` tag is
pushed, the `release` workflow publishes a GitHub Release whose body is taken
from `changelogs/<version>.md`.

## Adding a new version

1. Create `changelogs/<new-version>.md` describing what changed since the
   previous file in this folder (use the most recent one as a reference to
   compare against).
2. Bump `mod_version` in `gradle.properties` to match.
3. Tag and push: `git tag v<new-version> && git push origin v<new-version>`.
