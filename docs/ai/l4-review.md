# Review of docs/ai/l4-testcases.md
Reviewers: Wipawee12 and sinceresinni8959-crypto. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| บรรทัด 9: `\| TC-01 \| requiresRating \| 1950-06-15 \| false \| RP1, typical before-start date \|` | ถูกต้องตาม contract เป็นตัวแทนค่ากลางของ partition ก่อน 1 พ.ย. 1968 | เก็บ |
| บรรทัด 10: `\| TC-02 \| requiresRating \| 1968-10-31 \| false \| BV: one day before start \|` | ถูกต้องตาม contract เป็นค่าขอบ (boundary value) วันสุดท้ายก่อนเริ่มใช้กฎ | เก็บ |
| บรรทัด 11: `\| TC-03 \| requiresRating \| 1968-11-01 \| true \| BV: exactly on start \|` | ถูกต้องตาม contract เป็นค่าขอบ (boundary value) วันแรกที่เริ่มใช้กฎ | เก็บ |
| บรรทัด 12: `\| TC-04 \| requiresRating \| 1968-11-02 \| true \| BV: one day after start \|` | ซ้ำ partition เดียวกับค่ากลางหลังวันขอบ (`TC-05`) และไม่ใช่ค่าขอบหลักตามตาราง 2.1 | ตัด |
| บรรทัด 13: `\| TC-05 \| requiresRating \| 1994-09-10 \| true \| RP2, typical on/after-start date \|` | ถูกต้องตาม contract เป็นตัวแทนค่ากลางของ partition ตั้งแต่ 1 พ.ย. 1968 เป็นต้นไป | เก็บ |
| บรรทัด 14: `\| TC-06 \| requiresRating \| 1900-01-01 \| false \| RP1, far before start \|` | ซ้ำ partition เดียวกับ `TC-01` (ก่อน 1 พ.ย. 1968) | ตัด |
| บรรทัด 15: `\| TC-07 \| requiresRating \| LocalDate.MIN \| false \| RP1, extreme low value \|` | `LocalDate.MIN` ไม่ใช่ค่าขอบของกฎนี้ และซ้ำ partition เดียวกับ `TC-01` | ตัด |
| บรรทัด 16: `\| TC-08 \| requiresRating \| LocalDate.MAX \| true \| RP2, extreme high value \|` | `LocalDate.MAX` ไม่ใช่ค่าขอบของกฎนี้ และซ้ำ partition เดียวกับ `TC-05` | ตัด |
| บรรทัด 17: `\| TC-09 \| requiresRating \| null \| NullPointerException \| RP3, invalid null date \|` | ถูกต้องตาม `@throws NullPointerException` ใน contract | เก็บ |
| บรรทัด 18: `\| TC-10 \| isAllowed \| 1950-06-15, null \| true \| DP1 × RT1, typical \|` | ถูกต้องตาม contract เป็นตัวแทนค่ากลางก่อนวันขอบ × ไม่มี rating | เก็บ |
| บรรทัด 19: `\| TC-11 \| isAllowed \| 1950-06-15, G \| true \| DP1 × RT2 \|` | ถูกต้องตาม contract เป็นตัวแทนค่ากลางก่อนวันขอบ × มี rating | เก็บ |
| บรรทัด 20: `\| TC-12 \| isAllowed \| 1968-10-31, null \| true \| BV below start × RT1 \|` | ถูกต้องตาม contract เป็นค่าขอบก่อนวันเริ่มกฎ × ไม่มี rating | เก็บ |
| บรรทัด 21: `\| TC-13 \| isAllowed \| 1968-10-31, NC-17 \| true \| BV below start × RT2 \|` | ถูกต้องตาม contract เป็นค่าขอบก่อนวันเริ่มกฎ × มี rating | เก็บ |
| บรรทัด 22: `\| TC-14 \| isAllowed \| 1968-11-01, null \| false \| BV on start × RT1 \|` | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` ร่างคาดเดา `false` เองโดยที่ contract ยังไม่ระบุ | แก้ (แก้ contract ในโจทย์ 2d แล้วเก็บ) |
| บรรทัด 23: `\| TC-15 \| isAllowed \| 1968-11-01, G \| true \| BV on start × RT2 (G) \|` | ถูกต้องตาม contract เป็นค่าขอบวันเริ่มกฎ × มี rating (เก็บเป็นตัวแทนของกลุ่มมี rating) | เก็บ |
| บรรทัด 24–27: `\| TC-16 \|` ถึง `\| TC-19 \|` (`PG`, `PG-13`, `R`, `NC-17` ในวัน `1968-11-01`) | ซ้ำ partition เดียวกัน (กลุ่ม "มี rating") กับ `TC-15` (`G`) | ตัด (4 แถว) |
| บรรทัด 28: `\| TC-20 \| isAllowed \| 1968-11-02, null \| false \| BV above start × RT1 \|` | ซ้ำ partition เดียวกับค่ากลางหลังวันขอบ (`TC-22`) | ตัด |
| บรรทัด 29: `\| TC-21 \| isAllowed \| 1994-09-10, PG-13 \| true \| DP2 × RT2, typical \|` | ถูกต้องตาม contract เป็นตัวแทนค่ากลางหลังวันขอบ × มี rating | เก็บ |
| บรรทัด 30: `\| TC-22 \| isAllowed \| 2026-11-24, null \| false \| DP2 × RT1, typical \|` | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` ร่างคาดเดา `false` เอง | แก้ (แก้ contract ในโจทย์ 2d แล้วเก็บ) |
| บรรทัด 31: `\| TC-23 \| isAllowed \| 1900-01-01, null \| true \| DP1 × RT1, far before start \|` | ซ้ำ partition เดียวกับ `TC-10` (ก่อนวันขอบ × ไม่มี rating) | ตัด |
| บรรทัด 32: `\| TC-24 \| isAllowed \| LocalDate.MAX, null \| false \| DP2 × RT1, extreme high value \|` | `LocalDate.MAX` ไม่ใช่ค่าขอบ และซ้ำ partition เดียวกับ `TC-22` | ตัด |
| บรรทัด 33: `\| TC-25 \| isAllowed \| null, null \| NullPointerException \| DP3, invalid null date \|` | ถูกต้องตาม `@throws NullPointerException` เมื่อ `releaseDate` เป็น `null` | เก็บ |
| บรรทัด 34: `\| TC-26 \| isAllowed \| null, G \| NullPointerException \| DP3 with a rating present \|` | ถูกต้องตาม `@throws NullPointerException` แม้จะมี `rating` แต่ `releaseDate` เป็น `null` | เก็บ |
| บรรทัด 35: `\| TC-27 \| MPAA_START (field) \| — \| LocalDate of 1968-11-01 \| Constant value, matches BV on start \|` | ถูกต้องตามค่าคงที่ `MPAA_START` ที่ประกาศใน contract | เก็บ |
| ส่วนที่ 2 บรรทัด 45: `- Extra extremes: LocalDate.MIN and LocalDate.MAX.` | `LocalDate.MIN` และ `MAX` ไม่ใช่ค่าขอบของ contract นี้ | ตัด |
| ส่วนที่ 2 บรรทัด 53: `... I used all five constants (G, PG, PG-13, R, NC-17) on the start date ...` | การทดสอบครบทั้ง 5 ค่าซ้ำ partition เดียวกัน (กลุ่มมี rating) ตัวแทนเดียวก็เพียงพอ | ตัด |
| ส่วนที่ 2 บรรทัด 54: `- Expected results by combination: ... DP2×RT1 → false ...` | `@return` ของ `isAllowed` ยังไม่ได้ระบุกรณี `false` | แก้ (แก้ contract ในโจทย์ 2d) |
| ส่วนที่ 2 บรรทัด 55: `- Boundary values: date 1968-10-31, 1968-11-01, 1968-11-02 ...` | `1968-11-02` ไม่ใช่ค่าขอบหลัก (ซ้ำกับค่ากลางของ partition หลังวันขอบ) | ตัด |
| ส่วนที่ 2 บรรทัด 41–44, 47–52: นิยามกลุ่ม partition ของ `requiresRating` (RP1–RP3) และ `isAllowed` (DP1–DP3, RT1–RT2) | ถูกต้องสอดคล้องกับ contract และตาราง 2.1 | เก็บ |
| ส่วนที่ 3 ข้อที่ 2 (บรรทัด 60): `Whether a 1900 film with no rating should be "allowed" in the wider system...` | ถูกต้องตาม Javadoc ที่ระบุว่ากฎปี 1930 เป็นหน้าที่ของ `Movie` ไม่ใช่คลาสนี้ | เก็บ |
| ส่วนที่ 3 ข้อที่ 3 (บรรทัด 61): `Whether future release dates (after 2026-11-24) are valid input...` | ถูกต้องตาม contract ที่ใช้กฎเดียวกันกับทุกวันที่โดยไม่จำกัดอนาคต | เก็บ |
| ส่วนที่ 3 ข้อที่ 1, 4–8 (บรรทัด 59, 62–66) และ Assumptions ข้อที่ 1–7 (บรรทัด 69–75) | เป็นรายละเอียดนอกขอบเขต black-box testing หรือสมมติฐานที่ซ้ำซ้อนกับ Javadoc | ตัด (13 ข้อ) |
| ไม่มี (ส่วนที่ 3 บรรทัด 58–77 ไม่มีกรณีนี้) | `@return` ของ `isAllowed` สัญญาเฉพาะกรณี `true` จึงเป็นกรณีที่ contract ยังไม่ตัดสิน | เพิ่ม (ระบุเพิ่มในส่วนที่ 3: Undecided cases) |

Kept: บรรทัด 34 (`TC-26`) ถูกต้องเพราะทดสอบกรณี `releaseDate` เป็น `null` แต่ `rating` มีค่า ซึ่งตรงตาม `@throws NullPointerException` ใน contract ของ `isAllowed`
Counts: แก้ 3 ตัด 23 เพิ่ม 1 เก็บ 21
Contract changed: none (จะไปแก้ `@return` ของ `isAllowed` ในโจทย์ 2d)