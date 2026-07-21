﻿<div align="center">

# ☕ Java Assignment

### **IOC-Session10: Hospital Management System**

</div>

---

### 📚 Course Information

|                 |                                                                    |
|-----------------|--------------------------------------------------------------------|
| **Institution** | RIKKEI EDUCATION                                                   |
| **Course**      | IOC - Java Web Services And Security                               |
| **Class**       | PTHB260316 - Java Backend                                          |
| **Session**     | Session10 - Troubleshooting common errors, Naming convention       |
| **Instructor**  | Pham Tuan Binh - Github: [tuan-binh](https://github.com/tuan-binh) |

---

## REST API

### Doctor

| Function       | Method   | URL                    |
|----------------|----------|------------------------|
| Doctor List    | GET      | `/api/v1/doctors`      |
| Doctor Details | GET      | `/api/v1/doctors/{id}` |
| Add Doctor     | POST     | `/api/v1/doctors`      |
| Update Doctor  | PUT      | `/api/v1/doctors/{id}` |
| Delete Doctor  | DELETE   | `/api/v1/doctors/{id}` |

---

## HTTP Status Codes

| Situation                          | HTTP Status                   | Reason                               |
|------------------------------------|-------------------------------|--------------------------------------|
| Case 1 - Patient Name Blank        | **400 Bad Request**           | Missing required data in the request |
| Case 2 - Record ID = 999 Not Found | **404 Not Found**             | Resource Does Not Exist              |
| Case 3 - Database Crash            | **500 Internal Server Error** | Internal server error                |
| Case 4 - Age = -5                  | **400 Bad Request**           | Invalid input data                   |

---

## 👨‍💻 Author

|               |                                                                             |
|---------------|-----------------------------------------------------------------------------|
| **Full Name** | Nguyen Que Phong                                                            |
| **Email**     | [nguyenquephong13062003@gmail.com](mailto:nguyenquephong13062003@gmail.com) |
| **Phone**     | [0908130603](tel:+84908130603)                                              |

---

<div align="center">

**Made with ❤️ using Java**

</div>