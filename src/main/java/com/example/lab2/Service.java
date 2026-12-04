package com.example.lab2;

import static java.lang.Math.*;

public class Service
{
  public double[] byPowerSeries(double x, int n, double e)
  {
    double res = 1;
    double eSum = e < 1 ? 1 : 0;
    int eCount = (int)eSum;
    double tempX = x;
    long fac = 2;
    if (n > 1)
    {
      tempX *= x;
      double tempRes = tempX / fac;
      if (abs(tempRes) > e)
      {
        eSum -= tempRes;
        eCount++;
      }
      res -= tempRes;
    }
    for (int i = 2; i < n; i++)
    {
      tempX *= x * x;
      fac *= (i * 2L - 1) * i * 2;
      double tempRes = tempX / fac * ((i % 2 == 1) ? -1 : 1);
      if (abs(tempRes) > e)
      {
        eSum += tempRes;
        eCount++;
      }
      res += tempRes;
    }
    return new double[] { res, eSum, eCount, cos(x) };
  }
  
  public double[] fillArrayX(double start, double finish, double step)
  {
    int n = (int)((finish - start) / step) + 1;
    double[] arrayX = new double[n];
    for (int i = 0; i < n; i++)
    {
      arrayX[i] = start + i * step;
    }
    return arrayX;
  }
  
  public double[] fillArrayY(double[] arrayX)
  {
    double[] arrayY = new double[arrayX.length];
    for (int i = 0; i < arrayX.length; i++)
    {
      double x = arrayX[i];
      arrayY[i] = (x + 1) / sqrt(x) - pow(abs(x - 2), 0.25);
    }
    return arrayY;
  }
}
