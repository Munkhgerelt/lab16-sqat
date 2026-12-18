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
| T2 | basePrice(0), basePrice(1), basePrice(4), basePrice(5) | 0 |
| T3 | basePrice(6), basePrice(16), basePrice(17) | 5000 |
| T4 | basePrice(18), basePrice(63), basePrice(64) | 10000 |
| T5 | basePrice(65), basePrice(119), basePrice(120) | 4000 |
| T6 | basePrice(121) | IllegalArgumentException |
| T7 | finalPrice(30,false,1), finalPrice(30,false,2) | 10000 |
| T8 | finalPrice(30,true,1) | 12000 |
| T9 | finalPrice(30,false,9) | 10000 |
| T10 | finalPrice(30,false,10), finalPrice(30,false,11) | 8500 |
| T11 | finalPrice(30,true,10) | 10200 |
| T12 | finalPrice(30,false,0) | IllegalArgumentException |
