/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class AjusteNinguno extends Ajuste {
    @Override
    public String nombre() { return "Sin ajuste"; }

    @Override
    public double aplicar(double monto) { return monto; }
}