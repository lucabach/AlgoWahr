# Finite Slot Machine

Given a slot machine with `n` card types and `m` draws without replacement, compute the probability that a duplicate card is drawn before the machine stops.

## Approach

- `dp[i][j]` stores the probability that after `i` draws the `i`-th drawn card is type `j` and all previous draws were from types less than `j` (strict ordering enforced).
- Each column is built from the previous one using `probbefore`, which sums probabilities of all lower-indexed card types at step `j-1`.
- The final answer accumulates the probability of a repeated draw across all types and time steps.
