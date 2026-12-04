package com.example.lab2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Locale;

@WebServlet(name = "tabulateServlet", value = "/tabulate-function")
public class TabulateServlet extends HttpServlet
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
      double a = Double.parseDouble(request.getParameter("a"));
      double b = Double.parseDouble(request.getParameter("b"));
      double h = Double.parseDouble(request.getParameter("h"));
      
      String error = "";
      if (a <= 0)
      {
        error += "a must be greater then 0\n";
      }
      if (b <= 0)
      {
        error += "b must be greater then 0\n";
      }
      if (b < a)
      {
        error += "b must be greater then a\n";
      }
      if (!error.isEmpty())
      {
        request.setAttribute("errorMessage", error);
        request.getRequestDispatcher("index.jsp").forward(request, response);
        return;
      }
      
      double[] arrayX = service.fillArrayX(a, b, h);
      double[] arrayY = service.fillArrayY(arrayX);
      
      StringBuilder jsonX = new StringBuilder("[");
      StringBuilder jsonY = new StringBuilder("[");
      
      for (int i = 0; i < arrayX.length; i++)
      {
        jsonX.append(String.format(Locale.US, "%.4f", arrayX[i]));
        jsonY.append(String.format(Locale.US, "%.4f", arrayY[i]));
        if (i < arrayX.length - 1)
        {
          jsonX.append(", ");
          jsonY.append(", ");
        }
      }
      jsonX.append("]");
      jsonY.append("]");
      
      request.setAttribute("a", a);
      request.setAttribute("b", b);
      request.setAttribute("h", h);
      request.setAttribute("arrayX", arrayX);
      request.setAttribute("arrayY", arrayY);
      request.setAttribute("jsonX", jsonX.toString());
      request.setAttribute("jsonY", jsonY.toString());
      request.getRequestDispatcher("tabulate-function.jsp").forward(request, response);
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
