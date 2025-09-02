# DesignTool

DesignTool is a minimal Jetpack Compose app to review Material 3 dynamic colors and typography.

This document captures the project guidelines: architecture, coding standards, and best practices. Keep it simple, clean, and consistent.

## Purpose & Scope
- Primary goal: quickly visualize and review Material 3 dynamic color palettes and typography scales.
- Non-goals: complex navigation, data layers, or external services. Prefer built-in Android/Compose capabilities.

## Core Principles
- KISS (Keep It Simple, Stupid): aim for the simplest solution that works.
- SOLID: especially SRP and ISP for composables and classes.
- Small functions: do one thing, keep composables short and focused.
- Clear naming: descriptive, intention-revealing names for functions, states, and variables.
- Prefer composition over inheritance.

## Architecture
- UI built with Jetpack Compose + Material 3.
- Structure composables into:
    1) Dumb (stateless, reusable UI): receive all state via parameters and emit events via lambdas.
    2) Smart (stateful screens): screen-level composables that use a ViewModel for state and logic.
- ViewModel (androidx.lifecycle): source of truth for screen state; exposes immutable UI state and event handlers.
- State hoisting: push state up; keep dumb composables stateless when possible.

### Suggested module/file structure (single-module app)
- app/src/main/java/io/engst/designtool
    - ui/
        - screen/ (smart composables + ViewModels)
        - component/ (dumb reusable composables)
        - theme/ (colors, type, shapes, spacing)
    - core/ (if needed: small utils)

## Compose Best Practices
- Material 3 + dynamic color: use dynamicDarkColorScheme/dynamicLightColorScheme when available.
- Remember appropriately:
    - remember for ephemeral in-session state.
    - rememberSaveable for process-death survival of simple UI state.
- Immutability: prefer data classes with val properties for UI state.
- Stability: pass stable params to composables; avoid passing large mutable objects.
- Recomposition control: split composables to minimize recomposition impact.
- Preview: add @Preview for dumb composables and key screens with light/dark variants.
- Accessibility: use contentDescription, minimum touch targets, and sufficient color contrast when possible.
- Theming: centralize typography, shapes, and color schemes in ui/theme.
- Use built-in components first (Scaffold, TopAppBar, LazyColumn, etc.). Avoid third-party UI libs unless absolutely necessary.

## Kotlin Best Practices
- Use latest language features compatible with project toolchain.
- Null-safety: avoid nullable where possible; use require/check for preconditions.
- Extensions over utils: prefer extension functions for type-specific helpers.
- Sealed types/enum for UI events and states when appropriate.
- Coroutines/Flow in ViewModels for async and state streams.

## ViewModel & State
- Expose immutable UI state (data class) and functions to handle events.
- Use StateFlow or Compose state adapters (collectAsStateWithLifecycle).
- Handle configuration changes via ViewModel state; avoid keeping state in Activities.

## Naming & Conventions
- Composables: PascalCase, end with descriptive noun (e.g., ColorSwatchGrid, TypographySampleRow).
- Parameters: event lambdas prefixed with on (onSelectColor, onResetTypography).
- Files: one top-level public composable/class per file when feasible.

## Testing & Verification
- Preview dumb composables for visual checks.
- Unit test ViewModels and pure functions.
- Keep tests simple and fast; use Truth/JUnit where available (prefer built-in test libs).

## Dependency Guidance
- Prefer built-in AndroidX/Compose/Material 3 libraries.
- Avoid adding third-party libraries unless there is a clear, justified need.

## PR/Review Checklist
- Adheres to KISS and SOLID.
- Small, focused functions and composables; clear names.
- Dumb vs smart separation respected; state hoisted appropriately.
- Uses Material 3, dynamic color and centralized theming.
- No unnecessary third-party dependencies.
- Previews added/updated for reusable components.
- ViewModel exposes immutable state and collects with lifecycle.

## Roadmap Ideas (optional)
- Screen to preview light/dark/dynamic schemes side-by-side.
- Typography scale viewer with sample text.
- Export/snapshot selected palette values for sharing.
