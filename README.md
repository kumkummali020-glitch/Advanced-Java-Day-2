# TCET Advanced Java Internship - Day 2

10 Practical Servlet Programs + 2 Mini-Projects built with **JDK 17+**, **Jakarta Servlet API 6.0.0**, **Maven (WAR)**, and **Apache Tomcat 10.1.62**.

## Projects & Localhost URLs

### Practical Programs (1-10)
1. `01-hello-servlet` - Basic `@WebServlet` Hello World -> `http://localhost:8080/01-hello-servlet/hello`
2. `02-servlet-lifecycle` - `init()`, `doGet()`, `destroy()`, `loadOnStartup` -> `http://localhost:8080/02-servlet-lifecycle/life`
3. `03-http-request-response` - Request headers, params, response headers -> `http://localhost:8080/03-http-request-response/info?name=Asha`
4. `04-webxml-configuration` - `web.xml` servlet mapping, `init-param`, `context-param`, 404 error page -> `http://localhost:8080/04-webxml-configuration/hello`
5. `05-servletconfig-servletcontext` - `ServletConfig` vs `ServletContext` -> `http://localhost:8080/05-servletconfig-servletcontext/greet`
6. `06-servlet-attributes-scopes` - Request, Session, Application scopes -> `http://localhost:8080/06-servlet-attributes-scopes/set-attributes`
7. `07-request-dispatcher` - `forward()`, `include()`, `sendRedirect()` -> `http://localhost:8080/07-request-dispatcher/`
8. `08-registration-get-post` - Registration form with GET & POST -> `http://localhost:8080/08-registration-get-post/`
9. `09-cookies-session-urlrewriting` - Cookies, `HttpSession`, `encodeURL()` -> `http://localhost:8080/09-cookies-session-urlrewriting/`
10. `10-filters-listeners` - `LogFilter`, `AuthFilter`, `ServletContextListener`, `HttpSessionListener` -> `http://localhost:8080/10-filters-listeners/`

### Mini-Projects (11-12)
11. `11-online-book-store` - Full Online Book Store (Login, Catalogue, Cart, Checkout, Cookies, Session, Filters, Listeners) -> `http://localhost:8080/11-online-book-store/`
12. `12-student-feedback-portal` - Student Feedback Portal (Login, Feedback Form & List in `ServletContext`, `AuthFilter`, Active-User Listener) -> `http://localhost:8080/12-student-feedback-portal/`

## Demo Credentials (Mini-Projects 11 & 12)
- **Username:** `student`
- **Password:** `java123`

## Build & Run
```bash
cd 11-online-book-store
mvn clean package
# Copy target/*.war to Tomcat's webapps/ folder and start Tomcat
```