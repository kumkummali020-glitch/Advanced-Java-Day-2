package com.feedback.servlet;

import com.feedback.model.Feedback;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        String user = (String) req.getSession(false).getAttribute("user");
        Object activeUsers = getServletContext().getAttribute("activeUsers");

        out.println("<html><head><title>Student Feedback</title></head><body>");
        out.println("<h2>Student Feedback Portal</h2>");
        out.println("<p>Logged in as: <strong>" + esc(user) + "</strong> | Active Users: " + activeUsers + " | <a href='logout'>Logout</a></p><hr>");

        out.println("<h3>Submit Feedback</h3>");
        out.println("<form action='feedback' method='post'>");
        out.println("Course: <input type='text' name='course' required><br><br>");
        out.println("Rating (1-5): <input type='number' name='rating' min='1' max='5' value='5' required><br><br>");
        out.println("Comments: <br><textarea name='comments' rows='3' cols='40' required></textarea><br><br>");
        out.println("<input type='submit' value='Submit Feedback'>");
        out.println("</form><hr>");

        out.println("<h3>Submitted Feedback</h3>");
        List<Feedback> list = (List<Feedback>) getServletContext().getAttribute("feedbackList");
        if (list == null || list.isEmpty()) {
            out.println("<p>No feedback submitted yet.</p>");
        } else {
            out.println("<table border='1' cellpadding='6'><tr><th>Student</th><th>Course</th><th>Rating</th><th>Comments</th></tr>");
            synchronized (list) {
                for (Feedback f : list) {
                    out.println("<tr><td>" + esc(f.getStudent()) + "</td><td>" + esc(f.getCourse())
                            + "</td><td>" + f.getRating() + "/5</td><td>" + esc(f.getComments()) + "</td></tr>");
                }
            }
            out.println("</table>");
        }
        out.println("</body></html>");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String user = (String) req.getSession(false).getAttribute("user");
        String course = req.getParameter("course");
        String ratingStr = req.getParameter("rating");
        String comments = req.getParameter("comments");

        int rating = 5;
        try {
            rating = Integer.parseInt(ratingStr);
            if (rating < 1 || rating > 5) rating = 5;
        } catch (NumberFormatException ignored) {}

        if (course != null && !course.trim().isEmpty() && comments != null && !comments.trim().isEmpty()) {
            List<Feedback> list = (List<Feedback>) getServletContext().getAttribute("feedbackList");
            list.add(new Feedback(user, course.trim(), rating, comments.trim()));
        }
        resp.sendRedirect("feedback");
    }
}