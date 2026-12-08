# Lunexa Android build

This branch is configured to build the Android debug and release APKs with GitHub Actions.

Workflow: [Android CI](../actions/workflows/android.yml)

The debug artifact is published as `lunexa-debug-apks` after the checks and `assembleDebug` step succeed. The release artifact is published as `lunexa-release-apks`.

This build uses the existing project's application ID and signing configuration. A debug APK is suitable for testing; a distributable signed release requires the project's release signing setup.
