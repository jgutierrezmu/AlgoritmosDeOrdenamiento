import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AlgoritmosOrdenamiento {

    //VARIABLES GLOBALES PARA ACCESO A TODOS LOS METODOS
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static int opcionUsuario = -1;
    static String palabraBuscar;
    static String [] arregloPalabras;

    //METODO MAIN
    public static void main(String[] args) throws IOException {
        do {
            menuPrincipal();
        } while (opcionUsuario != 0);
    }

    //METODO PARA EL MENU PRINCIPAL DEL SISTEMA
    public static void menuPrincipal () throws IOException {
        System.out.println("----- ALGORITMOS DE ORDENAMIENTO  -----");
        System.out.println("1. Definir nuevo arreglo y tipo de ordenamiento");
        System.out.println("2. Hacer busqueda binaria");
        System.out.println("0. Salir");
        System.out.print("Digite la opcion que desea: ");
        opcionUsuario = Integer.parseInt(br.readLine());
        switch (opcionUsuario) {
            case 1:
                opcionUsuario = -1;
                nuevoArreglo();
                menuAlgoritmos();
                break;
            case 2:
                if (arregloPalabras == null) {
                    System.out.println("Tiene que llenar el arreglo primero");
                } else {
                    busquedaBinaria(arregloPalabras);
                }
                break;
            case 0:
                System.out.println("Saliendo del sistema...");
                System.out.println("Realizado por Arturo G. (2025)");
                break;
            default:
                System.out.println("Digite una opcion valida");
                break;
        }

    }

    //METODO PARA LA CREACION DE NUEVO ARREGLO
    public static void nuevoArreglo () throws IOException {
        int cantidadPalabras = 0;
        System.out.println("Digite cuantas palabras desea analizar");
        cantidadPalabras = Integer.parseInt(br.readLine());
        arregloPalabras =  new String[cantidadPalabras];
        for (int i = 0; i < cantidadPalabras; i++) {
            System.out.println("Digite la palabra #" +  (i + 1) + ": ");
            arregloPalabras[i] = br.readLine();
        }
    }

    //METODO PARA EL MENU DE LOS DIFERENTES TIPOS DE ORDENAMIENTO
    public static void menuAlgoritmos() throws IOException {
        System.out.println("----- ALGORITMOS DE ORDENAMIENTO -----");
        System.out.println("1. Ordenamiento por selección");
        System.out.println("2. Ordenamiento por inserción");
        System.out.println("3. Ordenamiento por burbuja");
        System.out.println("4. Ordenamiento por mergesort");
        System.out.println("5. Ordenamiento por quicksort");
        System.out.print("Digite el ordanmiento que desea probar: ");
        opcionUsuario = Integer.parseInt(br.readLine());
        switch (opcionUsuario) {
            case 1:
                ordenamientoSeleccion(arregloPalabras);
                break;
            case 2:
                ordenamientoInsercion(arregloPalabras);
                break;
            case 3:
                ordenamientoBurbuja(arregloPalabras);
                break;
            case 4:
                System.out.println("Arreglo original:");
                imprimirArreglo(arregloPalabras); //Imprimir el arreglo antes del ordenamiento
                ordenamientoMergeSort(arregloPalabras);
                System.out.println("Arreglo ordenado:");
                imprimirArreglo(arregloPalabras); // Imprimir el arreglo ordenado
                break;
            case 5:
                ordenamientoQuickSort(arregloPalabras);
                break;
            default:
                System.out.println("Digite una opcion valida");
                opcionUsuario = -1;
                break;
        }
    }

    //METODO PARA REALIZAR ORDENAMIENTO POR EL METODO DE SELECCION
    public static void ordenamientoSeleccion (String [] vectorOrdenar) {
        System.out.println("Arreglo original: ");
        imprimirArreglo(vectorOrdenar); //Imprimir arreglo antes del ordenamiento
        int cantidadPalabras = vectorOrdenar.length;
        int menor;
        String temp;
        //Se recorreo un for externo paratodo el arreglo
        for (int i = 0; i < (cantidadPalabras-1); i++) {
            menor = i;
            for (int j = i + 1 ; j < cantidadPalabras; j++ ) {
                //Se determinar si la primera para el menor que la segunda palabra
                if (vectorOrdenar[j].compareToIgnoreCase(vectorOrdenar[menor]) < 0) { //AL SER STRINGS, SE DEBE UTLIZAR EL COMPARADOS "COMPARE TO"
                    menor = j;
                }
            }
            //Se ajustan las palabras según orden
            temp = vectorOrdenar[i];
            vectorOrdenar[i] = vectorOrdenar[menor];
            vectorOrdenar[menor] = temp;
        }
        System.out.println("Arreglo ordenado: ");
        imprimirArreglo(vectorOrdenar); //Imprimier arreglo despues del ordenamiento

        //COMENTARIOS ACERCA DEL ORDENAMIENTO POR SELECCION:
        //El metodo de selección posee una notación O grande de O(n^2) para todos sus casos (peor, promedio y mejor).
        //El motivo de esta notación es que sin importar el estado inicial del arreglo, el algoritmo siempre debe realizar
        //el mismo número de comparaciones para encontrar el elemento más pequeño y colocarlo en su posición correcta.
        //La principal ventaja del Selección es que garantiza un mínimo número de intercambios , lo cual lo hace preferible
        //cuando el costo de mover datos es muy alto, pero su rendimiento general sigue siendo deficiente para arreglos grandes.
    }

    //METODO PARA REALIZAR ORDENAMIENTO POR EL METODO DE INSERCION
    public static void ordenamientoInsercion(String[] vectorOrdenar) {
        System.out.println("Arreglo original:");
        imprimirArreglo(vectorOrdenar);
        for (int i = 1; i < vectorOrdenar.length; i++) {
            String temp = vectorOrdenar[i];
            int j = i - 1;
            while (j >= 0 && vectorOrdenar[j].compareToIgnoreCase(temp) < 0) {
                vectorOrdenar[j + 1] = vectorOrdenar[j];
                j--;
            }
            vectorOrdenar[j + 1] = temp;
        }
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(vectorOrdenar);

        //COMENTARIOS ACERCA DEL ORDENAMIENTO POR INSERCION:
        //El metodo por inserción, al igual que el de burbuja posee una notación O grande de O(n^2) para el peor caso y el promedio.
        //La fortaleza de este metodo se encuentra en el mejor caso, donde está casi completamente ordeando, consiguiendo una eficiencia de O(n).
        //Este metodo es eficiente para arreglos pequeños y medianamente ordenados.
    }

    //METODO PARA REALIZAR ORDENAMIENTO POR EL METODO DE BURBUJA
    public static void ordenamientoBurbuja (String [] vectorOrdenar) {
        System.out.println("Arreglo original:");
        imprimirArreglo(vectorOrdenar); //Impresión de arreglo antes del ordenamiento

        //For externo para recoerre el arreglo
        for (int i = vectorOrdenar.length - 1; i > 0; i--) {
            for (int j =0 ; j<i; j++) {
                //Determinar si la primera palabra es lexicograficamente mayor que la segunda
                if (vectorOrdenar[j].compareToIgnoreCase(vectorOrdenar[j+1]) > 0) {
                    //Si la primera palabra es mayor se cambian las palabras
                    String temp = vectorOrdenar[j];
                    vectorOrdenar[j] = vectorOrdenar[j+1]; //Palabra en segundo posicion pasa a primera
                    vectorOrdenar[j+1] = temp; //la primera posición pasa a la segunda posición
                }
            }
        }
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(vectorOrdenar); //Impresión del arreglo luego del ordenamiento

        //COMENTARIOS ACERCA DEL ORDENAMIENTO POR EL METODO BURBUJA:
        //El metodo burbuja conceptualmente se conoce como el metodo más simple de ordenamiento, sin embargo es el más lento e ineficiente que los demás.
        //A nivel de notación O grande, este metodo se comparta como O(n^2). Este significa que el tiempo de ejecución aumenta de manera importante mientras
        //se tienen más elementos en el arreglo, ya que la cantidad de comparaciones es proporcional a n por n.
    }

    //METODO PARA REALIZAR ORDENAMIENTO POR EL METODO DE MERGE SORT
    public static void ordenamientoMergeSort(String[] vectorOrdenar) {
        //Se revisa inicialmente si el arreglo tiene le dimension suficiente para ser evaluado
        if (vectorOrdenar.length < 2) {
            return;
        }

        //Se divide el arreglo original para crear los arreglos auxiliares
        int mid = vectorOrdenar.length / 2;

        //Crear arreglos auxiliares
        String[] izq = new String[mid];
        String[] der = new String[vectorOrdenar.length - mid];

        //Se rellena el primer arreglo auxiliar
        for (int i = 0; i < mid; i++) {
            izq[i] = vectorOrdenar[i];
        }

        //Se rellena el segundo arreglo auxiliar
        for (int i = mid; i < vectorOrdenar.length; i++) {
            der[i - mid] = vectorOrdenar[i];
        }

        //Se aplica recursividad para ir dividiendo más mitades
        ordenamientoMergeSort(izq);
        ordenamientoMergeSort(der);

        //Se juntan los diferentes arrays auxiliares
        merge(vectorOrdenar, izq, der);

        //COMENTARIOS ACERCA DEL ORDENAMIENTO POR EL METODO MERGESORT:
        //El metodo "mergsort", con respecto a los metodos sencillos (Selección, inserción y burbuja) es mucho más eficiente.
        //A nivel de notación O grande, el metodo trabaja en O(NlogN) para todos los casos. Esta eficiencia se logra con por la división
        //recursiva de los arreglos para posteriormente ser unido.
    }

    //METODO PARA REALIZAR ORDENAMIENTO POR EL METODO DE QUICKSORT
    public static void ordenamientoQuickSort(String[] arreglo) {
        System.out.println("Arreglo original:");
        imprimirArreglo(arreglo); //Mostrar arrelgo antes de ordenamiennto

        //Llamada a metodo recursivo
        //Como parametro recibe el arreglo a ordenar y los indices de la posición inicial y final
        recQuickSort(arreglo, 0, arreglo.length - 1);

        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);//Mostrar arreglo despues de ordenamiento

        //COMENTARIOS ACERCA DEL ORDENAMIENTO POR EL METODO QUICKSORT:
        //El metodo quicksort es una de los metodos de ordenamiento más rapidos.
        //A nivel de notracion O grande, en su caso promedio y mejor caso utiliza O(NlogN).
        //mientras que para su peor caso utiliza O(n^2).
    }

    //METODO PARA LA BUSQUEDA BIANRIA DE UNA PALABRA EN EL ARREGLO
    public static void busquedaBinaria (String[] arreglo) throws IOException {
        //Declaracion de variables
        int n =  arreglo.length;
        int pivote = (n/2)-1;
        int limiteMenor = 0;
        int limiteMayor = n-1;

        //Primero se solicita la palabra que se desea buscar:
        System.out.print("Digite la palabra que desea buscar: ");
        palabraBuscar = br.readLine();

        while (!arreglo[pivote].equals(palabraBuscar)) {
            if (arreglo[pivote].compareToIgnoreCase(palabraBuscar) > 0) {
                limiteMayor = pivote - 1;
            } else {
                limiteMenor = pivote + 1;
            }

            if (limiteMenor > limiteMayor) {
                System.out.println("La palabra buscada no se encuentra");
                return;
            }

            pivote = (limiteMayor+limiteMenor)/2;
        }
        System.out.println("El dato existe y se encuentra en posicion: " + pivote);

        //COMETARIOS ACERCA DE LA EFICIENCIA DE LA BUSQUEDA BINARIA:
        //El algoritmo de busqueda binaria es el metodo de busqueda mas eficiente siempre y cuando los datos ya estén ordenados.
        //La notación O grande que presenta es de O(logN) para sus tres casos: peor, promedio y mejor.
        //El secreto de la eficiencia de este algoritmo está en el descarte de la mitad de los elementos del arreglo, por lo que el
        //tiempo de busqueda aumenta logaritmicamente con el tamaño del arreglo.
    }

    //METODO PARA IMPRIMIR UN ARREGLO CUALQUERA DE STRINGS
    public static void imprimirArreglo (String [] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + " ");
        }
        System.out.println();
    }

    //METODO PARA UNIR DOS ARRAYS (COMPLEMENTO DE MERGESORT)
    private static void merge(String[] arreglo, String[] izq, String[] der) {
        //Definicion de contadores para cada mitad y arreglo final ordeando
        int i = 0;
        int j = 0;
        int k = 0;

        //Ciclo while para ordenar elementos siempre y cuando ambas mitades tengan elementos todavia
        while (i < izq.length && j < der.length) {
            // Comparacion de elementos para array izquierdo vs derecho
            if (izq[i].compareToIgnoreCase(der[j]) <= 0) {
                // El elemento de la izquierda va primero
                arreglo[k++] = izq[i++];
            } else {
                // El elemento de la derecha va primero
                arreglo[k++] = der[j++];
            }
        }

        // Ciclo while para terminar de agregar elementos del lado izquierdo al arreglo final ordenado
        while (i < izq.length) {
            arreglo[k++] = izq[i++];
        }

        // Ciclo while para terminar de agregar elementos del lado derecho al arreglo final ordenado
        while (j < der.length) {
            arreglo[k++] = der[j++];
        }
    }

    //METODO RECURSIVO (COMPLEMENTO DE QUICKSORT)
    private static void recQuickSort(String[] array, int inf, int sup) {
        //Se revisa que el elemento tenga elementos suficentes para proceder con el ordenamiento
        if (inf >= sup) {
            return;
        }

        //Se escoge el elemento pivote para el metodo.
        String pivot = array[sup];

        //Se divide el arreglo para mover los elementos menores a la izquierda y mayores a la derecha
        int partitionIndex = partition(array, inf, sup, pivot);

        //LLamada de metodos recursivos para cada indice limite
        recQuickSort(array, inf, partitionIndex - 1); // Subarreglo izquierdo
        recQuickSort(array, partitionIndex + 1, sup); // Subarreglo derecho
    }

    //METODO PARA PARTICION (COMPLEMENTO DE QUICKSORT)
    private static int partition(String[] array, int lowIndex, int highIndex, String pivot) {
        int leftPointer = lowIndex;
        int rightPointer = highIndex;

        while (leftPointer < rightPointer) {
            // Mover el puntero izquierdo hasta encontrar un elemento MAYOR que el pivote
            while (leftPointer < rightPointer && array[leftPointer].compareToIgnoreCase(pivot) <= 0) {
                leftPointer++;
            }

            // Mover el puntero derecho hasta encontrar un elemento MENOR que el pivote
            while (leftPointer < rightPointer && array[rightPointer].compareToIgnoreCase(pivot) >= 0) {
                rightPointer--;
            }

            // Intercambiar los elementos que están en la posición incorrecta
            swap(array, leftPointer, rightPointer);
        }

        // Después de que los punteros se cruzan, leftPointer es el índice donde debe ir el pivote.
        // Intercambiar el pivote (que estaba en highIndex) con el elemento en leftPointer.
        swap(array, leftPointer, highIndex);

        // Retornar la posición final del pivote.
        return leftPointer;
    }

    //METODO PARA SUSTITUIR ELEMENTO (COMPLEMENTO DE QUICKSORT)
    private static void swap(String[] array, int index1, int index2) {
        String temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }
}
