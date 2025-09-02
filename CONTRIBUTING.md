# Contributing Guidelines

Thank you for your interest in improving DesignTool!

This project follows the guidelines in README.md. Please read that first. Below is a short checklist for contributions.

## Before you start
- Keep it simple (KISS) and follow SOLID.
- Prefer built-in AndroidX/Compose/Material3 APIs over third-party libraries.
- Maintain the dumb (stateless) vs smart (stateful screen + ViewModel) split.

## Code style
- Kotlin idiomatic style; clear, intention-revealing names.
- Small, focused composables and functions.
- UI state should be immutable data classes exposed from ViewModels.
- Collect flows with lifecycle-aware APIs in Compose (collectAsStateWithLifecycle).

## UI & Compose
- Add @Preview for dumb components and major screens.
- Use Material 3 theming and dynamic color when available.
- Put shared components in ui/component, screens in ui/screen, theme in ui/theme.

## Submitting a change
1. Create a focused branch.
2. Write/update previews or unit tests if applicable.
3. Run build locally.
4. Open a PR with a clear description and screenshots/gifs for UI changes.

## PR checklist
- [ ] KISS and SOLID principles followed
- [ ] Dumb vs smart separation respected; state hoisted
- [ ] No unnecessary third-party deps
- [ ] Previews added/updated
- [ ] ViewModel exposes immutable UI state and handles events
- [ ] Names are clear; functions small and focused
