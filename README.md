# 🏆 Sports Equipment Management System 




| Muhammad Bilal | 24P-0738 |
| Muhammad Zaid | 24P-0534 |
| Muhammad Farhan | 24P-0701 |

---

## 📋 Project Overview

A Java Swing desktop application for managing sports equipment at FAST-NUCES.


### Use Cases Implemented


| UC-01 | User Login & Registration |
| UC-02 | Browse Equipment & Submit Borrow Request |
| UC-03 | Approve / Reject Request (Sports Head) |
| UC-04 | Issue Equipment to Borrower |
| UC-05 | Return Equipment + Auto Fine Calculation |
| UC-06 | Manage Inventory (Add / Edit Equipment) |

---

## 🚀 How to Run

### Requirements
- Java 11 or higher (JRE)
- No additional dependencies needed (no external JARs!)

### Option 1 – Run the JAR directly
```bash
java -jar SEMS.jar
```

### Option 2 – Compile and Run from Source
```bash
# Compile
find src -name "*.java" > sources.txt
javac -d out -sourcepath src @sources.txt

# Run
java -cp out Main
```

---

## 🔑 Default Login Credentials

| Role | Email | Password |

| Sports Head (Admin) | admin@fast.edu.pk | admin123 |
| Student | ali@fast.edu.pk | pass123 |
| Student | sara@fast.edu.pk | pass123 |
| Teacher | aslam@fast.edu.pk | pass123 |

---

## 🏗️ Architecture: Design to Code Mapping

```
Design Artifact          →  Java Implementation
─────────────────────────────────────────────────
Class Diagram            →  src/model/*.java
  User (abstract)        →  User.java (abstract class)
  Student/Teacher/Head   →  Student.java, Teacher.java, SportsHead.java
  Equipment              →  Equipment.java
  Request                →  Request.java
  Issuance               →  Issuance.java
  Fine                   →  Fine.java
  Notification           →  Notification.java
  MaintenanceSchedule    →  MaintenanceSchedule.java
  AuditLog               →  AuditLog.java

Use Case Diagram         →  src/gui/panels/*.java
  UC-01 Login            →  LoginFrame.java, RegisterDialog.java
  UC-02 Request          →  EquipmentCatalogPanel.java
  UC-03 Approve/Reject   →  ApprovalPanel.java
  UC-04 Issue            →  IssueEquipmentPanel.java
  UC-05 Return           →  ReturnEquipmentPanel.java
  UC-06 Manage Inventory →  InventoryPanel.java

Sequence Diagram         →  src/service/*.java
  AuthService            →  Login flow (authenticate → redirect)
  RequestService         →  Submit → Approve → Issue → Return
  FineService            →  Auto fine on return

State Machine Diagram    →  Equipment.status field
  AVAILABLE → BORROWED → RETURNED → MAINTENANCE → RETIRED

Activity Diagram         →  RequestService.java full flow
```

---

## 📁 Project Structure

```
SportsEquipmentMS/
├── src/
│   ├── Main.java                      # Entry point
│   ├── model/                         # From Class Diagram
│   │   ├── User.java (abstract)
│   │   ├── Student.java
│   │   ├── Teacher.java
│   │   ├── SportsHead.java
│   │   ├── Equipment.java
│   │   ├── Request.java
│   │   ├── Issuance.java
│   │   ├── Fine.java
│   │   ├── Notification.java
│   │   ├── MaintenanceSchedule.java
│   │   └── AuditLog.java
│   ├── database/
│   │   └── DatabaseManager.java       # Singleton data layer
│   ├── service/                       # Business logic
│   │   ├── AuthService.java
│   │   ├── EquipmentService.java
│   │   ├── RequestService.java
│   │   └── FineService.java
│   └── gui/
│       ├── LoginFrame.java
│       ├── RegisterDialog.java
│       ├── StudentDashboard.java
│       ├── SportsHeadDashboard.java
│       ├── utils/
│       │   └── UITheme.java          
│       └── panels/
│           ├── StudentHomePanel.java
│           ├── AdminHomePanel.java
│           ├── EquipmentCatalogPanel.java
│           ├── ApprovalPanel.java
│           ├── AllRequestsPanel.java
│           ├── IssueEquipmentPanel.java
│           ├── ReturnEquipmentPanel.java
│           ├── InventoryPanel.java
│           ├── MyRequestsPanel.java
│           ├── BorrowHistoryPanel.java
│           ├── FinesPanel.java
│           ├── MyFinesPanel.java
│           ├── NotificationsPanel.java
│           └── UsersPanel.java
├── data/                              # Auto-created CSV data files
├── SEMS.jar                           # Executable JAR
└── README.md
```


## ✅ Functional Requirements Coverage


| FR-01 Login/Registration | ✅ |
| FR-02 Role Based Access | ✅ |
| FR-03 Equipment Catalogue | ✅ |
| FR-04 Equipment Request | ✅ |
| FR-05 Request Approval | ✅ |
| FR-06 Equipment Issuing | ✅ |
| FR-07 Equipment Return | ✅ |
| FR-08 Inventory Management | ✅ |
| FR-09 Condition Tracking | ✅ |
| FR-10 Overdue Notifications | ✅ |
| FR-11 Fine Calculation | ✅ |
| FR-13 Search and Filter | ✅ |
| FR-16 Borrowing History | ✅ |
| FR-18 Dashboard | ✅ |
| FR-19 Sport Categories | ✅ |
