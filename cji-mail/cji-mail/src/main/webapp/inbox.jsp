<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.cji.dto.MailDTO"%>
<%@ page import="com.cji.dto.UserDTO"%>
<%
    UserDTO user = (UserDTO) request.getAttribute("user");
    List<MailDTO> mails = (List<MailDTO>) request.getAttribute("inboxMails");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Inbox</title>
<style>
body { font-family: Arial, sans-serif; margin: 0; padding: 0; background: #fdf6f0; }
header { background: #f0932b; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
header h2 { margin: 0; }
nav button { background: white; color: #f0932b; border: none; padding: 8px 15px; margin-right: 5px; border-radius: 5px; cursor: pointer; font-weight: bold; }
nav button:hover { background: #f5a623; color: white; }
.container { padding: 20px; max-width: 900px; margin: auto; }
table { width: 100%; border-collapse: collapse; margin-top: 20px; }
th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
tr:hover { background: #fff; }
th { background: #f5a623; color: white; }
h3 { color: #333; text-align: center; }
.logout-button { background-color: #007bff; color: white; border: none; padding: 8px 18px; border-radius: 20px; cursor: pointer; transition: 0.3s; }
.logout-button:hover { background-color: #0056b3; }
</style>
</head>
<body>
<header>
    <h2>Inbox</h2>
    <nav>
        <button onclick="location.href='InboxServlet'">Inbox</button>
        <button onclick="location.href='compose.jsp'">Compose</button>
        <button onclick="location.href='SentServlet'">Sent</button>
        <button onclick="location.href='draft.jsp'">Draft</button>
        <button onclick="location.href='TrashServlet'">Trash</button>
    </nav>
    <div style="display: flex; align-items: center; gap: 15px;">
        <div>Welcome, <%= user != null ? user.getUserName() : "Guest" %></div>
        <form action="LogoutServlet" method="get" style="margin: 0;">
            <button type="submit" class="logout-button">Logout</button>
        </form>
    </div>
</header>
<div class="container">
    <h3>Your Inbox</h3>
    <table>
        <tr>
            <th>From</th>
            <th>Subject</th>
            <th>Message</th>
            <th>Action</th>
        </tr>
        <%
            if (mails != null && !mails.isEmpty()) {
                for (MailDTO mail : mails) {
        %>
        <tr>
            <td><%= mail.getSenderName() %></td>
            <td><%= mail.getSubject() %></td>
            <td><%= mail.getBody() %></td>
            <td>
<form action="InboxServlet" method="post" style="margin:0;">
    <input type="hidden" name="mailId" value="<%= mail.getMailId() %>">
    <input type="hidden" name="role" value="recipient">
    <button type="submit" style="background:#f0932b; color:white; border:none; padding:6px 12px; border-radius:5px; cursor:pointer;">Delete</button>
</form>


            </td>
        </tr>
        <%      }
            } else { %>
        <tr>
            <td colspan="4">No mails in your inbox.</td>
        </tr>
        <% } %>
    </table>
</div>

</body>
</html>
