# DSA Daily Learning Roadmap — Topic by Topic
**The read → implement → apply → explain loop, applied to every topic in sequence**

This slots into Phases 1–3 of your main roadmap (Weeks 1–13). Day counts are a pace guide, not a deadline — move to the next topic when you hit the checkpoint, not when the calendar says so. Every topic uses the same loop; only the content changes.

---

## The Daily Loop (repeat for every topic below)

1. **Read (30–45 min)** — the specific chapter/module listed. No notes yet, just understand it.
2. **Implement from scratch (45–60 min)** — build the structure yourself in Java, without looking at a reference implementation. This is non-negotiable — reading about a linked list and building one are different skills.
3. **Apply (60–90 min)** — solve the listed problems. Timebox each attempt before checking a solution.
4. **Explain out loud (10 min)** — no notes. If you can't explain why, you don't know it yet.
5. **Log + schedule redo (5 min)** — tracker entry, redo failed problems day 3 and day 10.

Move on only when you can pass the "checkpoint" for that topic without notes.

---

## Stage 0 — Complexity Analysis ✅ *(done)*
Big-O, time/space tradeoff, why efficiency matters. Redo the recap questions if any were shaky before starting Stage 1.

---

## Stage 1 — Arrays *(Days 2–4)*
- **Read:** Open Data Structures (Java ed.) Ch. 2 — ArrayStack; OpenDSA's Array module.
- **Implement:** Your own dynamic array class from scratch — no `ArrayList`. Handle resizing (double capacity on overflow) yourself.
- **Apply:** 10–12 problems — NeetCode "Arrays & Hashing" category, easy → medium.
- **Checkpoint:** Explain why array access is O(1) but insertion at the front is O(n). Explain amortized O(1) append and why resizing doesn't ruin it.

## Stage 2 — Strings *(Days 5–6)*
- **Read:** OpenDSA String module or Open Data Structures string sections.
- **Implement:** Write your own `reverse`, `isPalindrome`, and `charCount` functions without built-in string reversal methods.
- **Apply:** 8–10 problems — string manipulation set on NeetCode.
- **Checkpoint:** Explain why strings in Java are immutable and what that means for time complexity when you concatenate in a loop.

## Stage 3 — Hashing *(Days 7–9)*
- **Read:** Open Data Structures Ch. 5 (Hash Tables) — this is the one to read carefully, it's foundational.
- **Implement:** Build a simple hash map from scratch — your own hash function, collision handling (chaining), resize logic.
- **Apply:** 12–15 problems — NeetCode "Arrays & Hashing" (remaining), focus on frequency-counting and lookup patterns.
- **Checkpoint:** Explain how `HashMap.get()` achieves O(1) average case, and what causes it to degrade to O(n) worst case.

## Stage 4 — Two Pointers & Sliding Window *(Days 10–12)*
- **Read:** NeetCode's pattern write-ups for both (short, practical — no full textbook chapter needed here).
- **Implement:** Solve "two sum on sorted array" and "max sum subarray of size k" from a blank file, no reference.
- **Apply:** 10 problems — NeetCode "Two Pointers" and "Sliding Window" categories.
- **Checkpoint:** Explain the difference between fixed-size and variable-size sliding windows, and when each applies.

## Stage 5 — Recursion & Prefix Sums *(Days 13–15)*
- **Read:** OpenDSA recursion module.
- **Implement:** Factorial, Fibonacci (naive), and a prefix sum array builder — all from scratch.
- **Apply:** 8–10 problems — basic recursion set + prefix sum problems on NeetCode.
- **Checkpoint:** Explain the base case / recursive case structure and trace the call stack for a recursive function by hand on paper.

---
**→ End of Phase 1 (Week 4). Target: 60–70 problems total. Cheat sheet deliverable due here.**
---

## Stage 6 — Linked Lists *(Days 16–19)*
- **Read:** Open Data Structures Ch. 3 (Linked Lists) — singly, doubly.
- **Implement:** Singly linked list with insert/delete/reverse, all written by hand — no `LinkedList` class.
- **Apply:** 10–12 problems — NeetCode "Linked List" category.
- **Checkpoint:** Explain why reversing a linked list is O(n) time O(1) space, and trace pointer reassignment on paper before coding it.

## Stage 7 — Stacks & Queues *(Days 20–22)*
- **Read:** Open Data Structures Ch. 2 (Stack, Queue sections).
- **Implement:** Both from scratch — using an array underneath, not `java.util.Stack`.
- **Apply:** 8–10 problems — valid parentheses, min stack, queue-based problems.
- **Checkpoint:** Explain a real scenario where a queue is the correct structure and a stack would be wrong (or vice versa).

## Stage 8 — Trees: Binary Trees & BST *(Days 23–28)*
- **Read:** OpenDSA Binary Trees + BST modules; Open Data Structures Ch. 6–7.
- **Implement:** BST with insert, search, delete, and all three traversals (in/pre/post-order) — recursively, from scratch.
- **Apply:** 12–15 problems — NeetCode "Trees" category, start with traversal-based problems.
- **Checkpoint:** Explain why BST operations are O(log n) average but O(n) worst case, and what causes the worst case.

## Stage 9 — Heaps / Priority Queues *(Days 29–31)*
- **Read:** OpenDSA Heap module.
- **Implement:** A min-heap from scratch using an array (no `PriorityQueue`) — insert and extract-min with proper sift-up/sift-down.
- **Apply:** 6–8 problems — kth largest element, top-k frequent elements.
- **Checkpoint:** Explain why a heap gives O(log n) insert/extract but O(n) search, and why that tradeoff is fine for its use cases.

## Stage 10 — Intro Dynamic Programming (1D) *(Days 32–36)*
- **Read:** NeetCode's DP intro write-up + OpenDSA dynamic programming module.
- **Implement:** Climbing stairs and coin change — first with plain recursion (see it time out), then add memoization yourself.
- **Apply:** 10–12 problems — NeetCode "1-D DP" category.
- **Checkpoint:** Explain the difference between top-down (memoization) and bottom-up (tabulation), and why DP is really just "recursion with a memory."

---
**→ End of Phase 2 (Week 9). Target: 130–150 cumulative problems (NeetCode 150 territory).**
---

## Stage 11 — Graphs *(Days 37–45)*
- **Read:** OpenDSA Graph modules — BFS/DFS first, then topological sort, Union-Find, Dijkstra as separate sub-stages (don't try to absorb all four in one sitting).
- **Implement:** Adjacency list representation, then BFS and DFS by hand. Union-Find (with path compression) separately. Dijkstra last — it's the heaviest of the four.
- **Apply:** 15–18 problems total across the sub-stages — NeetCode "Graphs" category.
- **Checkpoint:** Explain when BFS beats DFS (shortest path in unweighted graph) and why Dijkstra needs a priority queue underneath.

## Stage 12 — 2D Dynamic Programming *(Days 46–50)*
- **Read:** NeetCode "2-D DP" write-ups.
- **Implement:** Unique paths and longest common subsequence — draw the 2D table on paper before writing code.
- **Apply:** 10–12 problems — NeetCode "2-D DP" category.
- **Checkpoint:** Explain how to read a DP problem statement and identify the state (what varies) and the transition (how states relate).

## Stage 13 — Backtracking *(Days 51–54)*
- **Read:** OpenDSA backtracking module.
- **Implement:** Subsets and permutations from scratch, tracing the decision tree on paper first.
- **Apply:** 8–10 problems — NeetCode "Backtracking" category.
- **Checkpoint:** Explain backtracking as "DFS through a decision tree with undo," and why the "undo" step (backtrack) matters.

## Stage 14 — Tries *(Days 55–57)*
- **Read:** OpenDSA Trie module.
- **Implement:** A trie with insert and search, from scratch.
- **Apply:** 4–6 problems — implement Trie, word search variants.
- **Checkpoint:** Explain why a trie beats a hash set for prefix-based lookups.

---
**→ End of Phase 3 (Week 13). Target: 220–240 cumulative problems, System Design track begins in parallel per the main roadmap.**
---

## Rules that apply to every stage
1. **Never skip the "implement from scratch" step**, even when it's tempting to jump straight to LeetCode. Building the structure is what makes the pattern recognition stick later.
2. **Don't move to the next stage until the checkpoint passes** — a shaky foundation on arrays makes trees and graphs harder than they need to be.
3. **If a topic is taking noticeably longer than its day range, that's data, not failure** — log it, and give it the extra day rather than rushing to stay "on schedule."
4. **Redo failed problems on the 3-day / 10-day schedule throughout**, layered on top of whatever new stage you're in.
