package Encapsulacion;

public class Main {

    public static void main(String[] args) {

        // ===== PERSONA =====
        System.out.println("----- PERSONA -----");

        Persona p1 = new Persona("Jery", "Barrientos Peraza", 25);
        Persona p2 = new Persona("Lilian", "Mendez", 45);
        Persona p3 = new Persona("Walter", "Cordova", 30);

        p1.mostrar();
        p2.mostrar();
        p3.mostrar();


    
              System.out.println("\n----- RECTANGULO -----");

        Rectangulo r1 = new Rectangulo(5, 4);
        Rectangulo r2 = new Rectangulo(6, 3);

        double area1 = r1.area();
        double area2 = r2.area();

        System.out.println("Area 1: " + area1);
        System.out.println("Area 2: " + area2);

        if (area1 > area2) {
            System.out.println("El rectangulo 1 tiene mayor area");
        } else {
            System.out.println("El rectangulo 2 tiene mayor area");
        }


       
              System.out.println("\n----- PRODUCTO -----");

        Producto prod1 = new Producto("001", "Laptop", 5000);
        Producto prod2 = new Producto("002", "Mouse", 200);

        prod1.aplicarDescuento(10);
        prod2.aplicarDescuento(20);

        prod1.mostrar();
        prod2.mostrar();


       
                 System.out.println("\n----- CUENTA -----");

        Cuenta cuenta = new Cuenta("Luis", 1000);

        cuenta.depositar(500);
        cuenta.retirar(300);
        cuenta.retirar(2000); 

        cuenta.mostrar();


       
               System.out.println("\n----- LIBRO -----");

        Libro l1 = new Libro("Libro A", "Autor 1", 150);
        Libro l2 = new Libro("Libro B", "Autor 2", 350);
        Libro l3 = new Libro("Libro C", "Autor 3", 500);

        if (l1.esLargo()) System.out.println("Libro A es largo");
        if (l2.esLargo()) System.out.println("Libro B es largo");
        if (l3.esLargo()) System.out.println("Libro C es largo");


        
               System.out.println("\n----- CALCULADORA -----");

        Calculadora calc = new Calculadora();

        System.out.println("Suma: " + calc.sumar(10, 5));
        System.out.println("Resta: " + calc.restar(10, 5));
        System.out.println("Multiplicacion: " + calc.multiplicar(10, 5));
        System.out.println("Division: " + calc.dividir(10, 5));
        System.out.println("Division entre cero: " + calc.dividir(10, 0));

                 System.out.println("\n----- FECHA -----");

        Fecha f1 = new Fecha(10, 5, 2024);
        Fecha f2 = new Fecha(32, 13, 2024);
        Fecha f3 = new Fecha(25, 12, 2023);

        System.out.println("Fecha 1 valida: " + f1.esValida());
        System.out.println("Fecha 2 valida: " + f2.esValida());
        System.out.println("Fecha 3 valida: " + f3.esValida());
    }
}