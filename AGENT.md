# AGENT.md - AI Development & Architecture Guidelines

This document defines the architectural patterns, coding standards, documentation conventions, and development principles for all AI agent interactions and prompts on this repository.

---

## 1. Project Overview & Architectural Vision

The **AI Chat Application** is built with modern Android engineering practices using **Jetpack Compose** and **Clean Architecture**.

```
com.ai.aichatapplication
├── data
│   ├── datasource       # Data providers (e.g. MockChatDataSource, Room DAO, Remote API)
│   └── repository       # Concrete repository implementations (ChatRepositoryImpl)
├── domain
│   ├── model            # Core business models (ChatMessage, MessageRole)
│   ├── repository       # Repository interface abstractions (ChatRepository)
│   └── usecase          # Independent business logic use cases (SendMessageUseCase)
├── presentation
│   ├── model            # Immutable UI state models (ChatUiState)
│   └── viewmodel        # ViewModel handling state flows (ChatViewModel)
└── ui
    ├── components       # Reusable Compose components (ChatBubble, ChatInputBar, etc.)
    ├── screens          # Full screen composables (SupportScreen, ChatScreen)
    └── theme            # Material 3 colors, typography, and shape definitions
```

---

## 2. Core Clean Architecture Rules

1. **Domain Layer Independence:**
   - The `domain` package must remain pure Kotlin with **zero** dependencies on Android SDK or Compose UI frameworks.
   - All data contracts must be declared via interfaces (`ChatRepository`).
   - Business actions must be encapsulated within single-responsibility Use Cases (`SendMessageUseCase`, `GetChatMessagesUseCase`).

2. **Data Layer Responsibility:**
   - Implements domain repository interfaces (`ChatRepositoryImpl`).
   - Manages data sources (`MockChatDataSource`, REST APIs, local storage).

3. **Presentation & UI Layer:**
   - Driven reactively via `StateFlow` and immutable state objects (`ChatUiState`).
   - Composables must be stateless whenever possible, hoisting events up to ViewModels.

---

## 3. Coding & Documentation Standards

### KDoc Style Guidelines
All classes, interfaces, enums, functions, properties, and `@Composable` components **must** include proper KDoc comments formatted as follows:

```kotlin
/**
 * Short description of the component or class.
 *
 * @param parameterName Description of what this parameter represents.
 * @return Description of return value (if applicable).
 */
```

### Jetpack Compose Guidelines
1. **Modifier Parameter Standard:**
   - Every reusable `@Composable` function must accept a `modifier: Modifier = Modifier` parameter as its **first optional parameter**.
2. **State Hoisting:**
   - Keep UI components decoupled from ViewModels by passing plain state models and lambda callbacks.
3. **Previews:**
   - Include `@Preview(showBackground = true)` for previewing UI screens and components in Android Studio.
4. **Theme Hygiene:**
   - Utilize predefined color tokens from `Color.kt` and Material 3 design system tokens instead of hardcoding raw hex values in composables.

---

## 4. Agent Execution Protocol

When responding to future prompt requests:
- **Always adhere to the established package structure.**
- **Enforce KDoc documentation on every created or modified symbol.**
- **Maintain Clean Architecture boundaries.**
- **Verify changes with `gradle_sync` and `analyze_file` to ensure zero warnings or errors.**
