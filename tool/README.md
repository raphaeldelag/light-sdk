# Recorder (Light Phone III tool)

A reporter's voice-memo tool for the Light Phone III, built on the Light SDK.

- Record with the phone mic (`LightAudioRecorder`, AAC `.m4a`), review before saving, discard takes you don't want.
- **Marks**: tap the star during a take to drop a timestamped marker ("that's the quote"); tap a mark later to jump playback there.
- **Attribution**: after saving, pick what was agreed with the source (on record / background / off record); shown on the recording screen and tappable to change.
- **Transcripts**: transcribe on the Mac (e.g. Whisper) and upload `<name>.txt` next to the memo through Tool Manager; the recording screen's TRANSCRIPT line then opens it.
- Each recording carries a JSON **sidecar** (`<name>.json`: recorded-at, duration, label, consent, markers) that renames, deletes, and downloads together with the audio — so the terms and the moments survive the trip to your transcription pipeline.
- Give a memo a short label on the LP3 keyboard; the label is stored in the filename
  (`yyyyMMdd-HHmmss_label.m4a`), so files stay self-describing when pulled off the phone.
- List, play, scrub (15 s skips + touch seek), rename, delete.
- Recordings live in `files/shared/recordings/` (the SDK's `LightFileShare` directory) and are exposed to
  Tool Manager as "Recordings" (`tool-manager-provider`), so they come off the phone over the USB cable.
  The leaf is not backed up (`canBeBackedUp = false`): recordings can be interviews.
- Permission: `RECORD_AUDIO` only. The tool has no network or camera access.

## Build / run

```bash
scripts/target.sh emu          # or: scripts/target.sh phone   (sets serverPackage in tool/lighttool.toml)
./gradlew :tool:installDebug
```

For a real LP3, build a release APK, sign it with a key whose SHA-256 is in Tool Manager → Developer Keys,
and upload it in Tool Manager → Upload Tools.

## Get recordings onto your Mac

Real phone: connect the USB cable, open Tool Manager in the browser, pair, then Recorder → Recordings
and download. Save straight into encrypted storage, not Downloads, Desktop or iCloud.

Emulator/adb fallback (debug builds only):

```bash
scripts/pull_recordings.sh              # adb run-as pull -> ~/LightPhoneRecordings/
```

Files are plain `.m4a`; drop them into any transcription pipeline.

## Layout

- `RecordingRepository.kt` — filename scheme, slugging, list/rename/delete (unit-tested, no Android deps)
- `DurationStore.kt` — DataStore cache of durations for the list view
- `HomeScreen.kt` — list + record button (`@InitialScreen`)
- `RecordScreen.kt` — permission → ready → recording → review → saved (+ label)
- `DetailScreen.kt` — playback, seek, rename, delete, local transcript
- `LabelEditorScreen.kt` — LP3 keyboard text entry, returns the text as a screen result
- `ToolEntryPoint.kt` — Tool Manager manifest (Recordings file browser, no backup)
