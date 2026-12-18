# Лаб 16 — Тест дизайны (Javadoc спецификациас)

## Equivalence partitions

| № | Метод | Анги | Муж | Үр дүн |
|---|---|---|---|---|
| E1 | basePrice | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | basePrice | Багачууд | 0..5 | 0 |
| E3 | basePrice | Хүүхэд | 6..17 | 5000 |
| E4 | basePrice | Том хүн | 18..64 | 10000 |
| E5 | basePrice | Ахмад | 65..120 | 4000 |
| E6 | basePrice | Хүчингүй дээд | age > 120 | IllegalArgumentException |
| F1 | finalPrice | Хөнгөлөлтгүй бүлэг | groupSize 1..9 | хөнгөлөлтгүй |
| F2 | finalPrice | Бүлэг | groupSize >= 10 | нэмэгдлийн дараа 15% off |
| F3 | finalPrice | Амралтын өдөр | weekend=true | суурь үнэ +20% |
| F4 | finalPrice | Энгийн өдөр | weekend=false | нэмэгдэлгүй |
| F5 | finalPrice | Хүчингүй бүлгийн хэмжээ | groupSize < 1 | IllegalArgumentException |

## BVA

| Зааг | Утгууд | Шалтгаан |
|---|---|---|
| Хүчингүй/багачууд | -1,0,1 | Доод хязгаар |
| Багачууд/хүүхэд | 4,5,6 | 5-ын зааг |
| Хүүхэд/том хүн | 16,17,18 | 17-ын зааг |
| Том хүн/ахмад | 63,64,65 | 64-ийн зааг |
| Ахмад/хүчингүй | 119,120,121 | Дээд хязгаар |
| Бүлгийн доод хязгаар | 0,1,2 | Дор хаяж нэг хүн |
| Бүлгийн хөнгөлөлт | 9,10,11 | 10-ын зааг |

## Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн |
|---|---|---|
| T1 | basePrice(-1) | IllegalArgumentException |
| T2 | basePrice(0) | 0 |
| T3 | basePrice(1) | 0 |
| T4 | basePrice(4) | 0 |
| T5 | basePrice(5) | 0 |
| T6 | basePrice(6) | 5000 |
| T7 | basePrice(16) | 5000 |
| T8 | basePrice(17) | 5000 |
| T9 | basePrice(18) | 10000 |
| T10 | basePrice(63) | 10000 |
| T11 | basePrice(64) | 10000 |
| T12 | basePrice(65) | 4000 |
| T13 | basePrice(119) | 4000 |
| T14 | basePrice(120) | 4000 |
| T15 | basePrice(121) | IllegalArgumentException |
| T16 | finalPrice(30,false,-1) | IllegalArgumentException |
| T17 | finalPrice(30,false,0) | IllegalArgumentException |
| T18 | finalPrice(30,false,1) | 10000 |
| T19 | finalPrice(30,false,2) | 10000 |
| T20 | finalPrice(30,false,9) | 10000 |
| T21 | finalPrice(30,false,10) | 8500 |
| T22 | finalPrice(30,false,11) | 8500 |
| T23 | finalPrice(30,true,1) | 12000 |
| T24 | finalPrice(30,true,10), finalPrice(70,true,10) | 10200, 4080 |

T24 нь нийлмэл тооцоог том хүн болон ахмадын үнээр нэг JUnit тест дотор шалгана. Starter-ийн найман регресс тестийн хүчингүй нас, тэг хэмжээтэй бүлэг, 10 хүний хөнгөлөлтийн шалгалт T1, T17, T21-тэй давхцана. Үлдсэн регресс тестүүд нь 3, 12, 30, 70 насны ердийн үнэ болон амралтын өдрийн үнэ өсөх эсэхийг хамарна.
