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

## 🌐 REST API

### 👨‍⚕️ Doctor

| Function       | Method   | URL                    |
|----------------|----------|------------------------|
| Doctor List    | GET      | `/api/v1/doctors`      |
| Doctor Details | GET      | `/api/v1/doctors/{id}` |
| Add Doctor     | POST     | `/api/v1/doctors`      |
| Update Doctor  | PUT      | `/api/v1/doctors/{id}` |
| Delete Doctor  | DELETE   | `/api/v1/doctors/{id}` |

### 🏥 Patient
| Function       | Method   | URL                    |
|----------------|----------|------------------------|

### 📅 Appointment

| Function       | Method   | URL                    |
|----------------|----------|------------------------|
| Appointment List By Doctor   | GET      | `/api/v1/doctors/{doctorId}/appointments`      |

### 💊 Prescription

| Function       | Method   | URL                    |
|----------------|----------|------------------------|
| Prescription Details By Patient | GET      | `/api/v1/patients/{patientId}/prescriptions/{prescriptionId}` |
| Add Prescription By Patient     | POST     | `/api/v1/patients/{patientId}/prescriptions`      |

### 🩻 Medical Record
| Function       | Method   | URL                    |
|----------------|----------|------------------------|

---

## 📡 HTTP Status Codes

| Situation                          | HTTP Status                   | Reason                               |
|------------------------------------|-------------------------------|--------------------------------------|
| Case 1 - Patient Name Blank        | **400 Bad Request**           | Missing required data in the request |
| Case 2 - Record ID = 999 Not Found | **404 Not Found**             | Resource Does Not Exist              |
| Case 3 - Database Crash            | **500 Internal Server Error** | Internal server error                |
| Case 4 - Age = -5                  | **400 Bad Request**           | Invalid input data                   |

---

## 📐 RESTful API Design Convention

This project follows RESTful API principles. Each resource has its own controller and follows a consistent URL structure.

### 🔗 URL Structure

```
/api/v1/{resources}
```

Where:

- `api` – API prefix.
- `v1` – API version.
- `{resources}` – Resource name in **plural**.

Examples:

```
/api/v1/doctors
/api/v1/patients
/api/v1/appointments
/api/v1/insurances
```

---

### 🛠️ Standard CRUD Endpoints

Every resource exposes the same CRUD endpoints.

| Action | Method | Endpoint |
|--------|--------|----------|
| List | GET | `/api/v1/{resources}` |
| Get | GET | `/api/v1/{resources}/{id}` |
| Create | POST | `/api/v1/{resources}` |
| Update | PUT | `/api/v1/{resources}/{id}` |
| Delete | DELETE | `/api/v1/{resources}/{id}` |

Example (`Doctor`):

| Method | Endpoint |
|--------|----------|
| GET | `/api/v1/doctors` |
| GET | `/api/v1/doctors/{id}` |
| POST | `/api/v1/doctors` |
| PUT | `/api/v1/doctors/{id}` |
| DELETE | `/api/v1/doctors/{id}` |

---

### 🌳 Nested Resources

Use nested resources to represent **parent-child** relationships.

```
/api/v1/{parent}/{parentId}/{child}
```

Examples:

```
GET    /api/v1/doctors/{doctorId}/appointments
GET    /api/v1/patients/{patientId}/prescriptions/{prescriptionId}
POST   /api/v1/patients/{patientId}/prescriptions
```

---

### 🏷️ Naming Rules

- Use **plural nouns** for resource names.
- Do not use verbs in URLs.
- Use **kebab-case** for multi-word resources.
- Use `{id}` or `{resourceId}` for path variables when clarification is needed.

✔ Good

```
/api/v1/doctors
/api/v1/patients
/api/v1/medical-records
```

✘ Bad

```
/api/getDoctors
/api/createDoctor
/api/updateDoctor
```

---

### 🎮 Controller Convention

Each resource has its own controller.

```
DoctorController
PatientController
AppointmentController
InsuranceController
```

Controllers should only:

- Handle HTTP requests.
- Validate input.
- Delegate business logic to the Service layer.
- Return standardized responses.

---

### 🔖 API Versioning

All endpoints are versioned.

```
/api/v1/...
```

Future versions should use a new prefix.

```
/api/v2/...
```

---

### ➕ Extending the API

To add a new resource:

1. Create the Entity.
2. Create the DTO(s).
3. Create the Repository.
4. Create the Service (Interface & Implementation).
5. Create the Controller.

Follow the same REST conventions without modifying existing resources.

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