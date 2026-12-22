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
