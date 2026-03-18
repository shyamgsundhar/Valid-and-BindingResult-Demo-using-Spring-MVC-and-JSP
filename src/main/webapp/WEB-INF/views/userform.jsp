<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <style>
        .error {
            color: red;
            font-size: 12px;
        }
    </style>
</head>
<body>

<h2>User Registration</h2>

<form:form action="submitform" method="post" modelAttribute="user">

    <div>
        ID:
        <form:input path="id"/>
        <form:errors path="id" cssClass="error"/>
    </div>
    <br/>

    <div>
        Name:
        <form:input path="name"/>
        <form:errors path="name" cssClass="error"/>
    </div>
    <br/>

    <div>
        Email:
        <form:input path="email"/>
        <form:errors path="email" cssClass="error"/>
    </div>
    <br/>

    <input type="submit" value="Submit"/>

</form:form>

</body>
</html>