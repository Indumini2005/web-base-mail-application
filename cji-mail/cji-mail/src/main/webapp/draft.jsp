<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.cji.dto.MailDTO"%>
<%@ page import="com.cji.dto.UserDTO"%>
<%
    UserDTO user = (UserDTO) session.getAttribute("UserDTO");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<MailDTO> drafts = (List<MailDTO>) request.getAttribute("drafts");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Drafts</title>
<style>
body { font-family: Arial, sans-serif; background: #fdf6f0; margin: 0; padding: 0; }

header {
    background: #f0932b;
    color: white;
    padding: 15px 20px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}
header h2 { margin: 0; }

nav button {
    background: white;
    color: #f0932b;
    border: none;
    padding: 8px 15px;
    margin-right: 5px;
    border-radius: 5px;
    cursor: pointer;
    font-weight: bold;
}
nav button:hover { background: #f5a623; color: white; }

.container { max-width: 900px; margin: auto; padding: 20px; }

table { width: 100%; border-collapse: collapse; margin-top: 20px; }
th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
tr:hover { background: #fff; }
th { background: #f5a623; color: white; }

h3 { text-align: center; color: #333; }

.edit-btn {
    background: #007bff;
    color: white;
    border: none;
    padding: 6px 12px;
    border-radius: 5px;
    cursor: pointer;
    font-size: 13px;
}
.edit-btn:hover { background: #0056b3; }
</style>
</head>
<body>
<header>
    <h2>Drafts</h2>
    <nav>
        <button onclick="location.href='InboxServlet'">Inbox</button>
        <button onclick="location.href='compose.jsp'">Compose</button>
        <button onclick="location.href='SentServlet'">Sent</button>
        <button onclick="location.href='DraftServlet'">Draft</button>
        <button onclick="location.href='TrashServlet'">Trash</button>
    </nav>
    <div>Welcome, <%= user.getUserName() %></div>
</header>

<div class="container">
    <h3>Your Drafts</h3>
    <table>
        <tr>
            <th>To</th>
            <th>Subject</th>
            <th>Message</th>
            <th>Action</th>
        </tr>
        <%
            if (drafts != null && !drafts.isEmpty()) {
                for (MailDTO mail : drafts) {
        %>
        <tr>
            <td><%= mail.getRecipientName() %></td>
            <td><%= mail.getSubject() %></td>
            <td><%= mail.getBody() %></td>
            <td>
                <form action="ComposeServlet1" method="get" style="margin:0;">
                    <input type="hidden" name="mailId" value="<%= mail.getMailId() %>">
                    <button type="submit" class="edit-btn">Edit</button>
                </form>
            </td>
        </tr>
        <%      }
            } else { %>
        <tr>
            <td colspan="4">No drafts available.</td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
