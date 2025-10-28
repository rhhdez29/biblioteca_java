/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Ale
 */
public class GuardadorCliente {
     GuardadorCliente(String nombre,String direccion,String telefono,String fechaNacimiento,String fechaInscripcion){
        String concatenador = nombre + "/" + direccion + "/" + telefono + "/" + fechaNacimiento + "/" + fechaInscripcion + "\n"; 
               
        abrirFichero(concatenador);           
    }
     
         public void abrirFichero(String a){
        
      try {
            String data = a;
            File file = new File("usuarios.txt");
            if (!file.exists()) {
                file.createNewFile();
            }
            // flag true, indica adjuntar información al archivo.
            fw = new FileWriter(file.getAbsoluteFile(), true);
            bw = new BufferedWriter(fw);
            bw.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (bw != null)
                    bw.close();
                if (fw != null)
                    fw.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }       
    }
         
    String nombre,direccion,telefono,fechaNacimiento,fechaInscripcion;
    BufferedWriter bw = null;
    FileWriter fw = null;
}
