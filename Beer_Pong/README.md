# Beer Pong

Compute probabilities for a beer-pong shooting scenario involving ale and lager cups, answering one of three query types per test case.

## Approach

- The cups are split into ale and lager; each shot hits with probability `p` and a factor `f` modifies subsequent shots.
- Query 1: probability that the first shot hits a lager cup.
- Query 2: Bayes' theorem applied to determine the probability the cup hit on the second shot (given a success) was an ale cup.
- Query 3: dynamic programming over `n` shots, tracking three states — all hits were lager, exactly one ale was hit, or at least one miss occurred — accumulated round by round.
