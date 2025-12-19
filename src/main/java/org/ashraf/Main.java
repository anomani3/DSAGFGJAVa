package org.ashraf;


import org.ashraf.array.ArrayShortWithoutUsingInbuiltMethods;
import org.ashraf.array.CommonElementsInTwoArrays;
import org.ashraf.mathematics.CountDigit;
import org.ashraf.mathematics.Palendrome;

import java.util.Set;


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

        System.out.println("\n------------------");

        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {4, 5, 6, 7, 8};

        // ✅ Correct way
        Set<Integer> commonElements =
                CommonElementsInTwoArrays.findCommmonElements(array1, array2);

        System.out.println("Common elements:");
        System.out.println(commonElements);

        System.out.println("+++++++++++++++++CoutnDigits++++++++++++++++++++");
        CountDigit c=new CountDigit();
        System.out.println(c.countDigit(123456));

        System.out.println("+++++++++++Palendrome+++++++++++++++");

        Palendrome p=new Palendrome();
        System.out.println(p.isPal(129));
        p.isPal2(919);
    }


    }