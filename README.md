# sim-shop-faces — enrol and identify for subscribers

![platform](https://img.shields.io/badge/platform-Android-3DDC84) ![language](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![minSdk](https://img.shields.io/badge/minSdk-24-blue) ![license](https://img.shields.io/badge/license-MIT-green)

## What's new

**0.1.0** — first cut

- Enrol and identify entirely on the device
- Quality and duplicate checks on enrolment
- Liveness-gated 1:N search
- Delete one or clear everything

**Unreleased** — planned

- Edit name and note in place
- Search and page through the gallery
- Bulk import from a folder of photos
- Show the top three candidates, not only the best

## About

Keeps a small on-device gallery of subscribers: enrol someone once, then ask who is this for any photo. A retail agent activates a SIM by confirming the buyer is the person on the ID they presented.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

## Getting started

- [ ] Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Plug in an arm64 phone and run the `app` configuration.
- [ ] Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## Links

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.
