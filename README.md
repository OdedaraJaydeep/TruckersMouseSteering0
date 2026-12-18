# Truckers of Europe 3 Mouse Steering — experimental prototype

Target: Android 13 / PixelOS. This is an **experimental source project**, not a tested or guaranteed game mapper.

## Build an APK without Android Studio
1. Create a GitHub repository and upload the contents of this folder.
2. Open the repository's **Actions** tab.
3. Run **Build experimental APK** (or push to `main`).
4. Open the completed workflow run and download the `TruckersMouseSteering-debug-apk` artifact.
5. Extract the artifact to obtain `app-debug.apk`, then install it on your phone.

## Phone setup
1. Install and open the APK.
2. Tap **Enable accessibility service** and enable “Mouse Steering (Experimental)”.
3. Return to the app and grant **Allow display over other apps**.
4. Tap **Start floating steering pad**.
5. Open the game. Move the mouse horizontally while its pointer is over the floating pad.

## Limitations
- The pad only reacts to mouse hover events delivered to its own overlay. It is not a global mouse listener.
- It sends short accessibility swipe gestures near the lower part of the screen. The game may ignore them, interpret them incorrectly, or behave inconsistently.
- The overlay can obstruct game controls. This prototype does not map mouse buttons, does not provide a full steering wheel, and has not been tested on PixelOS or Truckers of Europe 3.
- Android permissions do not guarantee cross-app input injection. Use at your own risk.
