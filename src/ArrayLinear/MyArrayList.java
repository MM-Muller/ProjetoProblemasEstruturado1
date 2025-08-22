package ArrayLinear;

public class MyArrayList<T> {
    private Object[] data; // array interno (tem que ser Object por causa dos Generics)
    private int size;      // quantidade de elementos armazenados

    public MyArrayList() {
        data = new Object[10]; // capacidade inicial
        size = 0;
    }

    // adiciona no final
    public void add(T value) {
        if (size == data.length) {
            grow();
        }
        data[size] = value;
        size++;
    }

    // pega elemento pelo índice
    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index);
        }
        return (T) data[index];
    }

    // remove elemento pelo índice
    public void remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index);
        }
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
    }

    // retorna quantidade de elementos
    public int size() {
        return size;
    }

    // dobra o tamanho do array interno
    private void grow() {
        Object[] newData = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }
}
