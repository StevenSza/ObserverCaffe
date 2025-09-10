/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Observer.BaristaConcreto;
import Subject.Productor;

/**
 *
 * @author Estudiantes
 */
public class Main {
    
    public static void main(String[] args) {
        BaristaConcreto barista = new BaristaConcreto();
        Productor productor = new Productor();
        BaristaConcreto barista1 = new BaristaConcreto("Jose Gonzales");
        BaristaConcreto barista2 = new BaristaConcreto("Juana Arco");
        BaristaConcreto barista3 = new BaristaConcreto("Jacinto Rojas");
        
        productor.subscribe(barista1);
        productor.subscribe(barista2);
        
        productor.setProduction("Geisha", "Frutos Rojos", "Colombia-Huila", 150, "HuilaCoffe", 500);
        productor.unSubscribe(barista2);
        productor.setProduction("Tabi", "Chocolate", "Colombia-Huila", 180, "HuilaCoffe", 1000);
    }
}
