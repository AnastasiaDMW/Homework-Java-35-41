<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Accounts</title>
</head>
<body>
    <table>
        <tr>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email</th>
        </tr>
        <#list accounts as account>
            <tr>
                <td>${account.firstName}</td>
                <td>${account.lastName}</td>
                <td>${account.email}</td>
            </tr>
        </#list>
    </table>
    <form action="/accounts/new" method="post">
        <input name="firstName" type="text" placeholder="Enter firstName"/>
        <input name="lastName" type="text" placeholder="Enter lastName"/>
        <input name="email" type="email" placeholder="Enter email"/>
        <input name="password" type="password" placeholder="Enter password"/>
        <input type="submit" value="Add account"/>
    </form>
</body>
</html>