/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tarea.hashmap;

import java.util.HashMap;

/**
 *
 * @author LEYDI
 */
public class TareaHashmap {
    public static void main(String[] args) {
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Kevin Albuja");
        informacionPersonal.put("edad", 30);
        informacionPersonal.put("ciudad", "Babahoyo");

        informacionPersonal.put("ciudad", "Manta"); 
        informacionPersonal.put("profesion", "Arquitecto"); 
        String ciudadActual = (String) informacionPersonal.get("ciudad");
        System.out.println("Ciudad Actual: " + ciudadActual);
       
        informacionPersonal.putIfAbsent("telefono", "0997729995");

        informacionPersonal.remove("edad");

        System.out.println(informacionPersonal);   
    }
}
