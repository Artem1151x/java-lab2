<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
  <head>
    <title>lab2 - Tabulate Function</title>
  </head>
  <body>
    <h1>lab2</h1>
    <p>a: ${a}</p>
    <p>b: ${b}</p>
    <p>h: ${h}</p>
    <div style='width: 600px;'>
      <canvas id='tabulationChart'></canvas>
    </div>
    <script src='https://cdn.jsdelivr.net/npm/chart.js'></script>
    <script>
      const ctx = document.getElementById('tabulationChart').getContext('2d');
      new Chart(ctx,
      {
        type: 'line',
        data:
        {
          labels: ${jsonX},
          datasets:
          [{
            label: 'f(x)',
            data: ${jsonY}
          }]
        },
        options:
        {
          responsive: true,
          scales:
          {
            x: { title: { text: 'X', display: true } },
            y: { title: { text: 'Y', display: true } }
          }
        }
    });
    </script>
    <table>
      <tr>
        <th>x</th>
        <th>y</th>
      </tr>
      <c:forEach var="i" begin="0" end="${arrayX.length - 1}">
        <tr>
          <td><fmt:formatNumber value="${arrayX[i]}" pattern="0.0000" /></td>
          <td><fmt:formatNumber value="${arrayY[i]}" pattern="0.0000" /></td>
        </tr>
      </c:forEach>
    </table>
    <a href="index.jsp">Back</a>
  </body>
</html>
