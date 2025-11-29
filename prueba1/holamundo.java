
package prueba1;

import java.util.Scanner;

public class holamundo {


    int var = 1;
    int var2 =2;

    char var3 = 'a';
    String  var4 = "hola mundo";

    public void mostrar_datos(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el valor de la variable");
        var = sc.nextInt();

        System.out.println("Ingrese el valor de la variable2");
        var2 = sc.nextInt();
        System.out.println("Ingrese el valor de la variable3");
        var3 = sc.next().charAt(0);
        System.out.println("Ingrese el valor de la variable4");
        var4 = sc.next();




    }

    public int getVar() {
        return var;
    }


    public void setVar(int var) {
        this.var = var;

    }

    public int getVar2() {
        return var2;
    }

    public void setVar2(int var2) {

        this.var2 = var2;
    }

    public char getVar3() {
        return var3;

    }

    public void setVar3(char var3) {

        this.var3 = var3;

    }

    public


}


