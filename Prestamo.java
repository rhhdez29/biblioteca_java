/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import javax.swing.JOptionPane;



/**
 *
 * @author Ale
 */
public class Prestamo {
    String nombreLibro, nombreUsuario, fechaEntrega;
    String concatenado;
    
    
     Prestamo(String a,String b,String c){
         nombreLibro=a;
         nombreUsuario=b;
         fechaEntrega=c;
         concatenado=a+"-"+b+"-"+c+"\n";
         PrestamoLibro();
     }
     
    public void PrestamoLibro(){
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;
        BufferedWriter bw = null;
        FileWriter fw = null;
try {
            String data =concatenado;
            
            File file = new File("Prestamos.txt");
            // Si el archivo no existe, se crea!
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
    
   

}
