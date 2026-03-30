package org.example;

import java.util.ArrayList;

public class Profiler {
    ArrayList<Integer> arrayList;
    SortServiceLib sortServiceLib;
    public void setData(ArrayList<Integer> arr){
        arrayList = arr;
    }

    public void setLib(SortServiceLib slib){
        sortServiceLib = slib;
    }

    public void runLib(){
        sortServiceLib.sort(arrayList);
    }

    public void showResult(){
        System.out.println("정렬 결과: " + arrayList);
        System.out.println("swap 횟수: "+ sortServiceLib.getChangeCnt() +"회");
    }
}
