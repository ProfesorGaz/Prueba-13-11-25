
package mx.edu.cesba;


public class ForArray {
    
    public static void main(String[] args) {
        
        String[] nombres = {"Ana", "Luis", "Carlos", "Maria"};

        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Elemento en posicion " + i + ": " + nombres[i]);
        }
    }
    
}
 /*
📘 Explicación paso a paso:

String[] nombres = {"Ana", "Luis", "Carlos", "María"}; → se crea un array de String.

nombres.length → devuelve la cantidad de elementos del array.

for (int i = 0; i < nombres.length; i++) → recorre
*/