# Review: AI draft for movie filter

| Draft item | Problem | Decision | Reason |
|---|---|---|---|
| REQ-10 | Adds invalid-rating validation and an error message that the customer did not request. | Delete | The customer wants to select a rating, not enter an arbitrary value. |
| REQ-9 | Decides to return an empty list without an exception while the open question is still unresolved. | Edit | Ask the customer proxy before deciding the expected behavior. |
| AC-1.5 | "The selection takes one call" is an implementation detail, not a measurable user outcome. | Delete | It cannot be verified from the user's perspective. |
| Story 3: Clear empty result | Creates a separate story for the sad path of Story 1. | Edit | Move this scenario into the acceptance criteria of Story 1. |
| Areas of concern: Suitability is not the same as rating. | A valid concern about movie suitability. | Keep | A movie rating does not guarantee that every parent will accept its content. |

## Review summary

- Delete: 2 items
- Edit: 2 items
- Keep: 1 item

The AI draft was reviewed against the original customer intent. Open questions must be confirmed by the customer proxy before finalizing the requirements.