# Token Exchange

Determine whether tokens can be fully exchanged between two groups (even-indexed and odd-indexed) subject to capacity constraints, modelled as a max-flow feasibility problem.

## Approach

- Two separate flow networks (`e` and `o`) are built for even and odd token exchanges respectively, each with a source, a sink, and nodes for both groups.
- Supply and demand edges are added from the input; exchange edges link even-group nodes to odd-group nodes (and vice versa) with the appropriate capacity.
- The answer is "yes" if both networks achieve their required total flow (`evensneeded` and `oddsneeded`), "no" otherwise.
