package com.util;


import com.introtoproblemsolving.Pair;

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

    public static int getBestPossibleCandidateForMajorityElement(int[] input) {
        int bestPossibleCandidateForMajorityElement = -1;
        int count = 0;
        // FOR LOOP TO FIND BEST POSSIBLE CANDIDATE FOR MAJORITY ELEMENT
        for (int i = 0; i < input.length; i++) {
            if (count == 0) {
                bestPossibleCandidateForMajorityElement = input[i];
                count = 1;
            } else if (input[i] == bestPossibleCandidateForMajorityElement) {
                count++;
            } else {
                count--;
            }
        }
        return bestPossibleCandidateForMajorityElement;
    }

    public static Pair<Integer, Integer> getBestPossibleCandidatesForMajorityElement(int[] input) {
        int bestPossibleCandidateOneForMajorityElement = -1, bestPossibleCandidateTwoForMajorityElement = -1;
        int bestPossibleCandidateOneCountForMajorityElement = 0; int bestPossibleCandidateTwoCountForMajorityElement = 0;
        // FOR LOOP TO FIND BEST POSSIBLE CANDIDATE FOR MAJORITY ELEMENT
        for (int i = 0; i < input.length; i++) {
            if (bestPossibleCandidateOneCountForMajorityElement == 0) {
                bestPossibleCandidateOneForMajorityElement = input[i];
                bestPossibleCandidateOneCountForMajorityElement = 1;
            } else if (bestPossibleCandidateTwoCountForMajorityElement == 0) {
                bestPossibleCandidateTwoForMajorityElement = input[i];
                bestPossibleCandidateTwoCountForMajorityElement = 1;
            } else if (input[i] == bestPossibleCandidateOneForMajorityElement) {
                bestPossibleCandidateOneCountForMajorityElement++;
            } else if (input[i] == bestPossibleCandidateTwoForMajorityElement) {
                bestPossibleCandidateTwoCountForMajorityElement++;
            } else {
                bestPossibleCandidateOneCountForMajorityElement--;
                bestPossibleCandidateTwoCountForMajorityElement--;
            }
        }
        return new Pair<>(bestPossibleCandidateOneForMajorityElement, bestPossibleCandidateTwoForMajorityElement);
    }
}
