<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
  <head>
    <title>lab2 - Main Page</title>
  </head>
  <body>
    <h1>lab2</h1>
    <c:if test="${not empty errorMessage}">
      ${errorMessage}
    </c:if>
    <h3>Calculate series:</h3>
    <form action="calculate-series" method="get">
      <label>
        x:
        <input type="number" name="x" step="any" required>
        <br>
      </label>
      <label>
        n:
        <input type="number" name="n" required>
        <br>
      </label>
      <label>
        e:
        <input type="number" name="e" step="any" required>
        <br>
      </label>
      <button type="submit">Calculate</button>
    </form>
    <h3>Tabulate function:</h3>
    <form action="tabulate-function" method="get">
      <label>
        a:
        <input type="number" name="a" step="any" required>
        <br>
      </label>
      <label>
        b:
        <input type="number" name="b" step="any" required>
        <br>
      </label>
      <label>
        h:
        <input type="number" name="h" step="any" required>
        <br>
      </label>
      <button type="submit">Tabulate</button>
    </form>
  </body>
</html>
