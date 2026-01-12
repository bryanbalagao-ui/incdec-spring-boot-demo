package com.example.demo.arraytask2;

public class ArrayFinder {

    // I check first if the main and sub arrays are null then compare them if there's a same number within the arrays.
    // returning the first matching index or -1 if no match is found. I used junit for testing.
    public static int findSubArray(int[] main, int[] sub) {
        if (main == null || sub == null || sub.length == 0 || sub.length > main.length) {
            return -1;
        }

        for (int i = 0; i <= main.length - sub.length; i++) {
            boolean match = true;

            for (int j = 0; j < sub.length; j++) {
                if (main[i + j] != sub[j]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return i;
            }
        }

        return -1;
    }
}
