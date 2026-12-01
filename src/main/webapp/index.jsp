<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!Doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="styles/main.css">
</head>
<body>
<h1>
    CD list
</h1>
<table border="1">
    <thead>
    <tr>
        <th>Description</th>
        <th class = "right">Price</th>
        <th></th>
    </tr>
    </thead>
    <tbody>
        <tr>
            <td>86 (the band) - True Life Songs and Pictures</td>
            <td class = "right">$14.95</td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="8601">
                    <input type="submit" value="Add to cart">

                </form>
            </td>
        </tr>
        <tr>
            <td>Paddlefoot - The first CD</td>
            <td class = "right">$12.95</td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="pf01">
                    <input type="submit" value="Add to cart">

                </form>
            </td>
        </tr>
        <tr>
            <td>Paddlefoot - The second CD</td>
            <td class = "right">$14.95</td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="pf02">
                    <input type="submit" value="Add to cart">

                </form>
            </td>
        </tr>
        <tr>
            <td>Joe Rut - Genuine Wood Grained Finish</td>
            <td class = "right">$14.95</td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="productCode" value="jr01">
                    <input type="submit" value="Add to cart">
                </form>
            </td>
        </tr>
    </tbody>
</table>
<p>User Email: ${cookie.userEmail.value}</p>

    <h1>List of albums</h1>

    <p>
        <a href="download?action=checkUser&amp;productCode=8601">
            86 (the band) - True Life Songs and Pictures
        </a><br>

        <a href="download?action=checkUser&amp;productCode=pf01">
            Paddlefoot - The First CD
        </a>
    </p>
</body>
</html>