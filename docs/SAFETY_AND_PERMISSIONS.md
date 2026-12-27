# Safety, Consent, and Emergency Stop

## Consent flow

Each privileged operation must follow this sequence:

1. Describe the exact action and why it is needed.
2. Ask permission for this one action.
3. Accept only a clear affirmative response tied to that request.
4. If the response is no, silence, unclear, or unrelated: cancel.
5. Request Android's native permission where required.
6. Execute only the approved action.
7. Report the result accurately.

No blanket consent. No inferred consent. No automatic retries that expand scope.

## Emergency STOP

The STOP control must be available from the primary dashboard and operate without network access.

When activated:
- Cancel queued and running assistant tasks.
- Stop speech recognition and text-to-speech playback.
- Cancel pending permission prompts and confirmations.
- Stop assistant-initiated network requests where cancellation is supported.
- Disable automation and prevent new actions until the user explicitly resumes.

The STOP control cannot guarantee cancellation of an operation already committed to another app or remote service. The UI must explain this limitation and must not falsely claim otherwise.

## Android platform boundaries

- Android runtime permissions and special-access screens remain under Android's control.
- Accessibility access, if ever added, must be optional, clearly explained, and user-enabled in Android Settings.
- Do not use Accessibility to bypass security, capture passwords, or act outside the approved task.
- Background microphone use and cross-app control are subject to Android version and device restrictions.
- Spoken approval supplements but does not replace Android's system permission dialog.

## Privacy defaults

- Store notes and settings locally by default.
- Do not upload personal content unless the user approves the specific online action.
- Do not log secrets, credentials, or private file contents.
- Provide a way to inspect and delete local assistant data.
