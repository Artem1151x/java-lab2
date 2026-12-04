package com.example.lab2;

import java.io.*;
import java.util.Locale;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "calculateServlet", value = "/calculate-series")
public class CalculateServlet extends HttpServlet
{
  public Service service;
  
  public void init()
  {
    service = new Service();
  }
  
  public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException
  {
    try
    {
      double x = Double.parseDouble(request.getParameter("x"));
      int n = Integer.parseInt(request.getParameter("n"));
      double e = Double.parseDouble(request.getParameter("e"));
      
      String error = "";
      if (n <= 0 || n > 11)
      {
        error += "n must be within range [1; 11]\n";
      }
      if (!error.isEmpty())
      {
        request.setAttribute("errorMessage", error);
        request.getRequestDispatcher("index.jsp").forward(request, response);
        return;
      }
      
      double[] res = service.byPowerSeries(x, n, e);
      double result = res[0];
      double eSum = res[1];
      int eCount = (int)res[2];
      double precise = res[3];
      request.setAttribute("x", x);
      request.setAttribute("n", n);
      request.setAttribute("e", e);
      request.setAttribute("result", String.format(Locale.US, "%.4f", result));
      request.setAttribute("eSum", String.format(Locale.US, "%.4f", eSum));
      request.setAttribute("eCount", eCount);
      request.setAttribute("precise", String.format(Locale.US, "%.4f", precise));
      request.getRequestDispatcher("calculate-series.jsp").forward(request, response);
    }
    catch (NumberFormatException e)
    {
      response.sendRedirect("index.jsp");
    }
    catch (ServletException e)
    {
      throw new RuntimeException(e);
    }
  }
}
