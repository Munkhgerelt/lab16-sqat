# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

Оюутан: М.Мөнхгэрэлт — B232270012.

Java: Temurin 17.0.21; Maven: 3.9.14 (`results/versions.txt`).

## EP / BVA загвар

`test-design.md`-г код өөрчлөхөөс өмнө бөглөж эхний тусгай commit-оор хадгалсан. Насны заагууд -1/0, 5/6, 17/18, 64/65, 120/121; бүлгийн эрхийн 9/10; амралтын өдөр үнэн/худал бүрт тест төлөвлөсөн. Starter-ын 8 regression test хадгалагдаж, `@ParameterizedTest` + `@CsvSource`-той BVA тест нэмсэн.

## PR #1 — спецификацийн тест ба засвар

[PR #1](https://github.com/Munkhgerelt/lab16-sqat/pull/1) ногоон CI-тай. `results/mvn-test-red.txt`-д 20 invocation-оос 4 assert унасан (гурван ялгаатай кодын алдаа); жишээ нь weekend surcharge expected 12000 but was 10500, бүлгийн weekend үнэ expected 10200 but was 8925. Өөр кодын алдаа: age 6-д 0 буцаасан, age 65-д 10000 буцаасан. Кодын байрлал өөр учраас тус тусад нь зассан.

| Алдаа | Шалтгаан | Барьсан тест | Засвар |
|---|---|---|---|
| Насны үнэ төлбөргүй босго age <= 6 | 0–5 үнэгүй, 6–17 хүүхдийн үнэ | `basePriceBoundaries(6,5000)` | босгыг 5 болгосон |
| Ахмадын босго age > 65 | 65–120 насанд 4000 | `basePriceBoundaries(65,4000)` | adult дээд хязгаарыг 64 болгосон |
| Weekend нэмэгдэл 5% | Суурь үнэд 20% нэмнэ | `weekendSurchargeIsTwentyPercent` | 120/100 үржүүлэгч |

`mvn -B clean verify` засварын дараа passed; JaCoCo CSV `results/jacoco-final.csv`.

## PR #2 — Mutation score

[PR #2](https://github.com/Munkhgerelt/lab16-sqat/pull/2)-оор `results/pit-before.txt` ба `results/pit-after.txt` мутацийн гаралт, self-review checklist-ийг merge хийсэн. Starter baseline: `results/pit-start.txt`-д 31 мутантын 23 устсан (74%). Засварын дараа 31/31 (100%) болсон; PR #2 өмнөх/дараах гүйлтүүд `results/pit-before.txt`, `results/pit-after.txt` мөн 31/31 байна. Амьд мутант үлдээгүй тул нэмэлт тест шаардлагагүй байсан. PR #2-оор PIT үр дүн, self-review хяналтын тэмдэглэл болон тайланг нэгтгэнэ.

## Self-review

[PR #1](https://github.com/Munkhgerelt/lab16-sqat/pull/1)-д хоёр inline self-review comment үлдээж, хоёуланд нь хариу commit хийсэн.

| Олдвор | Checklist чиглэл | Хариу |
|---|---|---|
| `groupSize=0` тесттэй ч сөрөг утгын тал дутуу | BVA / exception behavior | `groupSize=-1` дээр exception тест нэмсэн |
| Weekend/group нийлмэл тест зөвхөн adult үнэ ашигласан | EP combination coverage | Ахмадын 4080 үр дүнтэй нийлмэл кейс нэмсэн |

Main ruleset PR болон `build` шаарддаг, force push хориглодог. `results/direct-push-rejected.txt` нь шууд push татгалзсаны бодит гаралт.

## Заагийн тестийн нэмэлт шалгалт

Тестийн загварт байсан `1`, `4`, `16`, `63`, `119` нас болон `11` хүний бүлгийг JUnit тестэд нэмсэн. Бүлгийн доод хязгаарыг `0`, `1`, `2` утгаар шалгав. `0` дээр алдаа гарч, `1` болон `2` дээр суурь үнэ хэвээр байна.

Temurin 21.0.1, Maven 3.9.9 ашиглан дахин шалгахад 30 тест бүгд давлаа. JaCoCo 18/18 мөр, 16/16 салаа хамарч, PIT 31 мутантыг бүгдийг устгасан. Команд болон гаралтын хураангуйг `results/boundary-check.txt`-д хадгалсан.

## Дүгнэлт

Starter-ийн найман ногоон тест насны ангиллын хил, 20%-ийн яг хэмжээг шалгаагүй байв. EP нь хүчингүй/хүчинтэй оролтын ангиудыг ялгасан. BVA-ийн 5/6 болон 64/65 утгууд хоёр өөр алдааг илрүүлсэн. Weekend-ийн яг үр дүнгийн assert 5%-ийн зөрүүг барьсан. Бүлгийн 10 хүний boundary тест хөнгөлөлтийн босгыг шалгасан. Line coverage нь мөр гүйцэтгэсэн эсэхийг харуулдаг бол mutation testing тест буруу оператор/нөхцөлийг барьж чаддаг эсэхийг хэмждэг. Эцсийн PIT score 100% тул үлдсэн мутант байгаагүй. Тестээ эхэлж улаан болгож, кодоо тусдаа commit-оор засах нь ажлын өөрчлөлтийн шалтгааныг шалгах боломжийг нэмэгдүүлдэг.



