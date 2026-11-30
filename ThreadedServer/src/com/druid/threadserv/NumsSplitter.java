package com.druid.threadserv;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class NumsSplitter {
    private String fileName;
    private int numSplits;
    private String delimeter = " ";
    public String[] splitStrings;

    public NumsSplitter(String fileName, int numSplits) throws FileNotFoundException {
        this.fileName = fileName;
        this.numSplits = numSplits;
        String[] splitLine = readFileToArray();
        this.splitStrings = splitArrayByNumSplits(splitLine);
    }

    public String[] readFileToArray() throws FileNotFoundException {
        File readFile = new File(this.fileName);
        Scanner fileInput = new Scanner(readFile);

        // We are only reading the first line of the file, so
        // make sure the file only contains a singular line
        String line = fileInput.nextLine();
        String[] splitLine = line.split(":");

        fileInput.close();
        return splitLine;
    }

    private String[] splitArrayByNumSplits(String[] arrayToSplit) {
        int listLength = arrayToSplit.length;
        int lenPerEntry = listLength / this.numSplits;
        int leftOverLenPerEntry = listLength % this.numSplits;
        String[] splitStrings = new String[this.numSplits];
        int k = 0;
        for (int i = 0; i < this.numSplits; i++) {
            splitStrings[i] = sliceListToString(arrayToSplit, k, k + lenPerEntry);
            k = k + lenPerEntry;
        }
        System.out.println(k);

        for (int i = 0; i < leftOverLenPerEntry; i++) {
            splitStrings[splitStrings.length - 1] += arrayToSplit[k] + this.delimeter;
            k = k + 1;
        }

        printDebugStringAry(splitStrings);

        return splitStrings;
    }

    private String sliceListToString(String[] list, int startIDX, int endIDX) {
        String builtStr = "";
        for (int i = startIDX; i < endIDX; i++) {
            builtStr += list[i] + this.delimeter;
        }
        return builtStr;
    }

    public static void printDebugStringAry(String[] ary) {
        for (String i : ary) {
            System.out.println(i);
        }
    }
}
