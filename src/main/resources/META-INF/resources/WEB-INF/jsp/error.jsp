<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<head>
    <title>Error Page</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f9f2f2;
            color: #b30000;
            text-align: center;
            margin-top: 100px;
        }
        .error-box {
            background-color: #ffe6e6;
            border: 2px solid #b30000;
            display: inline-block;
            padding: 20px 40px;
            border-radius: 10px;
        }
        h1 {
            color: #b30000;
        }
        a {
            color: #0066cc;
            text-decoration: none;
        }
        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <div class="error-box">
        <h1>🚫 Oops! Something went wrong.</h1>
        <p><b>Error:</b> Description must be at least 3 characters long.</p>
        <p><a href="/addtodo">Go back to Add Todo</a></p>
    </div>

</body>
</html>
