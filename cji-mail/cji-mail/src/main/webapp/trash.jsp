<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.cji.dto.MailDTO" %>
<%@ page import="com.cji.dto.UserDTO" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Trash</title>
<style>
body { font-family: Arial,sans-serif; background: #f4f6f8; margin:0; padding:0; }
header { background: #f0932b; color:white; padding:15px 20px; display:flex; justify-content:space-between; align-items:center; }
header h2 { margin:0; }
nav button { background:white; color:#f0932b; border:none; padding:8px 15px; margin-right:5px; border-radius:5px; cursor:pointer; font-weight:bold; }
nav button:hover { background:#f5a623; color:white; }
.container { padding:20px; }
table { width:100%; border-collapse:collapse; background:white; box-shadow:0 2px 8px rgba(0,0,0,0.1); }
th, td { padding:12px; border-bottom:1px solid #ddd; text-align:left; }
th { background:#f0932b; color:white; }
tr:hover { background:#f9f9f9; }
</style>
</head>
<body>
<header>
    <h2>Trash</h2>
    <nav>
        <button onclick="location.href='InboxServlet'">Inbox</button>
        <button onclick="location.href='compose.jsp'">Compose</button>
        <button onclick="location.href='SentServlet'">Sent</button>
        <button onclick="location.href='DraftServlet'">Draft</button>
        <button onclick="location.href='TrashServlet'">Trash</button>
    </nav>
</header>

<div class="container">
    <h3>Deleted Mails</h3>
    <%
    List<MailDTO> trashMails = (List<MailDTO>) request.getAttribute("trashMails");
    %>
    <table>
    <tr><th>From</th><th>To</th><th>Subject</th><th>Body</th><th>Action</th></tr>
    <%
    if (trashMails != null && !trashMails.isEmpty()) {
        for (MailDTO mail : trashMails) {
    %>
    <tr>
        <td><%= mail.getSenderName() %></td>
        <td><%= mail.getRecipientName() %></td>
        <td><%= mail.getSubject() %></td>
        <td><%= mail.getBody() %></td>
        <td>
            <form action="DeleteServlet" method="post" style="display:inline;">
                <input type="hidden" name="mailId" value="<%= mail.getMailId() %>">
                <input type="hidden" name="action" value="delete">
                <button type="submit" style="background:#d63031; color:white; border:none; padding:5px 10px; border-radius:4px; cursor:pointer;">Delete</button>
            </form>
        </td>
    </tr>
    <% } } else { %>
    <tr><td colspan="5">No mails in trash.</td></tr>
    <% } %>
    </table>
</div>
</body>
</html>
