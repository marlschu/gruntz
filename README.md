# gruntz.

A small, local-only savings tracker: money in the drawer, pots, goals,
in/out graph, JSON backup. No account, no network, no ads.

Kotlin + Jetpack Compose. Package ID: `de.marlschu.gruntz`.

## Install / update with Obtainium

1. Install [Obtainium](https://github.com/ImranR98/Obtainium).
2. Add app → source URL: `https://github.com/marlschu/gruntz`
3. Obtainium watches this repo's GitHub Releases and installs new
   `gruntz-vX.Y.Z.apk` builds over the existing app, data intact.

## Releasing

Bump `versionCode` / `versionName` in `app/build.gradle.kts`, then push a
matching tag:

```sh
git tag v0.1.0
git push origin v0.1.0
```

GitHub Actions builds a signed `assembleRelease` APK and attaches it to a
GitHub Release. The workflow fails if the tag and `versionName` differ.

Required repository secrets:

- `GRUNTZ_KEYSTORE_BASE64` — the release keystore, base64-encoded
- `GRUNTZ_KEYSTORE_PASSWORD`
- `GRUNTZ_KEY_ALIAS`
- `GRUNTZ_KEY_PASSWORD`

## Signing key — back it up

The release keystore is generated once and used for every version forever.
Android only installs an update over the existing app if the package ID and
signing key match and `versionCode` is higher. **If the keystore or its
password is lost, in-place updates become impossible** and the app would
have to be reinstalled from scratch. Keep an offline backup of the keystore
file and its passwords outside this repo. The keystore itself is never
committed (see `.gitignore`); CI receives it only as a secret.
