# Лаб 16 — Эцсийн нэгтгэсэн даалгавар

Оюутан: М.Мөнхгэрэлт — B232270012.

Java болон Maven-ийн хувилбарыг [results/versions.txt](results/versions.txt)-д хадгалсан.

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.14 (996c630dbc656c76214ce58821dcc58be960875b)
```

## EP / BVA загвар

[Тестийн загвар](test-design.md)-ыг код өөрчлөхөөс өмнө `68f0b66` commit-оор хадгалсан. Насны ангилал, хүчинтэй насны муж, бүлгийн хэмжээний доод хязгаар ба хөнгөлөлтийн босго, амралтын өдрийн нэмэгдлийн нөхцөлүүдийг ялгаж шалгасан. Starter-ийн найман регресс тестийг эцсийн багцад хадгалж, зааг утга бүрийг `@ParameterizedTest` болон `@CsvSource`-оор тусдаа ажиллуулдаг болсон.

Starter-ийн эхний шалгалтаар найман тест давж, JaCoCo бүх 18 мөрийг хамарсан. PIT 31 мутантын 23-ыг устгасан (74%). Суурь үр дүнг `9dcae23` commit-оор PR #1-д оруулж, хувилбар болон гүйлтийн нотолгоог PR #3-аар JDK 17 дээр шинэчилсэн. [Maven](results/mvn-verify-start.txt) · [JaCoCo](results/jacoco-start.csv) · [PIT](results/pit-start.txt)

## PR #1 — спецификацийн тест ба засвар

[PR #1](https://github.com/Munkhgerelt/lab16-sqat/pull/1)-ийн `f36b4bb` commit дээр локал долоон тестийн гурав нь унасан. Насны зааг шалгадаг давталт зургаан насан дээр зогссон тул 65 насны зөрүүг тэр гүйлтэд тусад нь мэдээлээгүй. Дараагийн `205d7bf` commit зөвхөн үйлдвэрлэлийн кодыг зассан. PR #1-ийн GitHub Actions дээр бүртгэгдсэн гүйлтүүд бүгд ногоон байсан. Эхний локал гаралтын хуулбарыг [mvn-test-red-initial.txt](results/mvn-test-red-initial.txt)-д хадгалсан.

`228ef87`-ийн параметржүүлсэн тестүүдийг starter-ийн эх код дээр дахин ажиллуулахад 20 тестийн дөрөв нь унаж, доорх гурван алдааг илрүүлсэн. [Дахин ажиллуулсан локал лог](results/mvn-test-red.txt)

[PR #5](https://github.com/Munkhgerelt/lab16-sqat/pull/5)-д дээрх дарааллыг GitHub Actions дээр тусдаа салбаруудад давтсан. Starter-ийн код дээр [дөрвөн assert унасан](https://github.com/Munkhgerelt/lab16-sqat/actions/runs/50227708349). Анхны засварын commit-ийг хэрэглэхэд ижил [20 тест бүгд давсан](https://github.com/Munkhgerelt/lab16-sqat/actions/runs/50227837053). Энэ нь starter-ийг суурь болгосон дахин шалгалтын нотолгоо юм.

| Starter-ийн алдаа | Спецификаци | Барьсан тест | Хүлээсэн → гарсан | Засвар |
|---|---|---|---|---|
| [36-р мөр](https://github.com/Munkhgerelt/lab16-sqat/blob/50c676d7b76e08c22635d44761da37188bbb9383/src/main/java/mn/edu/must/sqat/TicketPricing.java#L36) `age <= 6` | 0–5 үнэгүй, 6–17 хүүхдийн үнээр | `basePriceBoundaries(6, 5000)` | `5000 → 0` | Үнэгүй насны дээд хязгаарыг 5 болгосон. |
| [42-р мөр](https://github.com/Munkhgerelt/lab16-sqat/blob/50c676d7b76e08c22635d44761da37188bbb9383/src/main/java/mn/edu/must/sqat/TicketPricing.java#L42) `age > 65` | 65–120 насанд 4000 | `basePriceBoundaries(65, 4000)` | `4000 → 10000` | Том хүний насны дээд хязгаарыг 64 болгосон. |
| [55-р мөр](https://github.com/Munkhgerelt/lab16-sqat/blob/50c676d7b76e08c22635d44761da37188bbb9383/src/main/java/mn/edu/must/sqat/TicketPricing.java#L55) `price + price / 20` | Суурь үнэд 20% нэмнэ. | `weekendSurchargeIsTwentyPercent`, `groupDiscountFollowsWeekendSurcharge` | `12000 → 10500`, `10200 → 8925` | Үнийг 120/100-аар үржүүлсэн. |

Засварын дараах Maven шалгалт давж, эцсийн JaCoCo тайланд 18/18 мөр, 16/16 салаа хамрагдсан. [Maven](results/mvn-verify-fixed.txt) · [JaCoCo](results/jacoco-final.csv)

## PR #2 — Mutation score

`pit-before.txt` анх PR #1-д орсон. [PR #2](https://github.com/Munkhgerelt/lab16-sqat/pull/2)-оор `pit-after.txt` болон self-review checklist-ийг нэгтгэсэн. Зассан код дээр [PR #2-оос өмнөх гүйлт](results/pit-before.txt) болон [дараах гүйлт](results/pit-after.txt) хоёулаа 31/31 мутантыг устгасан (100%). Starter-ийн заагийн долоон мутантын тав нь амьд үлдэж байсан бол зассан код дээр долуулаа устсан. Нас болон бүлгийн яг зааг дээрх шалгалт <, ≤ зэрэг нөхцөл солигдоход үнэ өөрчлөгдөхийг илрүүлнэ. Амралтын өдрийн нэмэгдлийн яг дүнг шалгах нь тооцооны операторын өөрчлөлтийг барина. PR #2 эхлэхэд амьд мутант үлдээгүй тул энэ шатанд нэмэлт тест шаардагдаагүй.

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



