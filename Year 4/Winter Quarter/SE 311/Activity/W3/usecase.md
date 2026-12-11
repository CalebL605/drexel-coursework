# Use Case Diagram for Student Transcript Management System

```plantuml
@startuml
left to right direction

actor Student
actor Faculty
actor Administrator
actor "Transcript System" as System

usecase "Login" as UC0
usecase "View Unofficial Transcript" as UC1
usecase "Request Official Transcript" as UC2
usecase "Update Grades" as UC3
usecase "Approve Transcript Request" as UC4
usecase "Generate Transcript" as UC5
usecase "Send Transcript to Third Party" as UC6
usecase "Logout" as UC7

Student --> UC0
Student --> UC1
Student --> UC2
Student --> UC7

Faculty --> UC0
Faculty --> UC3
Faculty --> UC7

Administrator --> UC0
Administrator --> UC4
Administrator --> UC7

UC0 <-- System
UC1 <-- System
UC2 <-- System
UC3 <-- System
UC4 <-- System
UC5 <-- System
UC6 <-- System
UC7 <-- System

@enduml
```

---

## Architecturally Significant Requirement (ASR) Scenarios

### ASR 1: View Transcript

**Initiator:** Student  
**Scenario:** A student should be able to view their academic transcript online so that they can review their completed courses, grades, and GPA at any time without requesting staff assistance.

---

### ASR 2: Request Official Transcript

**Initiator:** Student  
**Scenario:** A student should be able to request an official transcript through the system so that they can have it sent to employers or other educational institutions efficiently. System should notify an administrator for approval.

---

### ASR 3: Approve Transcript

**Initiator:** Administrator
**Scenario:** An administrator should review and approve transcript requests so that the system can generate and send official transcripts to the third parties as requested by students.

---

### ASR 4: Update Grades

**Initiator:** Faculty
**Scenario:** Faculty or professors should be able to update student grades in the system so that the academic records are accurate and up-to-date to reflect the students' performance and allow students to view their updated grades.

---

### ASR 5: Login and Logout

**Initiator:** Student, Faculty, Administrator  
**Scenario:** Users should be able to securely log in and log out of the transcript management system so that their personal and academic information is protected and only accessible to authorized individuals. This also protects the integrity of the system by ensuring that only authenticated users can perform actions within the system.
