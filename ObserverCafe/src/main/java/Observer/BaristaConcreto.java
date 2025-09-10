/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author Estudiantes
 */
public class BaristaConcreto implements Barista{
  public String nombreBarista;

    public BaristaConcreto(String s) {
        this.nombreBarista = s;
    }
    
    public BaristaConcreto() {
    }
    

    

    @Override
    public void upDate(String varietal, String notas, String origen, double altura, String name, double cantidad) {
         System.out.println("Desde "+name+" se le informa a "+ nombreBarista +" que se anadio un nuevo lote con las siguientes caracterizticas:\n"
                + "Varietal: "+ varietal+"\n"
                + "Notas: "+notas +"\n"
                + "Origen: "+origen +"\n"
                + "Altura: "+altura +"\n"
                + "Cantidad Disponible: "+cantidad+"Kg\n");
         }
    
    
    
    
   
}
