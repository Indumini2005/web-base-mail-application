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
    List<MailDTO> sentMails = (List<MailDTO>) request.getAttribute("sentMails");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sent Mails</title>
<style>
body { font-family: Arial, sans-serif; margin: 0; padding: 0; background: #fdf6f0; }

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
nav button:hover {
    background: #f5a623;
    color: white;
}

.container { padding: 20px; max-width: 900px; margin: auto; }

table { width: 100%; border-collapse: collapse; margin-top: 20px; }
th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
tr:hover { background: #fff; } /* white hover */
th { background: #f5a623; color: white; }

h3 { color: #333; text-align: center; }
</style>
</head>
<body>
<header>
    <h2>Sent Mails</h2>
    <nav>
        <button onclick="location.href='InboxServlet'">Inbox</button>
        <button onclick="location.href='compose.jsp'">Compose</button>
        <button onclick="location.href='SentServlet'">Sent</button>
        <button onclick="location.href='DraftServlet'">Draft</button>
        <button onclick="location.href='TrashServlet'">Trash</button>
    </nav>
    <div style="display: flex; align-items: center; gap: 15px;">
        <form action="LogoutServlet" method="get" style="margin: 0;">
            <button type="submit" 
                    style="background-color: white; color: #f0932b; font-size: 14px; 
                           border: 2px solid #f0932b; padding: 6px 14px; border-radius: 5px; 
                           cursor: pointer; font-weight: bold; transition: 0.3s;">
                Logout
            </button>
        </form>
    </div>
    <div>Welcome, <%= user.getUserName() %></div>
</header>

<div class="container">
    <h3>Your Sent Mails</h3>
    <table>
        <tr>
            <th>To</th>
            <th>Subject</th>
            <th>Message</th>
            <th>Action</th>
        </tr>
        <%
            if (sentMails != null && !sentMails.isEmpty()) {
                for (MailDTO mail : sentMails) {
        %>
        <tr>
            <td><%= mail.getRecipientName() %></td>
            <td><%= mail.getSubject() %></td>
            <td><%= mail.getBody() %></td>
         <td>
        <form action="SentServlet" method="post" style="margin:0;">
    <input type="hidden" name="mailId" value="<%= mail.getMailId() %>">
    <input type="hidden" name="role" value="recipient">
    <button type="submit" style="background:#f0932b; color:white; border:none; padding:6px 12px; border-radius:5px; cursor:pointer;">Delete</button>
</form>
</td>
</tr>
        <%      }
            } else { %>
        <tr>
            <td colspan="3">No sent mails.</td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>
