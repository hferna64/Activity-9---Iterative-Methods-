# Leibniz Pi Calculation 🥧

### Welcome!
This GitHub repository is where you can work and submit your `LeibnizPiCalculation.java` activity!

```text
Note: Please read all the information below before starting the activity!
```

For detailed instructions, you can check the presentation here: [Leibniz Pi Calculation Presentation](https://docs.google.com/presentation/d/1cPmbEKCvbXfb-uAy76MeKyeyl9TZFr7f-OjqehVn_eA/edit?usp=sharing).

---

## Activity Instructions

In this activity, you will use a loop and helper methods to approximate the value of Pi ($\pi$) using the Leibniz formula! 

The mathematical formula to approximate $\pi$ looks like this:
$$ \pi = \sum_{k=0}^{n} \frac{(-1)^k \cdot 4}{2k + 1} $$

**Part 1: The Helper Methods**
Open `LeibnizPiCalculation.java` and create three static methods outside of your `main` method:
1. `getNumerator(int k)`: This method will represent the top half of the formula: $(-1)^k \cdot 4$. It must return a `double`.
2. `getDenominator(int k)`: This method will represent the bottom half of the formula: $2k + 1$. It must return a `double` (or an `int`, see the warning below!).
3. `getLeibniz(int n)`: This method represents the summation ($\sum$). It will take an `int` parameter `n` representing the "limit" of the loop. Inside this method, use a loop to call your numerator and denominator methods, divide them, and add them to a running total. It must return a `double`.

**Part 2: The Main Method**
Inside your `main` method:
1. Ask the user for the limit `N`.
2. Print the table headers to match the expected output.
3. Use a loop that starts at `0` and goes up to `N`, incrementing by `100` each time.
4. Inside the loop, print the current step and the calculated value of $\pi$ by calling `getLeibniz(i)`.

> [!WARNING]
> ### 👾 Break-Proofing Your Code (Adversarial Thinking):
> * **The Integer Division Trap:** When calculating `numerator / denominator`, remember that if *both* values are integers, Java will throw away the decimal! Because $\pi$ relies on exact decimals, ensure at least one of your methods returns a `double` before you divide them.
> * **Powers in Java:** To calculate $(-1)^k$, you cannot use `^` like you do in standard math (in Java, `^` is a bitwise XOR operator). You must use `Math.pow(-1, k)`. 
> * **Accumulation:** Inside `getLeibniz()`, don't forget to initialize your running total variable (`pi`) to `0.0` before your loop starts!

### Expected Output
```text
N: 1000
N               Pi
-------------------
0               4.0
100             3.1514934010709914
200             3.1465677471829556
300             3.1449149035588526
400             3.144086415298761
500             3.143588659585789
600             3.143256545948974
700             3.1430191863875865
800             3.142841092554028
900             3.1427025311614294
1000            3.1425916543395442
```

> [!IMPORTANT]
> ### How to submit your activity:

<details>
<summary> If you're using your own VS Code (Recommended):</summary>

```text
1. In your GitHub assignment, open the file with the name of the program that you want to submit.
2. Click the pencil icon ("edit this file") in the right upper corner.
3. Paste the code from your VS Code into GitHub
4. Click "Commit changes" (Green button in right upper corner).
5. Accept/confirm any prompts, and that's it! You've submitted your activity.
```
</details>

<details>
<summary> If you're using GitHub Codespaces:</summary>

```text
1. Whenever you're ready to submit the activity, click on the "Source Control" tab (usually on the left of your screen).
2. Write your Student ID in the Message textbox (above the green "Commit" button). 
3. Click on commit (if prompted to stage changes, click "Yes").
4. Click on the button "Sync changes", accept everything and that's it!
If you didn't get any errors, you've submitted your activity successfully. Otherwise, send me a message with your error.
```
</details>
