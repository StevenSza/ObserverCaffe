/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subject;

import Observer.Barista;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Estudiantes
 */
public class Productor implements Cooperativa {
    
  public List<Barista> baristas = new ArrayList<Barista>();
  public String s;
  private String varietal;
  private String notas;
  private String origen;
  private double altura;
  private String name;
  private double cantidad;
    
  public Productor(){
      this.baristas = new ArrayList<>();
  }
    

    
    
    @Override
    public void subscribe(Barista barista) {
        baristas.add(barista);
    }

    @Override
    public void unSubscribe(Barista barista) {
        baristas.remove(barista);
    }

    @Override
    public void notify(String varietal, String notas, String origen, double altura, String name, double cantidad) {
    for (Barista barista : baristas){
        barista.upDate(varietal, notas, origen, altura, name, cantidad);
    }
    }

    public void setProduction(String varietal, String notas, String origen, double altura, String name, double cantidad) {
        this.varietal = varietal;
        this.notas = notas;
        this.origen = origen;
        this.altura = altura;
        this.name = name;
        this.cantidad = cantidad;
        notify(varietal, notas, origen, altura, name, cantidad);
    }
    
    
    
    
}
