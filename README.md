# Expedia patches for Morphe

Patches for the [Expedia](https://play.google.com/store/apps/details?id=com.expedia.bookings) Android app
(`com.expedia.bookings`), applied with [Morphe](https://morphe.software). No root needed.

They:

- **stop the trackers**: AppsFlyer, Quantum Metric session recording, Datadog, Firebase and Google Analytics,
  Crashlytics, Firebase Performance, Facebook app events and Google Engage;
- **answer Expedia's cookie questions with no**: "performance" and "social media" always, and "marketing" too if
  you want;
- **remove permissions** the app doesn't need: phone state, the advertising ID, and if you want the microphone
  and calendar;
- **allow screenshots** on checkout, payment and car rental pages, so you can keep your own copy of a price or a
  booking;
- **take out the nags**: the Google Play rating prompt, the Play Store update prompt and the Qualtrics surveys.

Works with Expedia **2026.46.0** on Android 10 or newer.

> **Status: first release, tested by patching only.** Every patch applies to Expedia 2026.46.0 and the patched
> code has been checked, but the patched app hasn't been run on a phone yet. Before you rely on it for a real
> booking, try it with your account and check that searching and checkout work. Please
> [open an issue](https://github.com/JC3901/expedia-patches/issues) if something breaks.

## Install

1. Install Morphe Manager from [morphe.software](https://morphe.software).
2. Add this repository as a patch source: open
   [this link](https://morphe.software/add-source?github=JC3901/expedia-patches) on your phone, or in Morphe
   Manager add `https://github.com/JC3901/expedia-patches` as a source.
3. Download **Expedia 2026.46.0** as an **APKM** bundle from
   [APKMirror](https://www.apkmirror.com/apk/expedia/expedia-hotels-flights-cars/) (pick the bundle, not a
   single APK). Pick the file in Morphe Manager.
4. Morphe Manager patches with the patches that are on by default. To pick others, such as **Decline marketing
   consent**, first turn on Settings > **Expert mode** in Morphe Manager; you then choose the patches before
   patching.
5. Uninstall the Play Store version of Expedia first. The patched app is signed with a different key, so
   Android won't install it over the original.
6. Tap Install. If Google Play Protect says it hasn't seen the app before, tap **More details** and
   **Install without scanning**.

## Updating

- **New patches:** when this repository has a new version, Morphe Manager shows an update for the source. Patch
  the same Expedia file again and install it over the patched app. No need to uninstall.
- **New Expedia version:** the patched app doesn't update from the Play Store. Wait until this page lists the
  new version as supported, then patch that version. Patches for one version often still apply to the next
  (Morphe Manager marks it as experimental), but that isn't guaranteed.

## Patches

| Patch | On by default | What it does |
| --- | --- | --- |
| Block tracking | Yes | Stops AppsFlyer, Quantum Metric, Datadog, Firebase and Google Analytics, Crashlytics, Firebase Performance, Facebook app events and Google Engage. Answers the "performance" and "social media" cookie questions with no and removes the advertising ID permissions. |
| Decline marketing consent | No | Answers the "targeting" (marketing) cookie question with no. Push notifications may stop (see below). |
| Remove unneeded permissions | Yes | Removes phone state access. |
| Remove microphone access | No | Removes the microphone permission. Voice features stop working. |
| Remove calendar access | No | Removes calendar access. "Add to calendar" stops working. |
| Allow screenshots | Yes | Allows screenshots and screen recording on the pages that block them. |
| Disable rating and update prompts | Yes | No "Rate this app" prompt and no Play Store update prompt. |
| Hide surveys | Yes | No Qualtrics feedback surveys. |

### Block tracking

Expedia asks its consent manager (OneTrust, the app's privacy preferences) before it starts most trackers.
Outside the EU the answer is usually yes. This patch makes the answer **no** for the "performance" and "social
media" categories, wherever you are and whatever you picked. Expedia's own code then switches those trackers
off, the same as when you decline in the EU. On top of that, it switches some trackers off directly:

- **AppsFlyer** (install attribution and marketing events, with your device ID as customer ID) is never set up
  or started. Links from AppsFlyer marketing campaigns no longer open a specific page in the app.
- **Quantum Metric**, which records your taps, scrolls and screens for session replay, never starts.
- **Datadog** (performance monitoring of every screen and network call, tagged with your device ID) is never set
  up, so its calls do nothing.
- **Firebase and Google Analytics, Crashlytics, Firebase Sessions and Firebase Performance** are switched off in
  the app's manifest, so the app can't turn them back on. Google's data transport backend for Firebase logs is
  removed.
- **Facebook SDK**: no automatic app events and no advertiser ID. The SDK is still set up, always as "not
  consented".
- **Google Engage** doesn't publish your recent searches and trips to Google (the "continue" cards in the Play
  Store and on the home screen).
- **Advertising**: the advertising ID and ad services permissions are removed, and the app is told ads
  personalisation isn't allowed.

Left alone on purpose: sign-in, payment, Klarna/Affirm, captcha and Expedia's anti-fraud checks (the "trust
widget" and Arkose). Blocking those could stop you signing in or booking.

### Decline marketing consent

Off by default. Answers the "targeting" cookie question with no as well: Salesforce marketing, the marketing
analytics cookie and the Facebook SDK's tracking stay off. **Expedia ties push notification sign-up to this
consent**, so with this patch you may get no push notifications. Your trips still update in the app and by
email.

### Remove unneeded permissions

Removes `READ_PHONE_STATE`, which only device fingerprinting code reads (network type and phone details). That
code checks for the permission first, and the app never asks you for it, so nothing you use changes. Also
removes `READ_PRIVILEGED_PHONE_STATE`, which a store app can never get anyway.

### Allow screenshots

The web checkout, payments, flight checkout, activities checkout and car rental pages mark their window as
secure, so screenshots and recordings come out black. The patch finds every place in the app that sets this flag
and takes it out. Other window settings are left as they were.

### Disable rating and update prompts

The Google Play "Rate this app" card never appears, and the app doesn't check the Play Store for updates. A
patched app can't update from the Play Store anyway; update by patching a newer version.

### Hide surveys

The app never shows Qualtrics feedback surveys ("How was your experience?") over its screens.

## Known limitations

These come from the patched app being signed with a different key than Expedia's, not from the patches:

- **Google sign-in and Facebook sign-in may not work.** Use email sign-in.
- **Maps may be blank**, because Expedia's Google Maps key is tied to Expedia's own signature.
- **Push notifications may not arrive**, for the same reason.
- **Google Pay** in checkout may not be offered.

Expedia also runs anti-fraud checks that these patches leave on. A new install with a different signature might
make Expedia ask for extra verification (a code by email, or a captcha).

## Not done yet

Expedia builds its search results and hotel pages from its servers (server-driven UI). Patches like these need
testing on a phone first:

- hide sponsored hotels in search results and on the home screen;
- hide scarcity and pressure messages ("Only 2 rooms left", "Booked 10 times today");
- compare the price with the hotel's own website, and watch prices.

## Building

You need JDK 21 and a GitHub token with `read:packages` (Morphe's Gradle plugin and patcher are on GitHub
Packages; see the [Morphe docs](https://github.com/MorpheApp/morphe-documentation)).

```bash
GITHUB_ACTOR=<you> GITHUB_TOKEN=<token> ./gradlew :patches:buildAndroid
```

The bundle is written to `patches/build/libs/patches-<version>.mpp`. It is signed when `morphe-signing.key` is in
the project folder or `MORPHE_SIGNING_KEY` is set; the public key is [morphe-signing.pub](morphe-signing.pub).

To release, run the **Release** workflow under Actions with the new version number. It builds and signs the
bundle (with the `MORPHE_SIGNING_KEY` repository secret), creates a GitHub release and updates
`patches-bundle.json`, which Morphe Manager reads.

To test a bundle against an APKM with the [Morphe CLI](https://github.com/MorpheApp/morphe-cli):

```bash
java -jar morphe-cli.jar patch --patches=patches/build/libs/patches-1.0.0.mpp -o expedia-patched.apk expedia.apkm
```

## Credits and licence

The structure of this project and a few helpers (`MethodLookup.kt`, the permissions and tracking manifest code)
are adapted from [JoFSlash/morphe-patches](https://github.com/JoFSlash/morphe-patches), the Booking.com patches
these are modelled on.

GPLv3, see [LICENSE](LICENSE). Not affiliated with Expedia or with the Morphe project.
