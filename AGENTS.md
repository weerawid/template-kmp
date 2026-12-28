## Localization

Delegate Thai and English UI copy, translation, validation messages and localization keys to the `localization` agent. Relay its clarification questions unchanged. Wrap its raw CSV in the code block described below.

When suggesting, writing, or editing localized text, wrap every parameter name in double curly braces without spaces, e.g. `ฉันยอมรับ{{terms}}และ{{privacy}}`. Keep parameter names identical across languages.

Always include copyable plain-text CSV in the chat response for localization requests, even when providing a file. Use a single `csv` code block with the header `locale,key,value,created_at,last_updated` matching `signin_screen.csv`. Put Thai (`th`) before English (`en`) for each key. Escape CSV values correctly and use ISO 8601 timestamps with the Bangkok offset (+07:00).
