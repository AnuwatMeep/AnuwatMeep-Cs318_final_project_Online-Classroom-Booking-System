# ระบบจองห้องเรียนออนไลน์ (Online Classroom Booking System)

โปรเจกต์นี้ถูกสร้างขึ้นด้วย **Java Spring Boot** และ **MongoDB (Embedded)** ตามความต้องการของคุณ

## สิ่งที่ทำไปแล้ว (Features)
1.  **ระบบล็อกอิน (Login)**: แยกสิทธิ์ระหว่าง Admin และ User (Student/Teacher)
2.  **จัดการห้องเรียน (Room Management)**: มีห้องเรียน 10 ห้อง (Room 101-110)
3.  **ระบบจอง (Booking)**: จองห้องเรียนได้ และระบบจะเช็คว่าเวลาซ้ำกันหรือไม่
4.  **อนุมัติการจอง (Approval)**: Admin สามารถกดอนุมัติหรือปฏิเสธคำขอได้

## วิธีการรันโปรแกรม (How to Run)

เนื่องจากคุณอาจจะยังไม่ได้ติดตั้ง Maven ในเครื่อง วิธีที่ง่ายที่สุดคือ:

1.  **เปิดโปรแกรม IntelliJ IDEA** (หรือ Eclipse)
2.  เลือกเมนู **Open** หรือ **Import Project**
3.  ไปที่โฟลเดอร์: `c:/Users/USER/Downloads/classroom-booking`
4.  เลือกไฟล์ `pom.xml` แล้วกด OK
5.  รอให้โปรแกรมโหลด Library สักครู่
6.  กดปุ่ม **Run** (รูปสามเหลี่ยมสีเขียว) ที่ไฟล์ `ClassroomBookingApplication.java`

## การใช้งาน (Usage)
เมื่อโปรแกรมรันเสร็จแล้ว ให้เปิด Browser ไปที่: `http://localhost:8080`

### บัญชีทดสอบ (Test Accounts)
ระบบยังไม่มีข้อมูลผู้ใช้ในตอนแรก ให้คุณไปที่หน้า **Register** (`/register`) เพื่อสมัครสมาชิก:
1.  สมัคร **Admin**: เลือก Role เป็น **ADMIN**
2.  สมัคร **Student**: เลือก Role เป็น **STUDENT**

จากนั้นลองเข้าสู่ระบบด้วย User ที่สมัครไว้
