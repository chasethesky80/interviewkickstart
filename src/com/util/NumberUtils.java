package com.util;

public class NumberUtils {

    public static void main(String[] args) {
        System.out.println("CHECK FOR PERFECT SQUARE "+checkPerfectSquare(36));
        System.out.println("CHECK FOR PERFECT SQUARE "+checkPerfectSquare(37));
        System.out.println("CHECK FOR PERFECT SQUARE "+checkPerfectSquare(16));
        System.out.println("CHECK FOR PERFECT SQUARE "+checkPerfectSquare(25));
    }
    public static boolean checkPerfectSquare(int N) {
        int left = 1, right = N;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid * mid == N) {
                return true;
            } else if (mid * mid < N) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }

    // TODO: NEED TO IMPLEMENT THIS LOGIC FROM THE FIRST INTRO TO PROBLEM SOLVING CLASS VIDEO
    public static int numberOfFactors(int a) {
        return 0;
    }
}
