package ejercicio;

import java.util.Scanner;

public class Main {
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {

	    int opcion1;

	    do {

	        System.out.println("\n-_-_-_-_-_-_-_- Menu principal -_-_-_-_-_-_-_-");
	        System.out.println("1. PARTE 1 / Ciclos y operaciones numericas");
	        System.out.println("2. PARTE 2 / Condiciones y divisibles");
	        System.out.println("3. PARTE 3 / Uso del Switch");
	        System.out.println("4. PARTE 4 / Analisis Numerico");
	        System.out.println("5. PARTE 5 / Patrones");
	        System.out.println("0. Salir");

	        System.out.print("Ingresa la opcion: ");

	        try {
	            opcion1 = Integer.parseInt(scanner.nextLine());
	        } catch (NumberFormatException e) {
	            opcion1 = -1;
	        }

	        switch(opcion1){

	        // ================= PARTE 1 =================
	        case 1:

	            int opcion2;

	            do{

	                System.out.println("\nCICLOS Y OPERACIONES NUMERICAS");
	                System.out.println("1. Programa 1");
	                System.out.println("2. Programa 2");
	                System.out.println("3. Programa 3");
	                System.out.println("4. Programa 4");
	                System.out.println("5. Programa 5");
	                System.out.println("0. Regresar");

	                opcion2 = Integer.parseInt(scanner.nextLine());

	                switch(opcion2){

	                case 1:
	                    System.out.print("Ingrese n: ");
	                    int n1 = Integer.parseInt(scanner.nextLine());
	                    sumaDivisibles4(n1);
	                break;

	                case 2:
	                    System.out.print("Ingrese n: ");
	                    int n2 = Integer.parseInt(scanner.nextLine());
	                    factorial(n2);
	                break;

	                case 3:
	                    System.out.print("Cuantos numeros ingresara: ");
	                    int n3 = Integer.parseInt(scanner.nextLine());
	                    contarNumeros(n3, scanner);
	                break;

	                case 4:
	                    System.out.print("Ingrese n: ");
	                    int n4 = Integer.parseInt(scanner.nextLine());
	                    promedioPares(n4);
	                break;

	                case 5:
	                    System.out.print("Ingrese numero: ");
	                    int n5 = Integer.parseInt(scanner.nextLine());
	                    sumaDigitos(n5);
	                break;

	                }

	            }while(opcion2 != 0);

	        break;


	        // ================= PARTE 2 =================
	        case 2:

	            int opcion3;

	            do{

	                System.out.println("\nCONDICIONES Y DIVISIBILIDAD");
	                System.out.println("6. Multiplo de 7 o 11");
	                System.out.println("7. Divisible entre 3 y no entre 2");
	                System.out.println("8. Hora del dia");
	                System.out.println("0. Regresar");

	                opcion3 = Integer.parseInt(scanner.nextLine());

	                switch(opcion3){

	                case 6:
	                    System.out.print("Ingrese numero: ");
	                    int n = Integer.parseInt(scanner.nextLine());
	                    multiplo7o11(n);
	                break;

	                case 7:
	                    System.out.print("Ingrese n: ");
	                    int n7 = Integer.parseInt(scanner.nextLine());
	                    divisibles3no2(n7);
	                break;

	                case 8:
	                    System.out.print("Ingrese hora (0-23): ");
	                    int h = Integer.parseInt(scanner.nextLine());
	                    horaDia(h);
	                break;

	                }

	            }while(opcion3 != 0);

	        break;


	        // ================= PARTE 3 =================
	        case 3:

	            int opcion4;

	            do{

	                System.out.println("\nUSO DEL SWITCH");
	                System.out.println("9. Numero romano");
	                System.out.println("10. Operaciones");
	                System.out.println("0. Regresar");

	                opcion4 = Integer.parseInt(scanner.nextLine());

	                switch(opcion4){

	                case 9:
	                    System.out.print("Ingrese numero (1-5): ");
	                    int r = Integer.parseInt(scanner.nextLine());
	                    romano(r);
	                break;

	                case 10:
	                    System.out.println("1 Sumar");
	                    System.out.println("2 Restar");
	                    System.out.println("3 Multiplicar");

	                    int op = Integer.parseInt(scanner.nextLine());

	                    System.out.print("Numero 1: ");
	                    int a = Integer.parseInt(scanner.nextLine());

	                    System.out.print("Numero 2: ");
	                    int b = Integer.parseInt(scanner.nextLine());

	                    operaciones(op,a,b);
	                break;

	                }

	            }while(opcion4 != 0);

	        break;


	        // ================= PARTE 4 =================
	        case 4:

	            int opcion5;

	            do{

	                System.out.println("\nANALISIS NUMERICO");
	                System.out.println("11 Mayor y menor");
	                System.out.println("12 Tabla division");
	                System.out.println("13 Digitos pares");
	                System.out.println("14 Numero triangular");
	                System.out.println("15 Promedio negativos");
	                System.out.println("0 Regresar");

	                opcion5 = Integer.parseInt(scanner.nextLine());

	                switch(opcion5){

	                case 11:
	                    System.out.print("Numero 1: ");
	                    int a = Integer.parseInt(scanner.nextLine());

	                    System.out.print("Numero 2: ");
	                    int b = Integer.parseInt(scanner.nextLine());

	                    mayorMenor(a,b);
	                break;

	                case 12:
	                    System.out.print("Ingrese numero: ");
	                    int n = Integer.parseInt(scanner.nextLine());
	                    tablaDivision(n);
	                break;

	                case 13:
	                    System.out.print("Ingrese numero: ");
	                    int n13 = Integer.parseInt(scanner.nextLine());
	                    digitosPares(n13);
	                break;

	                case 14:
	                    System.out.print("Ingrese numero: ");
	                    int n14 = Integer.parseInt(scanner.nextLine());
	                    triangular(n14);
	                break;

	                case 15:
	                    System.out.print("Cuantos numeros ingresara: ");
	                    int n15 = Integer.parseInt(scanner.nextLine());
	                    promedioNegativos(n15,scanner);
	                break;

	                }

	            }while(opcion5 != 0);

	        break;


	        // ================= PARTE 5 =================
	        case 5:

	            int opcion6;

	            do{

	                System.out.println("\nPATRONES Y TRANSFORMACIONES");
	                System.out.println("16 Multiplos de 6");
	                System.out.println("17 Potencia de 2");
	                System.out.println("18 Numero invertido");
	                System.out.println("19 Suma par o impar");
	                System.out.println("20 Celsius a Fahrenheit");
	                System.out.println("0 Regresar");

	                opcion6 = Integer.parseInt(scanner.nextLine());

	                switch(opcion6){

	                case 16:
	                    System.out.print("Ingrese n: ");
	                    int n16 = Integer.parseInt(scanner.nextLine());
	                    multiplos6(n16);
	                break;

	                case 17:
	                    System.out.print("Ingrese numero: ");
	                    int n17 = Integer.parseInt(scanner.nextLine());
	                    potencia2(n17);
	                break;

	                case 18:
	                    System.out.print("Ingrese numero: ");
	                    int n18 = Integer.parseInt(scanner.nextLine());
	                    invertir(n18);
	                break;

	                case 19:
	                    System.out.print("Ingrese n: ");
	                    int n19 = Integer.parseInt(scanner.nextLine());
	                    sumaParImpar(n19);
	                break;

	                case 20:
	                    System.out.print("Ingrese Celsius: ");
	                    double c = Double.parseDouble(scanner.nextLine());
	                    celsiusFahrenheit(c);
	                break;

	                }

	            }while(opcion6 != 0);

	        break;

	        }

	    }while(opcion1 != 0);

	}
	
	// PROGRAMA 1 - Suma de numeros divisibles entre 4
	public static void sumaDivisibles4(int n){
	    int suma = 0;

	    for(int i=1;i<=n;i++){
	        if(i%4==0){
	            suma = suma + i;
	        }
	    }

	    System.out.println("Suma: " + suma);
	}


	// PROGRAMA 2 - Factorial de un numero
	public static void factorial(int n){
	    int fact = 1;

	    for(int i=1;i<=n;i++){
	        fact = fact * i;
	    }

	    System.out.println("Factorial: " + fact);
	}


	// PROGRAMA 3 - Contar positivos, negativos y ceros
	public static void contarNumeros(int n, Scanner sc){
	    int pos=0, neg=0, cero=0;

	    for(int i=0;i<n;i++){
	        int num = sc.nextInt();

	        if(num>0)
	            pos++;
	        else if(num<0)
	            neg++;
	        else
	            cero++;
	    }

	    System.out.println("Positivos: "+pos);
	    System.out.println("Negativos: "+neg);
	    System.out.println("Ceros: "+cero);
	}


	// PROGRAMA 4 - Promedio de numeros pares
	public static void promedioPares(int n){
	    int suma=0;
	    int cont=0;

	    for(int i=1;i<=n;i++){
	        if(i%2==0){
	            suma+=i;
	            cont++;
	        }
	    }

	    if(cont>0)
	        System.out.println("Promedio: "+(suma/cont));
	}


	// PROGRAMA 5 - Suma de digitos
	public static void sumaDigitos(int n){
	    int suma=0;

	    while(n>0){
	        suma += n%10;
	        n = n/10;
	    }

	    System.out.println("Suma digitos: "+suma);
	}


	// PROGRAMA 6 - Multiplo de 7 o 11
	public static void multiplo7o11(int n){
	    if(n%7==0 || n%11==0)
	        System.out.println("Es multiplo de 7 o 11");
	    else
	        System.out.println("No es multiplo de 7 ni 11");
	}


	// PROGRAMA 7 - Divisibles entre 3 pero no entre 2
	public static void divisibles3no2(int n){
	    for(int i=1;i<=n;i++){
	        if(i%3==0 && i%2!=0){
	            System.out.println(i);
	        }
	    }
	}


	// PROGRAMA 8 - Determinar parte del dia
	public static void horaDia(int hora){

	    if(hora>=6 && hora<12)
	        System.out.println("Mañana");

	    else if(hora>=12 && hora<18)
	        System.out.println("Tarde");

	    else
	        System.out.println("Noche");
	}


	// PROGRAMA 9 - Numero romano con switch
	public static void romano(int n){

	    switch(n){

	        case 1:
	            System.out.println("I");
	        break;

	        case 2:
	            System.out.println("II");
	        break;

	        case 3:
	            System.out.println("III");
	        break;

	        case 4:
	            System.out.println("IV");
	        break;

	        case 5:
	            System.out.println("V");
	        break;

	        default:
	            System.out.println("Numero invalido");
	    }
	}


	// PROGRAMA 10 - Operaciones con switch
	public static void operaciones(int op,int a,int b){

	    switch(op){

	        case 1:
	            System.out.println("Resultado: "+(a+b));
	        break;

	        case 2:
	            System.out.println("Resultado: "+(a-b));
	        break;

	        case 3:
	            System.out.println("Resultado: "+(a*b));
	        break;

	        default:
	            System.out.println("Opcion invalida");
	    }
	}


	// PROGRAMA 11 - Mayor, menor y diferencia
	public static void mayorMenor(int a,int b){

	    int mayor = Math.max(a,b);
	    int menor = Math.min(a,b);
	    int dif = Math.abs(a-b);

	    System.out.println("Mayor: "+mayor);
	    System.out.println("Menor: "+menor);
	    System.out.println("Diferencia: "+dif);
	}


	// PROGRAMA 12 - Tabla de division
	public static void tablaDivision(int n){

	    for(int i=1;i<=10;i++){
	        System.out.println(n+" / "+i+" = "+(n/i));
	    }
	}


	// PROGRAMA 13 - Cantidad de digitos pares
	public static void digitosPares(int n){

	    int cont=0;

	    while(n>0){

	        int d = n%10;

	        if(d%2==0)
	            cont++;

	        n/=10;
	    }

	    System.out.println("Digitos pares: "+cont);
	}


	// PROGRAMA 14 - Numero triangular
	public static void triangular(int n){

	    int suma=0;
	    int i=1;

	    while(suma<n){
	        suma+=i;
	        i++;
	    }

	    if(suma==n)
	        System.out.println("Es triangular");
	    else
	        System.out.println("No es triangular");
	}


	// PROGRAMA 15 - Promedio de negativos
	public static void promedioNegativos(int n,Scanner sc){

	    int suma=0;
	    int cont=0;

	    for(int i=0;i<n;i++){

	        int num=sc.nextInt();

	        if(num<0){
	            suma+=num;
	            cont++;
	        }
	    }

	    if(cont>0)
	        System.out.println("Promedio: "+(suma/cont));
	    else
	        System.out.println("No hay negativos");
	}


	// PROGRAMA 16 - Primeros multiplos de 6
	public static void multiplos6(int n){

	    for(int i=1;i<=n;i++){
	        System.out.println(i*6);
	    }
	}


	// PROGRAMA 17 - Potencia de 2
	public static void potencia2(int n){

	    while(n>1){

	        if(n%2!=0){
	            System.out.println("No es potencia de 2");
	            return;
	        }

	        n/=2;
	    }

	    System.out.println("Es potencia de 2");
	}


	// PROGRAMA 18 - Numero invertido
	public static void invertir(int n){

	    int inv=0;

	    while(n>0){

	        inv = inv*10 + n%10;

	        n/=10;
	    }

	    System.out.println(inv);
	}


	// PROGRAMA 19 - Suma del 1 al n par o impar
	public static void sumaParImpar(int n){

	    int suma = n*(n+1)/2;

	    if(suma%2==0)
	        System.out.println("La suma es par");
	    else
	        System.out.println("La suma es impar");
	}


	// PROGRAMA 20 - Celsius a Fahrenheit
	public static void celsiusFahrenheit(double c){

	    double f = (c*9/5)+32;

	    System.out.println("Fahrenheit: "+f);
	}
       
    }


