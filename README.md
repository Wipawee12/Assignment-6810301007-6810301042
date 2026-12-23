# Rotten Potatoes — Iteration 0

![CI](https://github.com/Wipawee12/Assignment-6810301007-6810301042/actions/workflows/ci.yml/badge.svg)


โปรเจกต์คู่สำหรับรายวิชา Software Engineering (รหัส `6810301007` และ `6810301042`) — จัดทำ User Stories, Low-Fidelity Storyboard, Jira Backlog และตรวจสอบ baseline ของชุดทดสอบในรอบ **Iteration 0**

---

## สถานะโปรเจกต์ (Iteration 0)
- **Iteration:** 0 (Baseline & Documentation — ยังไม่เริ่มแก้โค้ดตาม AC ล่าสุด)
- **Velocity:** `0` (ยังไม่มี User Story ที่ผ่านการ Accepted)
- **Test Baseline:** `49 tests run, 0 failures, 0 errors, BUILD SUCCESS` (`.\mvnw.cmd -B clean test` เมื่อ 22 ธ.ค. 2026)

---

## สรุปงาน
Iteration 0 รวบรวมความต้องการของผู้ปกครองที่ต้องการคัดหนังให้ลูกตาม rating เป็น User Story 6 ข้อ พร้อม storyboard และตารางความเสี่ยง ส่วน acceptance scenario เขียนด้วยภาษา Gherkin ซึ่งใช้คำสำคัญกำหนดโครงสร้างของข้อกำหนดที่รันได้ [2] และมีครอบคลุมบางส่วนของ S1–S3 และ S6 โค้ดยังไม่ได้ทำตาม AC ล่าสุดครบทุกข้อ (ดู [docs/stories.md](docs/stories.md)) ในกิจกรรม A1 ทีมเขียนสัญญาของ `findByRating` ก่อนโค้ด เพราะ specification ทำหน้าที่เป็นข้อตกลงระหว่างผู้เขียนเมธอดกับผู้เรียกใช้ [1]

---

## เอกสารและลิงก์ที่เกี่ยวข้อง
- **User Stories (S1–S6):** [docs/stories.md](docs/stories.md)
- **Storyboard (S1–S6):** [docs/storyboard.md](docs/storyboard.md) (รูปภาพเก็บไว้ที่ `docs/images/`)
- **Jira (`SAM1`):** [SAM1-25 ถึง SAM1-30](https://cdti-team-m1m48lcm.atlassian.net/issues?jql=issueKey%20in%20(SAM1-25%2CSAM1-26%2CSAM1-27%2CSAM1-28%2CSAM1-29%2CSAM1-30))
  - `SAM1-25`: S1 | `SAM1-26`: S2 | `SAM1-27`: S3 | `SAM1-28`: S4 | `SAM1-29`: S5 | `SAM1-30`: S6
  - *หมายเหตุ:* โปรเจกต์ Jira `SAM1` ใช้ Issue Type แบบ `Task` ร่วมกับ Labels (`story`, `icebox`, `1pt`/`2pts`) ตาม workflow ที่มีอยู่
- **บันทึกการใช้ AI:** [docs/AI_LOG.md](docs/AI_LOG.md)
- **บันทึกงาน A1:** [docs/A1.md](docs/A1.md)

---

## สรุป User Stories (Rank 1–6)

| Rank | ID | Jira | สรุปความสามารถ | Points | สถานะ |
| :---: | :--- | :--- | :--- | :---: | :--- |
| 1 | **S1** | `SAM1-25` | กรองหนังตาม Rating + ปุ่ม `show all` ในเรตติ้งนั้น + ปุ่มแยกกลับหน้าหลัก | 2 | Icebox |
| 2 | **S2** | `SAM1-26` | ดูหนังใหม่สุด 5 เรื่องแรกและกด `show all` ดูทั้งหมดในหน้านั้น | 2 | Icebox |
| 3 | **S3** | `SAM1-27` | ค้นหาชื่อหนังได้ทั้งชื่อตรงและบางส่วนแบบ case-insensitive | 2 | Icebox |
| 4 | **S4** | `SAM1-28` | บังคับให้หนังทุกเรื่องต้องระบุ rating ก่อนบันทึก | 2 | Icebox |
| 5 | **S5** | `SAM1-29` | กันชื่อหนังซ้ำแบบไม่สนตัวพิมพ์เล็ก-ใหญ่โดยคำนึงถึงปีฉาย | 2 | Icebox |
| 6 | **S6** | `SAM1-30` | ดูรายชื่อหนังเรียง A→Z และกดสลับ Z→A ได้ | 1 | Icebox |

*(รายละเอียด Acceptance Criteria และความต่างจากโค้ด/เทสต์ปัจจุบันดูได้ที่ [docs/stories.md](docs/stories.md))*

---

## การรันทดสอบ (Test)

```powershell
.\mvnw.cmd -B clean test
```

---

## การใช้ AI
ทีมใช้ Claude และ Gemini ช่วยร่างและแก้ไขเอกสาร รวมถึงงานอื่นตามที่บันทึกไว้ใน [docs/AI_LOG.md](docs/AI_LOG.md)

---

## อ้างอิง
1. MIT 6.005. (2016). *Reading 7: Designing specifications*. https://web.mit.edu/6.005/www/sp16/classes/07-designing-specs/
2. Cucumber. (n.d.). *Gherkin reference*. https://cucumber.io/docs/gherkin/reference/
