package implementaciones;

import interfaces.ITreeIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BinaryTree<T> extends BinaryTreeComun<T> implements ITreeIterator<T> {

    public BinaryTree() {
        raiz = null;
    }

    public BinaryTree(T datoRaiz) {
        raiz = new NodoArbolBinario<>(datoRaiz);
    }

    public BinaryTree(T datoRaiz, BinaryTree<T> arbolIzq, BinaryTree<T> arbolDer) {
        setTree(datoRaiz, arbolIzq, arbolDer);
    }

    private void setTree(T datoRaiz, BinaryTree<T> arbolIzq, BinaryTree<T> arbolDer) {
        raiz = new NodoArbolBinario<>(datoRaiz);
        if ((arbolIzq != null) && !arbolIzq.empty()) {
            raiz.hijoIzq = copy(arbolIzq.raiz);
        }
        if ((arbolDer != null) && !arbolDer.empty()) {
            raiz.hijoDer = copy(arbolDer.raiz);
        }
    }

    private NodoArbolBinario<T> copy(NodoArbolBinario<T> nodo) {
        NodoArbolBinario<T> nuevoNodo = new NodoArbolBinario<>(nodo.dato);
        if (nodo.hijoIzq != null) {
            nuevoNodo.hijoIzq = copy(nodo.hijoIzq);
        }
        if (nodo.hijoDer != null) {
            nuevoNodo.hijoDer = copy(nodo.hijoDer);
        }
        return nuevoNodo;
    }

    private class InorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> pilaNodos;
        private NodoArbolBinario<T> nodoActual;

        public InorderIterator() {
            pilaNodos = new Stack<>();
            nodoActual = raiz;
            pushSubArbolIzquierdo(nodoActual);
        }

        private void pushSubArbolIzquierdo(NodoArbolBinario<T> nodo) {
            while (nodo != null) {
                pilaNodos.push(nodo);
                nodo = nodo.hijoIzq;
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaNodos.empty();
        }

        @Override
        public T next() {
            if (!pilaNodos.empty()) {
                NodoArbolBinario<T> nodoSig = pilaNodos.pop();
                pushSubArbolIzquierdo(nodoSig.hijoDer);
                return nodoSig.dato;
            } else {
                throw new NoSuchElementException();
            }
        }
    }

    private class PreorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> pilaNodos;

        public PreorderIterator() {
            pilaNodos = new Stack<>();
            if (raiz != null) {
                pilaNodos.push(raiz);
            }
        }

        @Override
        public boolean hasNext() {
            return !pilaNodos.empty();
        }

        @Override
        public T next() {
            if (!pilaNodos.empty()) {
                NodoArbolBinario<T> nodoSig = pilaNodos.pop();
                if (nodoSig.hijoDer != null) {
                    pilaNodos.push(nodoSig.hijoDer);
                }
                if (nodoSig.hijoIzq != null) {
                    pilaNodos.push(nodoSig.hijoIzq);
                }
                return nodoSig.dato;
            } else {
                throw new NoSuchElementException();
            }
        }
    }

    private class PostorderIterator implements Iterator<T> {
        private Stack<NodoArbolBinario<T>> pila1;
        private Stack<NodoArbolBinario<T>> pila2;

        public PostorderIterator() {
            pila1 = new Stack<>();
            pila2 = new Stack<>();
            if (raiz != null) {
                pila1.push(raiz);
                while (!pila1.empty()) {
                    NodoArbolBinario<T> temp = pila1.pop();
                    pila2.push(temp);
                    if (temp.hijoIzq != null) {
                        pila1.push(temp.hijoIzq);
                    }
                    if (temp.hijoDer != null) {
                        pila1.push(temp.hijoDer);
                    }
                }
            }
        }

        @Override
        public boolean hasNext() {
            return !pila2.empty();
        }

        @Override
        public T next() {
            if (!pila2.empty()) {
                return pila2.pop().dato;
            } else {
                throw new NoSuchElementException();
            }
        }
    }

    @Override
    public Iterator<T> getInorderIterator() {
        return new InorderIterator();
    }

    @Override
    public Iterator<T> getPreorderIterator() {
        return new PreorderIterator();
    }

    @Override
    public Iterator<T> getPostorderIterator() {
        return new PostorderIterator();
    }

    public String toStringPreOrder() {
        Iterator<T> iter = getPreorderIterator();
        String s = "";
        while (iter.hasNext()) {
            s += "\n - " + iter.next();
        }
        return s;
    }

    public String toStringPostOrder() {
        Iterator<T> iter = getPostorderIterator();
        String s = "";
        while (iter.hasNext()) {
            s += "\n - " + iter.next();
        }
        return s;
    }
}