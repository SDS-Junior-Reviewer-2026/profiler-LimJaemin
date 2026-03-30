package org.example;

import java.util.ArrayList;

public class BubbleSort implements SortServiceLib{
    private int changeCnt = 0;

    private void swap(ArrayList<Integer> a, int i, int j) {
        int temp = a.get(i);
        a.set(i, a.get(j));
        a.set(j, temp);
    }

    @Override
    public void sort(ArrayList<Integer> arr) {
        int size = arr.size();
        for(int i = 1; i < size; i++) {
            for (int j = 0; j < size - i; j++) {
                if (arr.get(j) > arr.get(j + 1)) {
                    swap(arr, j, j + 1);
                    changeCnt++;
                }
            }
        }
    }

    @Override
    public int getChangeCnt() { return changeCnt; }
}
