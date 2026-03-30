package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Profiler profiler = new Profiler();
        Profiler profiler2 = new Profiler();

        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5,2,1,3,1,2,6,9,4,2,6,7,3,4));
        profiler.setData(input);
        profiler.setLib(new SelectionSort());
        profiler.runLib();
        profiler.showResult();

        ArrayList<Integer> input2 = new ArrayList<>(Arrays.asList(5,2,1,3,1,2,6,9,4,2,6,7,3,4));
        profiler2.setData(input2);
        profiler2.setLib(new BubbleSort());
        profiler2.runLib();
        profiler2.showResult();

    }
}