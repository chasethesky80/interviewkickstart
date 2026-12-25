package com.introtoarrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindNoOfDistinctElementsInWindowSizeK {

    public static void main(String[] args) {
        System.out.println("NUMBER OF DISTINCT ELEMENTS IN WINDOW SIZE K "+ buildMapWithSlidingWindow(new int[]{ 2, 4, 3, 8, 3, 9, 4, 9, 4, 10 }, 4));
    }

    private static List<Integer> buildMapWithSlidingWindow(int[] arr, int K) {
        final List<Integer> result = new ArrayList<>();
        final Map<Integer, Integer> map = new HashMap<>();
        int st = 0, end = 0;
        while (end < K) {
            map.put(arr[end], map.getOrDefault(arr[end], 0) + 1);
            end++;
        }
        result.add(map.size());
        while (end < arr.length) {
            map.put(arr[st], map.get(arr[st]) - 1);;
            map.put(arr[end], map.getOrDefault(arr[end], 0) + 1);
            if (map.get(arr[st]) == 0) {
                map.remove(arr[st]);
            }
            st++;
            end++;
            result.add(map.size());
        }
        return result;
    }
}
