# JARVIS — Hybrid Android Assistant

A lightweight, permission-first Android assistant designed for offline core tasks and optional online capabilities that run only when the user authorizes them.

## Non-negotiable principles

1. **₹0 budget:** use free and open-source tools and local capabilities. No paid APIs, subscriptions, paid model endpoints, or usage-based services.
2. **Small footprint:** keep the core app small. Optional speech packs and local AI models are downloaded only after explicit approval and can be removed.
3. **User authority:** no sensitive access or consequential action without clear, task-specific user approval.
4. **Emergency stop:** a prominent local STOP control cancels active work, stops listening/speaking, and disables automation until the user deliberately resumes.
5. **Kind voice:** calm, warm, patient, respectful, clear, and never pushy.
6. **Honest operation:** explain capability limits; never claim an action succeeded until confirmed.

## Consent model

- Ask before using microphone, files, location, contacts, camera, accessibility features, notifications, or network-connected capabilities.
- Explain the exact purpose and scope before asking.
- Silence, ambiguity, refusal, or an unrelated affirmative response means **do not proceed**.
- A spoken affirmative is valid only for the immediately stated request. Android system permission dialogs may still require the user to approve access directly.
- One approval is not blanket consent for future or unrelated actions.
- Never bypass Android permission controls or hide background activity.

## Hybrid operation

- **Offline core:** local interface, approved local commands, locally stored notes, and other features that do not require network access.
- **Optional online:** web search and external AI services, only after the user explicitly authorizes the specific operation.
- **Optional local AI:** model files are not bundled in the base app. Show their size and requirements before download; allow deletion.

## Development

The intended stack is native Android with Kotlin and Jetpack Compose. Build and test locally with the free Android Studio toolchain. GitHub is used for source control; no paid CI or hosting is required.

## Current status

Project requirements documented. Android application scaffold and tested build workflow are the next milestones.

## Platform boundaries

Android restricts what ordinary apps can control. Features such as cross-app screen interaction may require special user-enabled permissions and may not work in every app. JARVIS must respect these limits and never attempt to bypass them.
