# Development Roadmap

All milestones target a zero-rupee toolchain and must be tested before being marked complete.

## Phase 0 — Foundations
- [x] Create repository
- [x] Document project principles
- [ ] Establish Android project and local build instructions

## Phase 1 — Minimal dashboard
- [ ] Native Android app shell
- [ ] Kind, calm visual design
- [ ] Prominent emergency STOP control
- [ ] STOP state blocks new assistant work
- [ ] No sensitive permissions requested at launch

## Phase 2 — Consent and local utilities
- [ ] Task-specific permission prompts
- [ ] Local notes and notebook
- [ ] Local reminders
- [ ] Clear privacy and storage controls

## Phase 3 — Voice
- [ ] Check installed offline text-to-speech voices
- [ ] Add offline speech recognition only after selecting a licensed, small model
- [ ] Explain model size before optional download
- [ ] Spoken confirmation must be tied to one pending request

## Phase 4 — Hybrid capabilities
- [ ] Optional web search after explicit approval
- [ ] Optional online AI only after explicit approval
- [ ] Optional local AI model only after device/storage suitability checks
- [ ] No background network calls without user authorization

## Phase 5 — Phone integrations
- [ ] Add only supported Android integrations
- [ ] Explain special permissions and limitations
- [ ] User-controlled app navigation and file access

## Release criteria
- Builds locally using free tools.
- Core interface works without internet.
- Emergency STOP works without internet.
- No privileged action occurs without task-specific approval.
- Optional components can be removed.
- Storage use and network behavior are visible to the user.
