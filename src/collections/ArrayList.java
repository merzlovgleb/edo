package collections;

import fileManagement.entity.FileEntity;

import java.util.Arrays;

/**
 * @fileEntities - поле в котором лежат элементы
 * @size - кол-во не пустых элементов в массиве fileEntities
 * @capacity - размер массива (то что указывается в new)
 */
public class ArrayList {
    private int size;
    private int capacity = 4;
    private FileEntity[] fileEntities;

    public ArrayList(int capacity) {
        this.capacity = capacity;
        fileEntities = new FileEntity[capacity];
    }

    public ArrayList() {
        fileEntities = new FileEntity[capacity];
    }

    public void add(FileEntity element) {
//        capacity = 100;
//        size = 101;

        if (size == capacity) {
            resize();
        }

        fileEntities[size] = element;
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
     * @see #fileEntities
     * @see #capacity
     */
    private void resize() {
        FileEntity[] newFileEntities = new FileEntity[capacity * 2];

        for (int i = 0; i < capacity; i++) {
            newFileEntities[i] = fileEntities[i];
        }

        capacity = capacity * 2;
        fileEntities = newFileEntities;
    }

    public void remove(FileEntity element) {
        for (int i = 0; i < size; i++) {
            if (fileEntities[i].equals(element)) {
                for (int j = i; j<size;j++) {
                    fileEntities[j] = fileEntities[j + 1];
                }
                size--;
                i++;
            }
        }
    }

    /**
     * Получает элемент по индексу
     *
     * @param index индекс, на котором находится наш элемент
     * @return элемент
     * @throws ArrayIndexOutOfBoundsException если индекс вне диапазона
     */
    public FileEntity get(int index) {
        if (index < 0 || index > capacity) {
            throw new ArrayIndexOutOfBoundsException("Ваш индекс находится вне диапазона");
        }

        return fileEntities[index];
    }

    @Override
    public String toString() {
        return "ArrayList{" +
                "size=" + size +
                ", capacity=" + capacity +
                ", fileEntities=" + Arrays.toString(fileEntities) +
                '}';
    }

    public int getByValue(FileEntity element) {
        for (int i = 0; i < size; i++) {
            if (fileEntities[i].equals(element)) {
                return i;
            }
        }

        throw new IllegalArgumentException("Такой элемент не существует в массиве");
    }

    public int getSize() {
        return size;
    }
}
