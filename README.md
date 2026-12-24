# Number Guessing Game

- Picks a random number from 1 to 100 using `Random`.
- Takes guesses inside a `while` loop until you guess correctly.
- Gives "Too Low" and "Too High" hints after each valid guess.
- Checks for non-integer input and numbers outside 1 to 100 without counting them as attempts.
- Prints the correct number and total attempts at the end.

## Concepts Used
Java, `Scanner`, `Random`, `while` loop, if-else statements, and basic input validation.

## Challenge Faced
At first, entering letters instead of a number broke the input loop. I fixed it by checking `hasNextInt()` and skipping the bad input with `next()`. I also kept the attempt counter after both the type and range checks so invalid guesses do not get counted. Later, I want to add a replay option and limited attempts.


