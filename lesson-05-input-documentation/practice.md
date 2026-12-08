# Practice — Input and Documentation

Two projects for when `ReceptionistBot.java` works and there's time left. Take either one.

## Practice Projects

### 1. The check-in form

Write `CheckIn.java`. It asks, in this order: the guest's full name, their age, the number of guests in the
room, the rate per night as a decimal, and any special request (a whole line of text). Then it prints a
tidy check-in card.

**The stretch:** put the questions in an order where the leftover newline strikes twice, and fix both — then
write a comment above each fix saying which line it rescues.

**Done when:** a special request with spaces in it (`late check-out please`) prints in full, every number
prints correctly, and there's a `/** */` comment at the top with a precondition about what the user types.

### 2. Which bot questions are fair?

A hotel bot can ask anything. Write `PrivacyBot.java`, which asks only for what a booking really needs. In
a comment at the top, list three questions a hotel bot *could* ask but *shouldn't* — for example, a guest's
date of birth when only "18 or over" matters — and for each, say what it should ask instead.

**The stretch:** make the bot say, before each question, why it's asking.

**Done when:** the bot asks no more than it needs, the comment lists three questions with a reason and a
better alternative for each, and the program runs end to end with the leftover newline fixed.
