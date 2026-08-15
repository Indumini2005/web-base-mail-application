<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Sign Up</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #ffecd2, #fcb69f);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .register-container {
            background: #fff;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            width: 400px;
        }

        .register-container h1 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
        }

        .form-group {
            margin-bottom: 18px;
        }

        label {
            font-size: 15px;
            color: #555;
            display: block;
            margin-bottom: 6px;
        }

        input[type="text"], input[type="password"] {
            width: 100%;
            padding: 12px;
            border: 2px solid #ccc;
            border-radius: 8px;
            font-size: 14px;
            outline: none;
            transition: 0.3s;
        }

        input[type="text"]:focus, input[type="password"]:focus {
            border-color: #f0932b;
        }

        .btn-container {
            display: flex;
            justify-content: space-between;
            margin-top: 20px;
        }

        input[type="submit"], input[type="reset"] {
            background: #f0932b;
            border: none;
            padding: 12px 20px;
            font-size: 15px;
            color: white;
            border-radius: 8px;
            cursor: pointer;
            transition: 0.3s;
        }

        input[type="reset"] {
            background: #d63031;
        }

        input[type="submit"]:hover {
            background: #e17055;
        }

        input[type="reset"]:hover {
            background: #c0392b;
        }
    </style>
</head>
<body>
    <div class="register-container">
        <h1>Sign Up</h1>
        <form action="register" method="post">
            <div class="form-group">
                <label for="username">User Name</label>
                <input type="text" name="username" id="username" required />
            </div>
            <div class="form-group">
                <label for="email">Email</label>
                <input type="text" name="email" id="email" required />
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" name="password" id="password" required />
            </div>
            <div class="btn-container">
                <input type="reset" value="Reset">
                <input type="submit" value="Sign Up">
            </div>
        </form>
    </div>
</body>
</html>

