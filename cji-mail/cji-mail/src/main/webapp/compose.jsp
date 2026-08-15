<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Compose Mail</title>
<style>
/* Same styling as before */
body { font-family: Arial, sans-serif; background: #f4f6f8; margin: 0; padding: 0; }
header { background: #f0932b; color: white; padding: 15px 20px; display: flex; justify-content: space-between; align-items: center; }
header h2 { margin: 0; }
nav button { background: white; color: #f0932b; border: none; padding: 8px 15px; margin-right: 5px; border-radius: 5px; cursor: pointer; font-weight: bold; }
nav button:hover { background: #f5a623; color: white; }
.container { padding: 20px; max-width: 700px; margin: auto; background: white; border-radius: 10px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
.container h3 { text-align: center; margin-bottom: 20px; color: #333; }
.form-group { margin-bottom: 15px; }
label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
input[type="text"], textarea { width: 100%; padding: 10px; font-size: 14px; border: 2px solid #ccc; border-radius: 6px; outline: none; transition: 0.3s; }
input[type="text"]:focus, textarea:focus { border-color: #f0932b; }
textarea { height: 150px; resize: vertical; }
.btn-container { text-align: right; }
button { background: #f0932b; border: none; padding: 10px 18px; font-size: 14px; color: white; border-radius: 6px; cursor: pointer; margin-left: 5px; transition: 0.3s; }
button:hover { background: #e17055; }
button.draft { background: #6c5ce7; }
button.draft:hover { background: #341f97; }
</style>
</head>
<body>

<header>
    <h2>Compose</h2>
    <nav>
        <button onclick="location.href='inbox.jsp'">Inbox</button>
        <button onclick="location.href='compose.jsp'">Compose</button>
        <button onclick="location.href='sent.jsp'">Sent</button>
        <button onclick="location.href='draft.jsp'">Draft</button>
        <button onclick="location.href='trash.jsp'">Trash</button>
    </nav>
</header>

<div class="container">
    <h3>Compose New Mail</h3>
    <form action="ComposeServlet1" method="post">
        <div class="form-group">
            <label for="to">To (recipient email):</label>
            <input type="text" name="to" id="to" placeholder="Recipient email" required>
        </div>

        <div class="form-group">
            <label for="subject">Subject:</label>
            <input type="text" name="subject" id="subject" placeholder="Subject of the email" required>
        </div>

        <div class="form-group">
            <label for="body">Message:</label>
            <textarea name="body" id="body" placeholder="Type your message here..." required></textarea>
        </div>

        <div class="btn-container">
            <button type="submit" name="action" value="Send">Send</button>
            <button type="submit" name="action" value="Draft" class="draft">Save as Draft</button>
        </div>
    </form>
</div>

</body>
</html>

