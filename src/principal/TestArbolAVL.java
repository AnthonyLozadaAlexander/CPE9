package principal;

import arbolBinario.Arbol;
import arbolBinario.ArbolAVL;
import arbolBinario.NodoArbol;

public class TestArbolAVL {
    public static void main(String[] args) {
        ArbolAVL<Persona> arbolAVL = new ArbolAVL<Persona>("MiAVL");
        Persona persona10 = new Persona("0714372661", "Alan Coronado");
        Persona persona11 = new Persona("0973548392", "Carlos Perez");
        Persona menor, mayor;

        long inicio, fin;
        boolean encontrado = false;
        boolean noEncontrado = false;
        boolean encontradoCedula = false;
        boolean noEncontradoCedula = false;

        System.out.println("--------------------------------------------------");
        System.out.println("|               INSERCION DE DATOS               |");
        System.out.println("--------------------------------------------------");
        System.out.println("Ingreso John Bocca (0721687531)");
        arbolAVL.insertar(new Persona("0721687531", "John Bocca"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();

        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Brian Banegas (0705297810)");
        arbolAVL.insertar(new Persona("0705297810", "Brian Banegas"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();

        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Adi Shumi (0745348854)");
        arbolAVL.insertar(new Persona("0745348854", "Adi Shumi"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Dennis Rivera (0718834146)");
        arbolAVL.insertar(new Persona("0718834146", "Dennis Rivera"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Richard Briones (0700903750)");
        arbolAVL.insertar(new Persona("0700903750", "Richard Briones"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Alan Tumbaco (0724593975)");
        arbolAVL.insertar(new Persona("0724593975", "Alan Tumbaco"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Linus Torres (0705355188)");
        arbolAVL.insertar(new Persona("0705355188", "Linus Torres"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Bill Gallardo (0733723480)");
        arbolAVL.insertar(new Persona("0733723480", "Bill Gallardo"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Ada Lomas (0753927813)");
        arbolAVL.insertar(new Persona("0753927813", "Ada Lomas"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("Ingreso Alan Coronado (0714372661)");
        arbolAVL.insertar(new Persona("0714372661", "Alan Coronado"));
        arbolAVL.listarAmplitud();
        System.out.println();
        arbolAVL.listarAmplitudNiveles();

        System.out.println("\n--------------------------------------------------");
        System.out.println("|               BUSQUEDA DE DATOS                |");
        System.out.println("--------------------------------------------------\n");

        System.out.println("--------------------------------------------------");
        System.out.println("|               BUSQUEDA PERSONA 10              |");
        System.out.println("--------------------------------------------------");
        inicio = System.nanoTime();
        encontrado = arbolAVL.buscar(persona10);
        fin = System.nanoTime();
        System.out.println("Buscar Alan Coronado (0714372661): " + encontrado);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");

        System.out.println("--------------------------------------------------");
        System.out.println("|               BUSQUEDA PERSONA 11              |");
        System.out.println("--------------------------------------------------");
        persona11 = new Persona("0973548392", "Carlos Perez");
        inicio = System.nanoTime();
        noEncontrado = arbolAVL.buscar(persona11);
        fin = System.nanoTime();
        System.out.println("Buscar Carlos Perez (0973548392): " + noEncontrado);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");

        System.out.println("--------------------------------------------------");
        System.out.println("|               BUSQUEDA CEDULA 10               |");
        System.out.println("--------------------------------------------------");
        inicio = System.nanoTime();
        encontradoCedula = buscar(arbolAVL.getRaiz(), "0714372661");
        fin = System.nanoTime();
        System.out.println("Buscar cedula 0714372661 (Alan Coronado): " + encontradoCedula);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");

        System.out.println("--------------------------------------------------");
        System.out.println("|               BUSQUEDA CEDULA 11               |");
        System.out.println("--------------------------------------------------");
        inicio = System.nanoTime();
        noEncontradoCedula = buscar(arbolAVL.getRaiz(), "0973548392");
        fin = System.nanoTime();
        System.out.println("Buscar cedula \"0973548392\" (Carlos Perez): " + noEncontradoCedula);
        System.out.println("Tiempo: " + (fin - inicio) + " ns");

        System.out.println("--------------------------------------------------");
        System.out.println("|            INFORMACION DEL ARBOL AVL           |");
        System.out.println("--------------------------------------------------");
        arbolAVL.info();

        System.out.println("--------------------------------------------------");
        System.out.println("|            RECORRIDOS DEL ARBOL  AVL           |");
        System.out.println("--------------------------------------------------");
        System.out.println("-----------------Recorrido PreOrden-----------------");
        arbolAVL.preOrder();
        System.out.println("\n-----------------Recorrido InOrden------------------");
        arbolAVL.inOrder();
        System.out.println("\n-----------------Recorrido PosOrden-----------------");
        arbolAVL.postOrder();
        System.out.println("\n-----------------Recorrido Amplitud-----------------");
        arbolAVL.listarAmplitud();
        System.out.println("\n-----------------Recorrido Amplitud por niveles-----------------");
        arbolAVL.listarAmplitudNiveles();

        System.out.println("\n--------------------------------------------------");
        System.out.println("|               ELIMINACION DE DATOS              |");
        System.out.println("--------------------------------------------------\n");

        menor = arbolAVL.menor();
        System.out.println("--------------------------------------------------");
        System.out.println("|               DATO MENOR ELIMINAR               |");
        System.out.println("--------------------------------------------------");
        arbolAVL.eliminar(menor);
        System.out.println("\n-----------------Recorrido Amplitud-----------------");
        arbolAVL.listarAmplitud();
        System.out.println();
        System.out.println("\n-----------------Recorrido Amplitud por niveles-----------------");
        arbolAVL.listarAmplitudNiveles();
        System.out.println("\n--------------------------------------------------");
        System.out.println("|              ALTURA DEL ARBOL AVL              |");
        System.out.println("--------------------------------------------------\n");
        System.out.println("Altura del arbol: " + arbolAVL.altura());
        System.out.println("Altura subarbol izquierdo de la raiz: "
                + alturaSubArbol(arbolAVL.getRaiz().getIz()));
        System.out.println("Altura subarbol derecho de la raiz: "
                + alturaSubArbol(arbolAVL.getRaiz().getDe()));

        mayor = arbolAVL.mayor();
        System.out.println("--------------------------------------------------");
        System.out.println("|               DATO MAYOR ELIMINAR               |");
        System.out.println("--------------------------------------------------");
        System.out.println("Dato mayor a eliminar: " + mayor);
        arbolAVL.eliminar(mayor);
        System.out.println("\n-----------------Recorrido Amplitud-----------------");
        arbolAVL.listarAmplitud();
        System.out.println();
        System.out.println("\n-----------------Recorrido Amplitud por niveles-----------------");
        arbolAVL.listarAmplitudNiveles();

        System.out.println("\n--------------------------------------------------");
        System.out.println("|              ALTURA DEL ARBOL AVL              |");
        System.out.println("--------------------------------------------------\n");
        System.out.println("Altura del arbol: " + arbolAVL.altura());
        System.out.println("Altura subarbol izquierdo de la raiz: "
                + alturaSubArbol(arbolAVL.getRaiz().getIz()));
        System.out.println("Altura subarbol derecho de la raiz: "
                + alturaSubArbol(arbolAVL.getRaiz().getDe()));

    }

    static boolean buscar(NodoArbol<Persona> arbol, String cedula) {
        boolean resul = false;
        if (arbol != null) {
            if (arbol.getClave().getCedula().compareTo(cedula) == 0) {
                resul = true;
            } else if (arbol.getClave().getCedula().compareTo(cedula) > 0) {
                resul = buscar(arbol.getIz(), cedula);
            } else {
                resul = buscar(arbol.getDe(), cedula);
            }
        }
        return resul;
    }

    static <T extends Comparable<T>> int alturaSubArbol(NodoArbol<T> arbol) {
        Arbol<T> aux = new Arbol<>();
        aux.setRaiz(arbol);
        return aux.altura();
    }
}
