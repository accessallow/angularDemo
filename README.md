# angularDemo: AngularJS + Java Servlet Student Table

A small 2015 training exercise: an AngularJS 1.3 page that reads student records from a Java Servlet JSON endpoint and lets you add, delete and search them in the page.

![Java](https://img.shields.io/badge/Java-8-orange?logo=openjdk)
![Servlet](https://img.shields.io/badge/Java%20Servlet-2.5-007396?logo=openjdk)
![AngularJS](https://img.shields.io/badge/AngularJS-1.3-E23237?logo=angularjs&logoColor=white)
![jQuery](https://img.shields.io/badge/jQuery-2.1-0769AD?logo=jquery&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-3-7952B3?logo=bootstrap&logoColor=white)
![Tomcat](https://img.shields.io/badge/Apache%20Tomcat-8-F8DC75?logo=apachetomcat&logoColor=black)

## Overview

This Eclipse Dynamic Web Project was written during a 2015 training batch. It shows the basic pattern of a JavaScript front end that calls a Java back end for JSON:

- a **Servlet** (`StudentController`) builds a JSON array of `Student` objects with `json-simple`
- an **AngularJS** controller fetches it with `$http` and binds it to a Bootstrap table

## Features

- `GET /StudentController` returns a JSON list of students (name, batch, marks, email, city, contact) from an in-memory list in `DBService`
- AngularJS page (`index.jsp`):
  - loads the students and shows them in a table
  - adds a new student from inline form fields
  - deletes a student row
  - searches as you type with the `filter` pipe
  - shows or hides the table
- Two smaller demos that compare two-way binding in AngularJS (`angular.jsp`) with a manual jQuery `keyup` handler (`jquery.jsp`)

## Tech Stack

| Area | Technology |
|---|---|
| Backend | Java 8, Java Servlet API 2.5, json-simple 1.1.1 |
| Frontend | AngularJS 1.3.15, jQuery 2.1.3, Bootstrap 3.3.5 (from CDN) |
| Server / IDE | Apache Tomcat 8, Eclipse WTP |

## Project Structure

```
src/com/tcs/controller/
├── StudentController.java   HttpServlet that writes the JSON array
├── DBService.java           in-memory sample data
├── Student.java             model + toJSON()
└── JSONTest.java            json-simple scratch test
WebContent/
├── index.jsp                AngularJS student table
├── script.js                Angular module + StudentController
├── angular.jsp / jquery.jsp binding comparison demos
└── WEB-INF/web.xml          servlet mappings
```

## Getting Started

1. Import the folder into Eclipse as an existing project (Dynamic Web Project).
2. Add an Apache Tomcat 8 runtime and deploy the project.
3. Open `http://localhost:8080/<context>/index.jsp`.

> `script.js` calls `http://localhost:8080/JSonTester/StudentController`. If you deploy under a different context path, change this URL.

---

Built by [Pankaj Tiwari](https://github.com/accessallow) · [Portfolio](https://accessallow.github.io)
