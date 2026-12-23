# AI Log — Rotten Potatoes (Iteration 0)

บันทึกการใช้ AI ช่วยจัดทำเอกสารและภาพร่างของโปรเจกต์คู่ (`6810301007` และ `6810301042`) โดยไม่มีการแก้ไขโค้ดหรือชุดทดสอบเพิ่มเติมในรอบนี้

## 2026-12-23 — Stories, Storyboard, Jira & README
- **สิ่งที่ใช้ AI ช่วย:**
  - จัดโครงสร้างและสรุป User Stories `S1–S6` พร้อม Acceptance Criteria และตารางเทียบความต่างจาก baseline ใน `docs/stories.md`
  - สร้างภาพร่าง Low-Fidelity Storyboard (`S1–S3` และ `S4–S6`) สำหรับเก็บใน `docs/images/` และอ้างอิงใน `docs/storyboard.md`
  - เตรียมข้อความ Summary, Description และ Labels สำหรับสร้างการ์ด Jira `SAM1-25` ถึง `SAM1-30`
  - ร่างเนื้อหาสรุปสถานะ `Velocity = 0`, ลิงก์เอกสาร/Jira, อ้างอิง และ AI Disclosure ใน `README.md`
- **การตรวจทานและตัดสินใจของมนุษย์:**
  - ตรวจสอบ AC ให้ตรงกับคำยืนยันล่าสุดของลูกค้า และยืนยันว่า `S1–S6` ยังคงสถานะ `Icebox` / `Velocity = 0`
  - ปรับการสร้างการ์ดใน Jira (`SAM1`) ให้ใช้ `Task` + labels (`story`, `icebox`, `1pt`/`2pts`) ตาม workflow ที่มีอยู่
  - แก้ CI badge ใน `README.md` ให้ชี้ repo ที่ส่งจริง และยืนยันว่าไม่แตะโค้ดหรือผลเทสต์ `49 tests run, 0 failures, 0 errors`

## 2026-12-23 — แก้เอกสารด้วย Claude
- กู้ `docs/A1.md` ฉบับที่กรอกแล้ว แก้ README และหมายเหตุ S3, S5 ใน `docs/stories.md` และกู้แถว log เดิม
- ค้นและเปิดแหล่งอ้างอิง 2 แหล่ง ทีมต้องเปิดอ่านต้นฉบับก่อนส่ง

## A1
| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-21 | Wipawee12 and sinceresinni8959-crypto | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the Javadoc, 3 red on the draft; mutant caught | rejected the body; kept 1 test and the @see idea |

## บันทึกก่อนหน้า (22 ธ.ค.)

| วันที่ | งานที่ทำ | เครื่องมือ AI | สิ่งที่ได้จาก AI | การตรวจสอบและแก้ไขโดยทีม |
| :--- | :--- | :--- | :--- | :--- |
| 22 ธ.ค. 2569 | ร่างโครงสร้าง `README.md`, `docs/vision.md`, `docs/stories.md`, `docs/storyboard.md`, `docs/risks.md` | Claude / Gemini | โครงสร้างเอกสาร Markdown ตามเกณฑ์ Requirements Clinic | ลบเนื้อหา template Lab L1 ออก ตรวจสอบให้ตรงกับคลาสโดเมนจริง และรอเติมข้อมูลสัมภาษณ์ลูกค้า/ลิงก์ Board จริง |
| 22 ธ.ค. 2569 | ร่าง `movie_search.feature` และ step `searchMoviesByTitle` ใน `MovieSteps.java` | Gemini | Gherkin scenario (S3) และเมธอด Java step definition | ย้ายไฟล์มาไว้ถูกโฟลเดอร์ ลบอักขระ BOM และรัน `.\mvnw.cmd -B verify` ผ่าน 49/49 tests และ 0 Checkstyle violations |
