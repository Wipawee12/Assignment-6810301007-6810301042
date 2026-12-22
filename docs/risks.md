# Risk Register (ตารางความเสี่ยง)

อัปเดตสำหรับ **Iteration 0 (6 Stories: S1–S6, Velocity = 0)** ครอบคลุมความเสี่ยงทั้งหมดที่อาจเกิดขึ้นตลอดรอบการพัฒนาและ Peer Review

| หมวด | ความเสี่ยง | โอกาส | ผลกระทบ | วิธีรับมือ |
| :--- | :--- | :---: | :---: | :--- |
| Scope & AC | Scope drift ของ S4 (บังคับ rating ทุกเรื่องต่างจากกฎเดิม) และฟีเจอร์ S1–S3, S5–S6 ยังไม่ครบตาม AC | สูง | สูง | ตรึง baseline ใน Iteration 0 บันทึกความต่างใน `docs/stories.md` และทบทวนกับลูกค้าก่อนแก้โค้ด |
| Customer | ลูกค้ายังไม่ยืนยันประเด็นการเลือกหลาย rating (S1) และเงื่อนไขกันซ้ำตามปีฉาย (S5) | กลาง | สูง | ยึดขอบเขตที่ตกลงเบื้องต้นชั่วคราว ขอคำยืนยันก่อนเริ่มลงมือ และแยกเป็นเงื่อนไขรอรับรอง |
| Prioritization | จัดลำดับสองรอบ (High/Medium/Low → เรียงกลุ่ม High ให้พอดี velocity) ไม่ตรงกัน หรือ estimate ต่ำเกินจริง | กลาง | กลาง | แบ่งรอบตามลำดับความสำคัญ คุมขนาด Story ไม่เกิน 2 points และปรับคิว Iteration 1 ตาม velocity จริง |
| Code & Domain | แก้โค้ดหรือ domain class แล้วทำพฤติกรรมเดิมพัง / ขัดกับ Gherkin feature ที่มีอยู่ | กลาง | สูง | แก้ทีละ Story แบบ branch/PR และรันชุดทดสอบซ้ำทุกครั้งก่อน merge |
| Tests & Coverage | เทสต์ไม่ครอบคลุม happy/sad path หรือ JaCoCo coverage ตกต่ำกว่าเกณฑ์ | กลาง | สูง | เพิ่มเทสต์แยกกรณีขอบเขต (เช่น ว่าง, ซ้ำ, เกินเพดาน) และตรวจ coverage ก่อน push |
| CI & Build | CI แดงก่อนวันตรวจ/รีวิว จาก Checkstyle, JaCoCo, dependency/Maven wrapper หรือ network/cache | กลาง | สูง | รัน `.\mvnw.cmd -B clean test` ในเครื่องก่อน push และตรวจสถานะ GitHub Actions ให้เขียว |
| Board & Velocity | นับ Velocity ผิด (เช่น เผลอนับ `Delivered` หรือ `In Progress` เป็น `Accepted`) หรือ label/สถานะใน Jira ไม่ตรงกัน | ต่ำ | กลาง | ยึดนิยาม Velocity = ผลรวม points ของ Story ที่ `Accepted` เท่านั้น และตรวจ `SAM1-25`–`SAM1-30` ให้สอดคล้องกัน |
| Docs & Assets | ลิงก์ใน `README.md` ผิด path, CI badge ไม่ขึ้น หรือรูปใน `docs/images/` แตกบน GitHub | ต่ำ | กลาง | ตรวจหน้า render จริงบน GitHub หลัง push ทุกครั้ง |
| AI & Compliance | ใช้ AI ร่างเอกสาร/ภาพแล้วไม่บันทึกหรือมีจุดคลาดเคลื่อนจากความจริงของ repo | ต่ำ | กลาง | บันทึกใน `AI_LOG.md` + AI Disclosure ใน `README.md` และให้ทีมตรวจทานก่อน commit |
| Peer Review | เข้าใจเกณฑ์ 6 ข้อไม่ตรงกับทีมคู่ หรือแสดงหลักฐานไม่ครบ/ตอบคำถามจุดอ่อนไม่ได้ | กลาง | กลาง | เตรียมเปิดหลักฐานสด (Actions, Jira, README/docs) และสรุปจุดเสี่ยง/ข้อจำกัดล่วงหน้า |
| Collaboration | ทำงานชนกันข้าม branch, merge conflict หรือสมาชิกติดภารกิจช่วงใกล้เดดไลน์ | ต่ำ | สูง | แยกงานตาม Story/ไฟล์, sync `main` บ่อยๆ และเผื่อเวลาสำรองก่อนส่ง |
