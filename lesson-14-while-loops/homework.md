# Homework — Lesson 14

## 1. Guessing Game

Write `GuessingGame.java`. The program picks a secret whole number from 1 to 100 — use the random-range
formula from lesson 7 — and the user guesses until they get it.

- After a wrong guess, it says `Too low.` or `Too high.` and asks again.
- Typing `0` is the sentinel: it means "I give up", and the program says what the number was.
- A right guess ends the game with a message saying so.

The loop condition does the work: it keeps going while the guess is wrong **and** isn't `0`. Read the first
guess before the loop, and the next one at the end of the body, as in class.

Before you write the loop, write down your loop condition in English and then in Java. Test three games: one
you win, one where you give up with `0` straight away, and one where you give up after a few guesses.

## 2. What's the secret?

While testing, it helps to know the secret number. Add a line that prints it at the start, test with it, and
then delete the line. In one sentence: why is it a bad idea to test a random program without doing this?

## 3. Stretch — count the guesses

Count every guess the user makes, and when they win, print `Got it in N guesses.` A user who types `0` hasn't
made a guess with it, so the `0` doesn't count.

Then answer: what is the **fewest** guesses that always finds a number from 1 to 100, if you always guess the
middle of what's left? Try it a few times and see.
