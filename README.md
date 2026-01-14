# Exam proctor ID: threshold tuner

_Working notes for a small project. Early and small. The flow works end to end in the sample, but expect rough edges._

## Where it is at

Helps you pick a match threshold for the candidates from your own photos instead of guessing. The use case I had in mind: invigilators check each candidate against their registration photo on the way into the hall.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## What I learned

- It is only as good as your sample. Fifty faces from one office will not predict a public gate.
- The sweep maths is plain Kotlin with unit tests in `app/src/test`, so you can trust or change it without a phone.
- Keep the test photos off the repo. `.gitignore` already skips common image extensions.
- Queues build up fast at doors. Keep the frame gap short and show a clear pass or fail so nobody has to read the screen.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.82 match, 0.55 liveness) are a first guess, not a measurement.

## Next

- [x] Pairwise comparison across a batch
- [ ] CSV export of the sweep
- [ ] Plot FAR/FRR curves
- [ ] Separate runs per lighting condition
- [ ] Pick the threshold for a target FAR automatically

## Running it

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
- [ ] Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- [ ] Plug in an arm64 phone and run the `app` configuration.
- [ ] Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## See also

This app only does the face. For a full ID verification flow, take a look at https://github.com/faceonlive/idv-agent.
