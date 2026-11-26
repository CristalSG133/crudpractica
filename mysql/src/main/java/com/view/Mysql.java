/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.view;

/**
 *
 * @author ecris
 * 
 */
import com.data.conexion;

public class Mysql {

    public static void main(String[] args) {
       
       conexion miConexion = new conexion();
        miConexion.conectar();
        
    }
}
