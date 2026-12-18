# PR self-review checklist — Lab 16

| Direction | Self-review check | Result / evidence |
|---|---|---|
| Requirements | TicketPricing behavior follows the Javadoc, not starter code | PASS; source fixes are in PR #1 |
| Boundaries | Values immediately below/at/above each boundary are covered | PASS; age and group tests in `TicketPricingTest` |
| Exceptions | Invalid age and group sizes are rejected | PASS; -1/121 age and -1/0 group |
| Tests | Starter regression tests retained; test names and assertions are clear | PASS; parameterized boundary table uses CsvSource |
| Coverage | Maven JaCoCo verification gate passes | PASS; `results/mvn-verify-fixed.txt` |
| Mutation | Survived mutants reviewed | PASS; 31/31 killed in `results/pit-after.txt`, no additional test needed |

Inline findings on PR #1: cover negative group size and a senior-price weekend/group combination. Both were answered with tests and a green CI run.
