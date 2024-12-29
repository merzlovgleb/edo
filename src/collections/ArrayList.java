package collections;

import fileManagement.entity.FileEntity;

import java.io.Serializable;
import java.util.Arrays;

/**
 * ЕСЛИ ЧТО ТЕМА НАЗЫВАЕТСЯ МОЧААААА. КЭТПЧУИН МОЧА.
 *
 * @fileEntities - поле в котором лежат элементы
 * @size - кол-во не пустых элементов в массиве fileEntities
 * @capacity - размер массива (то что указывается в new)
 */
public class ArrayList<T> implements Serializable {
    private int size;
    private int capacity = 4;
    private T[] elements;

    private static final long serialVersionUID = 13434343L;


    public ArrayList(int capacity) {
        this.capacity = capacity;
        elements = (T[]) new Object[capacity];
    }

    public ArrayList() {
        elements = (T[]) new Object[capacity];
    }

    public void add(T element) {
//        capacity = 100;
//        size = 101;

        if (size == capacity) {
            resize();
        }

        elements[size] = element;
        size++;
    }

    /**
     * Изменяет размер внутреннего массива для возможности хранения большего количества элементов.
     * <p>
     * Этот метод выполняет следующие шаги:
     * <ol>
     *     <li>Создает новый массив с capacity * 2.</li>
     *     <li>Копирует все элементы из старого массива в новый массив.</li>
     *     <li>Обновляет поле {@code capacity} класса, чтобы отразить новую емкость.</li>
     *     <li>Присваивает новый массив полю {@code fileEntities}.</li>
     * </ol>
     * </p>
     *
     * @see #elements
     * @see #capacity
     */
    private void resize() {
        var newFileEntities = (T[]) new Object[capacity * 2];

        for (int i = 0; i < capacity; i++) {
            newFileEntities[i] = elements[i];
        }

        capacity = capacity * 2;
        elements = newFileEntities;
    }

    public void remove(T element) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(element)) {
                for (int j = i; j < size; j++) {
                    elements[j] = elements[j + 1];
                }
                size--;
                i++;
            }
        }
    }

    public <CustomType> boolean getType(CustomType obj) {
        String a = "hello";
        // a.getClass().getName(); -> String
        System.out.println(obj.getClass().getName());
        System.out.println(obj.getClass());
        return obj.getClass() == this.getClass();
    }

    /**
     * Получает элемент по индексу
     *
     * @param index индекс, на котором находится наш элемент
     * @return элемент
     * @throws ArrayIndexOutOfBoundsException если индекс вне диапазона
     */
    public T get(int index) {
        if (index < 0 || index > capacity) {
            throw new ArrayIndexOutOfBoundsException("Ваш индекс находится вне диапазона");
        }

        return elements[index];
    }

    @Override
    public String toString() {
        return "ArrayList{" +
                "size=" + size +
                ", capacity=" + capacity +
                ", fileEntities=" + Arrays.toString(elements) +
                '}';
    }

    public int getByValue(T element) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(element)) {
                return i;
            }
        }

        throw new IllegalArgumentException("Такой элемент не существует в массиве");
    }

    public int getSize() {
        return size;
    }
}
