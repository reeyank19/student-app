STUDENT REGISTRATION + MARKS MANAGEMENT (JSP / SERVLETS / MVC)

REQUIREMENTS
- JDK 17 or newer
- Apache Tomcat 10.1 (Jakarta Servlet 6)
- Maven

RUN IN VS CODE / TERMINAL
1. Open the student-app folder in VS Code.
2. Open Terminal in that folder.
3. Run: mvn clean package
4. This creates target/student-app.war.
5. Copy student-app.war into Tomcat's webapps folder.
6. Start Tomcat.
7. Open: http://localhost:8080/student-app/

APPLICATION 1: STUDENT REGISTRATION
- register.jsp displays the HTML form.
- RegisterServlet receives the POST request at /register.
- It reads name, email and course using request.getParameter().
- It creates a Student model object and stores it in the user's HttpSession.
- It forwards to registration-success.jsp to show the result.

APPLICATION 2: STUDENT MARKS MANAGEMENT USING MVC
- Model: Mark.java stores student name, subject and score; MarkDAO.java stores/retrieves marks.
- View: /WEB-INF/views/marks.jsp displays the form and marks table.
- Controller: MarksController.java handles GET and POST requests, validates input, updates the model/DAO, and forwards or redirects.
- /WEB-INF prevents users from opening the view JSP directly; it is reached through the controller.

IMPORTANT
This is a classroom demonstration and uses in-memory storage (ArrayList), not a database. Marks are cleared when Tomcat/application restarts. Registration data is stored in the browser user's session and is cleared when that session expires.
Use Tomcat 10.1+ because the source imports jakarta.servlet.*. For Tomcat 9, javax.servlet imports and dependencies would be required.
