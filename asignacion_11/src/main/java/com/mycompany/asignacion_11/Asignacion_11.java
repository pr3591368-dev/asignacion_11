package com.mycompany.asignacion_11;

import implementaciones.BinaryTree;
import implementaciones.Familiar;

public class Asignacion_11 {
    public static void main(String[] args) {
        Familiar sobrino = new Familiar("Sobrina samara", 2, "Ninguna", false, "Navojoa");
        BinaryTree<Familiar> arbolSobrino = new BinaryTree<>(sobrino);

        Familiar yo = new Familiar("Gladys", 19, "Estudiante", false, "Navojoa");
        BinaryTree<Familiar> arbolYo = new BinaryTree<>(yo);

        Familiar hermano1 = new Familiar("Fernanda", 18, "ama de casa", false, "Navojoa");
        BinaryTree<Familiar> arbolHermano1 = new BinaryTree<>(hermano1, arbolSobrino, arbolYo);

        Familiar hermano2 = new Familiar("Yoali", 9, "estudiante", false, "Navojoa");
        BinaryTree<Familiar> arbolHermano2 = new BinaryTree<>(hermano2, null, arbolHermano1);

        Familiar papa = new Familiar("papa", 48, "maestro", false, "Navojoa");
        BinaryTree<Familiar> arbolPapa = new BinaryTree<>(papa);

        Familiar mama = new Familiar("Mama", 44, "trabajadora", false, "Navojoa");
        BinaryTree<Familiar> arbolMama = new BinaryTree<>(mama, arbolHermano2, arbolPapa);

        Familiar abuela = new Familiar("Abuela teresa ", 74, "sin ocupacion", false, "Navojoa");
        BinaryTree<Familiar> arbolGenealogico = new BinaryTree<>(abuela, arbolMama, null);

        System.out.println("Raiz: " + arbolGenealogico.getRootData());
        System.out.println("Total de nodos: " + arbolGenealogico.getNumberNodes());
        System.out.println("Altura: " + arbolGenealogico.getHeight());

        System.out.println("\nPREORDEN:" + arbolGenealogico.toStringPreOrder());
        System.out.println("\nPOSTORDEN:" + arbolGenealogico.toStringPostOrder());
    }
}