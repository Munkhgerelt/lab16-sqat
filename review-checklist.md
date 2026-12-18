# PR self-review checklist — Lab 16

| Direction | Self-review check | Result / evidence |
|---|---|---|
| Requirements | TicketPricing behavior follows the Javadoc, not starter code | PASS; source fixes are in PR #1 |
| Boundaries | Values immediately below, at, and above the boundaries in `test-design.md` are covered | PASS; `basePriceBoundaries`, `groupSizeBoundaries`, and the invalid-input tests in `TicketPricingTest` |
| Exceptions | Invalid age and group sizes are rejected | PASS; -1/121 age and -1/0 group |
| Tests | Starter regression tests retained; test names and assertions are clear | PASS; parameterized boundary table uses CsvSource |
| Coverage | Maven JaCoCo verification gate passes | PASS; 30 cases passed with 18/18 lines and 16/16 branches covered in `results/boundary-check.txt` |
| Mutation | Surviving mutants reviewed | PASS; 31/31 killed in `results/boundary-check.txt` |

Inline findings on PR #1: cover negative group size and a senior-price weekend/group combination. Both were answered with tests and a green CI run.
