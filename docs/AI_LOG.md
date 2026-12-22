# AI Usage Log

| วันที่ | งานที่ทำ | เครื่องมือ AI | สิ่งที่ได้จาก AI | การตรวจสอบและแก้ไขโดยทีม |
| :--- | :--- | :--- | :--- | :--- |
| 22 ธ.ค. 2569 | ร่างโครงสร้าง `README.md`, `docs/vision.md`, `docs/stories.md`, `docs/storyboard.md`, `docs/risks.md` | Claude / Gemini | โครงสร้างเอกสาร Markdown ตามเกณฑ์ Requirements Clinic | ลบเนื้อหา template Lab L1 ออก ตรวจสอบให้ตรงกับคลาสโดเมนจริง และรอเติมข้อมูลสัมภาษณ์ลูกค้า/ลิงก์ Board จริง |
| 22 ธ.ค. 2569 | ร่าง `movie_search.feature` และ step `searchMoviesByTitle` ใน `MovieSteps.java` | Gemini | Gherkin scenario (S3) และเมธอด Java step definition | ย้ายไฟล์มาไว้ถูกโฟลเดอร์ ลบอักขระ BOM และรัน `.\mvnw.cmd -B verify` ผ่าน 49/49 tests และ 0 Checkstyle violations |