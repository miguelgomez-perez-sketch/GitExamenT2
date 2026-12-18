/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gitexament2;

/**
 *
 * @author Migue
 */
public class Calculadora {
    private double num1;
    private double num2;

    public Calculadora() { }

    public Calculadora(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double getNum1() {
        return num1;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public double getNum2() {
        return num2;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }
        public double multiplica() {
        return num1 * num2;
    }

    public double divide() {
        return num1 / num2;
    }
    public double suma() {
    return num1 + num2;
}

public double resta() {
    return num1 - num2;
}
}
