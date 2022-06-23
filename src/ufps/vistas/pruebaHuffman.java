/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ufps.vistas;

import ufps.util.colecciones_seed.ArbolHuffMan;

/**
 *
 * @author Jorge Orlando Vera
 */
public class pruebaHuffman {
    
//    public static void main(String[] args) {
//        Gui_Huffman vista = new Gui_Huffman();
//        vista.setVisible(true);
//        vista.setTitle("GUI-HUFFMAN");
//        
//    }
    
    public static void main(String args[]) {
        ArbolHuffMan h = new ArbolHuffMan("sistemas");
        
        System.out.println(""+h.crear());
        

    }
   
}
