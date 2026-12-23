package com.mhss.app.presentation.di

import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module


@Module
@ComponentScan("com.mhss.app.presentation")
class AiPresentationCore Idea: A comprehensive Rasa chatbot configuration defining conversational flows for emotional support, stress management, and user feedback collection.

Steps:
1. Define conversation stories for specific intents (e.g., `greet`, `stress`, `depressed`).
2. Map intents to corresponding utterances and custom actions.
3. Implement branching logic for multi-turn interactions (e.g., stress levels, music preferences).
4. Integrate custom actions for data collection and session management.

Risks:
1. **Ambiguity in Intent Classification:** Similar intents (e.g., `mood_unhappy` vs. `depressed`) may cause misrouting.
2. **Missing Fallbacks:** No defined fallback story for unrecognized intents, potentially leading to bot silence.
3. **Action Dependency:** Custom actions (`action_receive_name`, `action_get_data`) must be implemented and registered in `actions.py`.

Optimization:
1. **Consolidate Similar Flows:** Merge `level_one`, `level_two`, and `level_three` into a single dynamic story using slots to reduce redundancy.
2. **Add Fallback Story:** Implement a `fallback` story to handle unrecognized inputs gracefully.
3. **Standardize Naming:** Ensure consistent naming conventions for intents and actions (e.g., snake_case for all identifiers).

Architect Critique: The current structure is linear and lacks slot-based dynamic routing, which limits scalability.
Optimizer Critique: Redundant stories for stress levels increase maintenance overhead; dynamic slot handling would improve performance.
Security Reviewer Critique: Custom actions like `action_get_data` require strict input validation to prevent data injection or leakage.

Unified Conclusion: The configuration provides a solid foundation for a support bot but requires structural refactoring to handle dynamic states efficiently. Implementing slot-based routing will reduce code duplication and improve maintainability. Security measures must be added to custom actions to ensure data integrity. The lack of a fallback mechanism is a critical gap that should be addressed immediately. Standardizing naming conventions will enhance readability and debugging. These changes will create a more robust and scalable chatbot architecture.

Failure Points:
1. **Intent Overlap:** Users expressing general sadness may trigger `mood_unhappy` instead of `depressed`, leading to inappropriate responses.
2. **Action Failure:** If `action_receive_name` fails, the conversation may break without a recovery path.
3. **Context Loss:** Long conversations may exceed context window limits, causing the bot to lose track of previous interactions.

MVPs:
1. **Basic Greeting & Feedback:** Implement `greet`, `feedback_better`, and `feedback_slight` stories. Trade-off: Limited emotional support capabilities.
2. **Stress Management Module:** Implement `stress`, `level_one`, `level_two`, and `level_three` stories. Trade-off: No handling for other emotional states.

Atomic Steps:
1. Define all intents in `nlu.yml`.
2. Create utterances in `domain.yml`.
3. Implement custom actions in `actions.py`.
4. Define stories in `stories.yml`.
5. Train the model and test with `rasa test`.

Pseudocode:
```python
def action_receive_name(dispatcher, tracker, domain):
    name = tracker.latest_message.get("entity", {}).get("name", "User")
    dispatcher.utter_message(text=f"Nice to meet you, {name}!")
    return [SlotSet("user_name", name)]
```

Edge Cases:
1. **Empty Input:** User sends an empty message. Mitigation: Trigger fallback story.
2. **Invalid Data:** User provides non-numeric stress level. Mitigation: Ask for clarification.
3. **Session Timeout:** User goes silent for 30 minutes. Mitigation: Reset session state.

Test Cases:
1. Test `greet` flow with valid name input.
2. Test `stress` flow with levels 1, 2, and 3.
3. Test `feedback_better` flow with positive feedback.

Checklist:
- [ ] All intents defined in NLU.
- [ ] All utterances defined in Domain.
- [ ] Custom actions implemented and registered.
- [ ] Stories cover all intended flows.
- [ ] Fallback story implemented.

Assumptions:
- Users will provide valid inputs for custom actions.
- The model will accurately classify intents.

Risk Rankings:
1. High: Missing fallback story.
2. Medium: Intent overlap.
3. Low: Naming inconsistencies.

KPIs:
- Intent classification accuracy > 90%.
- User satisfaction score > 4/5.
- Average conversation length < 10 turns.Module