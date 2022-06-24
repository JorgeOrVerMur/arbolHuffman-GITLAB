/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ufps.util.colecciones_seed;

/**
 *
 * @author madarme
 */
public class ArbolHuffMan {
    
    private NodoHuffman raiz;
    private String cadena;
    
    public ArbolHuffMan() {
    }

    public ArbolHuffMan(String cadena) {
        this.cadena = cadena;
    }
    
    
    
    /**
     * Dada una cadena que se paso como atributo de la clase, 
     * se crea el árbol y retorna la secuencia de pasos.
     * Ejemplo:
     * cadena= SISTEMAS
     * Retornaría:
     * Paso Frecuencia:  (S,3)->(I,1)->(T,1)->(E,1)->(M,1)->(A,1)->null
        Ordenar Frecuencia:  (I,1)->(T,1)->(E,1)->(M,1)->(A,1)->(S,3)->null
        Paso 1:  (E,1)->(M,1)->(A,1)->((null,2),((I,1)->(T,1)))->(S,3)->null
        Paso 2:  (A,1)->(( null,2)->((I,1)->(T,1))->((2, null), (E,1)->(M,1))->(S,3)-> null
        Paso 3:  ((null, 2), (E,1)->(M,1))->(S,3)->((null,3),(A,1)->(( null,2)->((I,1)->(T,1))-> null
        Paso 4:  ((null,3),(A,1)->(( null,2)->((I,1)->(T,1))-> ((null,5),((null, 2), ((E,1)->(M,1))->(S,3))-->null
        Paso 5:  (null, 8),((null,3),(A,1)->(( null,2)->((I,1)->(T,1))-> ((null,5),((null, 2), ((E,1)->(M,1))->(S,3))-->null
     * 
     * @return un String con la secuencia de pasos.
     */
    public String crear(){
        
        ListaS<NodoHuffman> lista = contarCaracteres();
        ListaC listaa = ordenarR(lista);
        ListaC listA = listaa;
        ColaP orden = ordenar(lista);
        ColaP clon= orden.clonar();
        //ListaS<NodoHuffman> la = insercion(orden);
        ListaC<NodoHuffman> la = insercionN(listA);
 
        return "cadena= "+cadena +"\n"
                + "Paso Frecuencia: "+lista.toString()+"\n"
                + "Ordenar Frecuencia: "+ listaa.toString() +"\n"
                + "Paso "+"UNCONT"+": "+ la.toString() +"\n"
                + "Paso "+"UNCONT"+": "+ "METODO" +"\n";      
    }
    
    private ListaS<NodoHuffman> contarCaracteres() {
        ListaS<NodoHuffman> lista = new ListaS();
        ListaS l = new ListaS();
        for (int i = 0; i < cadena.length(); i++) {
            l.insertarAlFinal((cadena.charAt(i)));
        }
        ListaS letra = new ListaS();

        for(int y = 0; y < l.getTamanio(); y++){
            int cont = 0;
            if(letra.esta(l.get(y)) == false){
                for(int x = 0; x < l.getTamanio(); x++){                    
                    if(l.get(y) == l.get(x)){
                        if(letra.esta(l.get(x)) == false){
                            letra.insertarAlFinal(l.get(x));
                            cont++;
                        }else if(letra.esta(l.get(x)) == true){
                            cont++;
                        }                        
                    }
                }
                //ya debe tener las repeticiones de la posicion Y
                NodoHuffman nodo = new NodoHuffman((char) l.get(y), cont);
                lista.insertarAlFinal(nodo);               
            }
        }
        
        return lista;
    }
    
    
    private ColaP<NodoHuffman> ordenar(ListaS<NodoHuffman> lista){
        ColaP<NodoHuffman> lis = new ColaP();
        
        for (int i = 0; i < lista.getTamanio(); i++) {
            lis.enColar(lista.get(i), (lista.get(i).getRepeticion()*-1));
        }
        return lis;
    }
    

    private ListaC<NodoHuffman> ordenarR(ListaS<NodoHuffman> lista){
        ListaC<NodoHuffman> lis = new ListaC();        
        for (int i = 0; i < lista.getTamanio(); i++) {
            //lis.enColar(lista.get(i), (lista.get(i).getRepeticion()*-1));
            lis.insertarAlFinal(lista.get(i));
        }
        for (int i = 0; i < lis.getTamanio(); i++) {
            int actual = 0;
            int compa = 0;
            //(s,3)->(i,1)->(t,1)->(e,1)->(m,1)->(a,1)->
            for (int y = 0 ; y < lis.getTamanio() ; y++) {
                actual =lis.get(i).getRepeticion();
                compa = lis.get(y).getRepeticion();
                if(actual > compa){
                    lis.insertarAlFinal(lis.get(i));
                    lis.eliminar(i);
                }else{       
                }
            }
        }        
        return lis;
    }    

    
    private ListaC<NodoHuffman> insercionN(ListaC ordenado){
        ListaC<NodoHuffman> arbol = new ListaC();
        arbol = ordenado;
//        for (int i = 0; i < ordenado.getTamanio(); i++) {
//            arbol.insertarAlFinal(ordenado.get(i));
//        }
        System.out.println("EL ARBOL LLEGA ASI"+ arbol.toString());
        int ciclo = 0;
        while(arbol.getTamanio() != 1){
            
            ciclo++;
            if(arbol.getTamanio() >0){
                //int numero = 0;
                //int uno = 0;
                //int dos = 1;
                //numero = arbol.get(0).getRepeticion() + arbol.get(1).getRepeticion();
                NodoHuffman izq = (NodoHuffman)arbol.get(0);
                System.out.println("NODO IZQUIERDO "+izq);
                
                NodoHuffman der = (NodoHuffman)arbol.get(1);    
                System.out.println("NODO DERECHO "+der);
                
//                NodoHuffman cabeza = (NodoHuffman)arbol.get(2);    
//                System.out.println("NODO CABEZA "+cabeza);
                
                //NodoHuffman nuevo = new NodoHuffman('\u0000', (izq.getRepeticion()+der.getRepeticion())); //'\u0000' → null           
                NodoHuffman nodo = new NodoHuffman('\u0000', (izq.getRepeticion()+der.getRepeticion()), izq, der); //'\u0000' → null
                
                //System.out.println("Nodo 0 "+arbol.get(0));
                arbol.eliminar(0);
                //System.out.println("Nodo 1 "+arbol.get(1));
                arbol.eliminar(0);
                arbol.insertarAlInicio(nodo);
                //System.out.println("NODO NUEVO "+nodo.toString());
                
                
                System.out.println("EN EL WHILE "+arbol.toString());
            }


            for (int i = 0; i < arbol.getTamanio(); i++) {
                int actual = 0;
                int compa = 0;
                //(s,3)->(i,1)->(t,1)->(e,1)->(m,1)->(a,1)->
                for (int y = 0 ; y < arbol.getTamanio() ; y++) {
                    actual =arbol.get(i).getRepeticion();
                    compa = arbol.get(y).getRepeticion();
                    if(actual > compa){
                        arbol.insertarAlFinal(arbol.get(i));
                        arbol.eliminar(i);
                    }else{       
                    }
                }
            }    
            System.out.println("PASO "+ciclo+" "+ arbol.toString());
        }
        
//        NodoHuffman izq = (NodoHuffman)arbol.get(0);
//        NodoHuffman der = (NodoHuffman)arbol.get(1);
        
        
        //unen los nodos
        //NodoHuffman nodo = new NodoHuffman('\u0000', (izq.getRepeticion()+der.getRepeticion()), izq, der); //'\u0000' → null
        
        //arbol.insertarAlFinal(nodo);
        
        
        return arbol;
    }      
    
    
    private ListaS<NodoHuffman> insercion(ColaP ordenado){
        ListaS<NodoHuffman> arbol = new ListaS();
        for (int i = 0; i < ordenado.getTamanio(); i++) {
            arbol.insertarAlFinal((NodoHuffman)ordenado.deColar());
        }
        //System.out.println("EL ARBOL"+ arbol.toString());
        
        
        NodoHuffman izq = (NodoHuffman)arbol.get(0);
        NodoHuffman der = (NodoHuffman)arbol.get(1);
        
        
        //unen los nodos
        NodoHuffman nodo = new NodoHuffman('\u0000', (izq.getRepeticion()+der.getRepeticion()), izq, der); //'\u0000' → null
        
        arbol.insertarAlFinal(nodo);
        
        
        return arbol;
    }   
    
    /**
     * Obtiene en una cadena todas las ramas del árbol.
     * Ejemplo: 
     * Si cadena= "SISTEMAS".
     * El String generado sería:
     *  Rama 1: (null, 8)- (null,3) -(A,1)
        Rama 2: (null, 8)-(null,3)-(null,2)-(I,1)
        Rama 3: (null, 8)-(null,3)-(null,2)-(T,1)
        Rama 4: (null, 8)-(null,5)-(null,2)-(E,1)
        Rama 5: (null, 8)-(null,5)-(null,2)-(M,1)
        Rama 6: (null, 8)-(null,5)-(S,3)

     * @return un String con las ramas del árbol generado
     */
    public String getRamas()
    {
        return ":)";
    }
    
    /**
     * Obtiene la codificaciòn representada en el árbol con la cadena que se pasa como argumento
     * Ejemplo: Si cadena="SISTEMAS"
     * El String generado sería:
     * S :  11
       I :  010
       T :  011
       E :  100
       M :  101
       A :  00
       SISTEMAS: 11010110111010011
     * @return un String con la codificación de la palabra
     */
    public String getCodificación()
    {
        return ":))";
    }
    
    
}
