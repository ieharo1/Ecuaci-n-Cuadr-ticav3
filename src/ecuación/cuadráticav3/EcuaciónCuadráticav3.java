/*
 * Clase fuera del main
 * Isaac Haro, Daniel Arcos, Martin Guerra, Mateo Lincango y Rubens Alarcon*
 */
package ecuación.cuadráticav3;

import java.util.Scanner;

/**
 *
 * @author Scrappy Doo Coco
 */
public class EcuaciónCuadráticav3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        while(true){
            int a,b,c;
            Scanner sc= new Scanner(System.in);
            System.out.println("Ingrese su Ecuación Cuadrática ax^2+bx+c");
            System.out.println("Ingrese a");
            a=sc.nextInt();
            System.out.println("Ingrese b");
            b=sc.nextInt();
            System.out.println("Ingrese c");
            c=sc.nextInt();
            EcuaciónCuadráticaClase ec = new EcuaciónCuadráticaClase(a,b,c);
            System.out.println("X1= "+ec.x1(ec.Raiz(a, b, c), a, b));
            System.out.println("X2= " +ec.x2(ec.Raiz(a, b, c), a, b));
            if(Math.pow(b, 2)-(4*a*c)<0){
            System.out.println("Su raíz es imaginaria, FIN DEL PROGRAMA, compile nuevamente para hacer");
            break;
            }
        }
    }
    
}
