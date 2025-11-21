<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Your Profile</title>
</head>
<body>
    <h1>Your Personal Profile</h1>

    <div style="border:1px solid #000; padding:15px; width:400px;">
        <h2>Profile Summary</h2>
        <p><strong>Name:</strong> <%= request.getAttribute("name") %></p>
        <p><strong>Student ID:</strong> <%= request.getAttribute("studentId") %></p>
        <p><strong>Program:</strong> <%= request.getAttribute("program") %></p>
        <p><strong>Email:</strong> <%= request.getAttribute("email") %></p>
        <p><strong>Hobbies:</strong> <%= request.getAttribute("hobbies") %></p>
        <p><strong>Self Introduction:</strong> <%= request.getAttribute("intro") %></p>

    </div>
</body>
</html>
