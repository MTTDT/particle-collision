package edu.ktu.ds.lab3.utils;

import java.util.LinkedList;

public class MyPriorityQueue<E extends Time & Comparable<E>> {
    private LinkedList<E> priorityQueue= new LinkedList<>();
    private int size;
    public void offer(E e) {
        if (e.getTime() != Double.POSITIVE_INFINITY) {
            if (priorityQueue.isEmpty()) {
                priorityQueue.add(e);
                size++;
                return;
            }
            int i = 0;
            for (; i < priorityQueue.size(); i++) {
                if (e.compareTo(priorityQueue.get(i)) < 0) {
                    break;
                }
            }
            priorityQueue.add(i, e);
            size++;
        }
    }
    public E poll(){
        if(!priorityQueue.isEmpty()) {
            E e = priorityQueue.getFirst();
            priorityQueue.removeFirst();
            size--;
            return e;
        }
        return null;
    }
    public E peek() {
        if (!priorityQueue.isEmpty()) {
            return priorityQueue.getFirst();
        }
        return null;
    }
    public int size(){return size;}
}
