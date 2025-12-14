package org.ashraf;


import org.ashraf.array.ArrayShortWithoutUsingInbuiltMethods;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayShortWithoutUsingInbuiltMethods arraySort=new ArrayShortWithoutUsingInbuiltMethods();
        int array[]={5,2,9,1,6};
        arraySort.selectionSort(array);
        System.out.println("Sorted Array");

        for (int num:array){
            System.out.println(num+" ");
        }


        }
    }