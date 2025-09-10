/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Subject;

import Observer.Barista;

/**
 *
 * @author Estudiantes
 */
public interface Cooperativa {
    
    public void subscribe(Barista barista);
        
    public void unSubscribe(Barista barista);
        
    public void notify(String varietal, String notas, String origen, double altura, String name, double cantidad);
}
