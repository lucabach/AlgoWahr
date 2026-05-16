# Grand Theft Alligator

Find the maximum number of alligators that can be transported from a city to a zoo and then from the zoo to headquarters, given a road network with capacities and reinforced routes.

## Approach

- The city-zoo and zoo-HQ legs are treated as two independent max-flow problems on the same graph.
- Reinforced routes (capacity 9999) are added to represent unlimited routes; any resulting flow >= 9999 is reported as `RICH`.
- The bottleneck is `min(maxflow(city -> zoo), maxflow(zoo -> HQ))`, computed using the library's `computeMaximumFlow`.
