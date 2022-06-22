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
    public String crear()
    {
        
        /**
        ListaS<NodoHuffman> lista = new ListaS();
        
        char [] abecedario = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
        for(int x=0;x<abecedario.length;x++) {
            int contador = 0;
            for(int y = 0;y<cadena.length();y++) {
                if ((cadena.charAt(y)==abecedario[x])){
                        contador++;
                }
                else if((cadena.charAt(y)==abecedario[x] && y !=(abecedario[x]))) {
                    System.out.println("");
                }
            }
            if (contador > 0) {
                NodoHuffman nodo = new NodoHuffman(abecedario[x], contador);
                lista.insertarAlFinal(nodo);
            }
                        
        }
    
        return "cadena= "+cadena +"\n"
                + "Paso Frecuencia: "+lista.toString();
        */
        
        
        ListaS<NodoHuffman> lista = new ListaS();
        ListaS l = new ListaS();
        for (int i = 0; i < cadena.length(); i++) {
            l.insertarAlFinal((cadena.charAt(i)));
        }
        
        ListaS letra = new ListaS();
        //ListaS rep = new ListaS();

        for(int y = 0; y < l.getTamanio(); y++){
            int cont = 0;
            if(letra.esta(l.get(y)) == false){
                for(int x = 0; x < l.getTamanio(); x++){                    
                    if(l.get(y) == l.get(x)){
                        if(letra.esta(l.get(x)) == false){
                            letra.insertarAlInicio(l.get(x));
                            cont = cont +1;
                        }else if(letra.esta(l.get(x)) == true){
                            cont = cont +1;
                        }                        
                    }
                }
                //ya debe tener las repeticiones de la posicion Y
                NodoHuffman nodo = new NodoHuffman((char) l.get(y), cont);
                lista.insertarAlFinal(nodo);               
            }else{
                
            }

            //li.insertarAlInicio(l.get(y));
        }
 
        return "cadena= "+cadena +"\n"
                + "Paso Frecuencia: "+lista.toString();        
    }
    
    public int contarCaracteres(String cadena, char caracter) {
        int posicion, contador = 0;
        //se busca la primera vez que aparece
        posicion = cadena.indexOf(caracter);
        while (posicion != -1) { //mientras se encuentre el caracter
            contador++;           //se cuenta
            //se sigue buscando a partir de la posición siguiente a la encontrada                                 
            posicion = cadena.indexOf(caracter, posicion + 1);
        }
        return contador;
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
        return "";
    }
    
}
