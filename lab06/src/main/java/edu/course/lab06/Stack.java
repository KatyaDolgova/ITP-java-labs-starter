package edu.course.lab06;

import java.util.ArrayList;

public final class Stack<T> {
    private final ArrayList<T> elements = new ArrayList<>();

    public void push(T value) {
        if (value == null) {
            throw new NullPointerException("Элемент стека обязателен");
        }

        elements.add(value);
    }

    public T pop() {
        return elements.removeLast();
    }

    public T peek() {
        return elements.getLast();
    }

    public int size() {
        return elements.size();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }
}
