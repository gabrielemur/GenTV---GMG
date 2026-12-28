# Child viewing controls

TV version 3.7.12 / code 34 adds child viewing controls under **Control center → Child mode**.

## Setup and usage

1. On first entry, create and confirm a 4–8 digit parent PIN. Every subsequent visit requires verification, and leaving the settings screen re-locks it.
2. Select one or more managed video apps, choose the question type (math, English, or mixed) and difficulty level (1–6), and preview sample questions.
3. Choose a viewing interval of 5, 10, 15, or 20 minutes (default: **10 minutes**). Release builds do not include the 30-second test option; legacy configs with 30 seconds reset to 10 minutes on upgrade.
4. Enable the timer accessibility service and turn Child mode on. The screen must show that the service is connected and protection is active for automatic timing to run.
5. Foreground time accumulates while the screen is on and a managed app is in the foreground. Switching between managed apps continues the timer; leaving them or entering standby pauses it. Pausing playback inside a player may still count toward the timer.
6. When time expires, a quiz prompt appears automatically. Answering correctly lifts the current restriction. Repeated wrong answers trigger a cooldown period; parents can unlock with the PIN. Whether playback resumes automatically depends on the player.

There is no built-in master PIN. Keep the parent PIN safe, and do not rely on this feature as tamper-proof system parental control.

## Accessibility service and local ADB

On devices supporting legacy network ADB, the activation button can connect to the local loopback address to assist in enabling the accessibility service. Enable debugging first, accept Android's authorization prompt, and enter the port if it is not reported automatically. The app does not scan ports, start `adbd`, obtain root, or grant itself general `WRITE_SECURE_SETTINGS` permission. Existing accessibility services are preserved.

Pairing-only/TLS wireless debugging or vendor restrictions may prevent this method; in that case enable the service manually in system accessibility settings. Debugging can be turned off afterwards, though background killers, force-stops, updates, or firmware policies may disable the service again.

The service only reads foreground app state for managed apps and displays the quiz prompt; it does not upload questions, screen content, or installed app lists. Its local ADB key stays in private, backup-excluded storage; see [PRIVACY.md](../PRIVACY.md).

## Question bank and limitations

Math questions work offline. New English question drafts are preview-only until reviewed; production English prompts fall back to the reviewed pool. Grade levels (1–6) are difficulty references and do not guarantee curriculum coverage.

This feature is not tamper-proof system parental control. Force-stopping apps, system shortcuts, HDMI inputs, and third-party app behavior may bypass or interfere with limits. No generic Device Owner setup is provided.
