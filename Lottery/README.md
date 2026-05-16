# Lottery

Given a lottery draw of `m` winning numbers from a pool of `n`, compute the probability of matching at least `x` numbers on a ticket (query 1) or a conditional variant after some numbers are already known (query 2).

## Approach

- `DP[i][j]` is the probability that exactly `j` of the first `i` drawn numbers appear on the ticket, computed by considering whether each drawn number is a match or not.
- Query 1 sums `DP[m-1][j]` for all `j >= x`.
- Query 2 conditions on `d` draws and `s` matches already observed, rebuilds a smaller DP table for the remaining draws, and answers the same threshold question on the residual distribution.
