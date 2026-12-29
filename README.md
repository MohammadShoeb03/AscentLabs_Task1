# Number Guessing Game

- Generates a random number between 1 and 100 using `Random`.
- Takes user guesses using `Scanner` inside a `while` loop.
- Gives "Too Low" and "Too High" hints to help the user guess the number.
- Handles invalid inputs using `try-catch`.
- Checks that the guessed number is between 1 and 100.
- Counts valid attempts and displays the correct number when guessed.

## Concepts Used

Java, `Scanner`, `Random`, `while` loop, if-else statements, `try-catch`, `InputMismatchException`, and input validation.

## Challenge Faced

I faced an issue when the user entered text instead of a number. To handle this, I used `try-catch` with `InputMismatchException`. I also used `sc.next()` to remove the invalid input and `continue` to ask for another guess. I made sure that invalid inputs are not counted as attempts.

## Future Improvement

I would like to add a play again option so the user can play multiple times without restarting the program.
