/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecuación.cuadráticav3;

/**
 *
 * @author Scrappy Doo Coco
 */
public class EcuaciónCuadráticaClase {
    private int a;
    private int b;
    private int c;
    EcuaciónCuadráticaClase(int a, int b, int c) {
        this.a=a;
        this.b=b;
        this.c=c;
    }
    public double Raiz(int a, int b, int c){
        double raiz1;
        raiz1=Math.sqrt(Math.pow(b, 2)-(4*a*c));
        return raiz1;
    }
    public double x1(double raiz1, int a, int b){
        double x1;
        x1=((-b+raiz1)/(2*a));
        return x1;
    }
    public double x2(double raiz1, int a, int b){
        double x2;
        x2=((-b+raiz1)/(2*a));
        return x2;
    }
    
}
