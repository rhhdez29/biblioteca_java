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
public class GuardadorLibro {
    GuardadorLibro(String id,String titulo,String autor,String isbn,String edicion,String editorial,String añoImpresion,String numCopias){
        String concatenador = id + "/" + titulo + "/" + autor + "/" + isbn + "/" + edicion + "/" + editorial 
                + "/" + añoImpresion + "/" + numCopias + "\n"; 
               
        abrirFichero(concatenador);
                
    }
    
    public void abrirFichero(String a){
        
      try {
            String data = a;
            File file = new File("libros.txt");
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
    
    String id,libro,titulo,autor,isbn,edicion,editorial,añoImpresion,numCopias;
    BufferedWriter bw = null;
    FileWriter fw = null;
}
