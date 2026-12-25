package com.arrayinterviewproblems;

import com.util.ArrayUtils;

import java.util.*;
import java.util.stream.Collectors;

public class PracticeSection {

    private static List<Integer> computePrefixSum(List<Integer> arr) {
        final List<Integer> prefixSum = new ArrayList<>();
        prefixSum.add(arr.get(0));
        for (int i = 1; i < arr.size(); i++) {
            prefixSum.add(arr.get(i) + prefixSum.get(i - 1));
        }
        return prefixSum;
    }

    public static void main(String[] args) {
        System.out.println(computePrefixSum(Arrays.asList(2, 4, 1, 5, 7, 9)));
        System.out.println(lengthOfSmallestMinMax(Arrays.asList( 1, 2, 3, 1, 3, 4, 6, 4, 6, 3 )));
        System.out.println(lengthOfSmallestMinMaxBruteForce(Arrays.asList( 1, 2, 3, 1, 3, 4, 6, 4, 6, 3 )));
        System.out.println();
        System.out.println(lengthOfSmallestMinMax(Arrays.asList( 8, 8, 8, 8, 8, 8 )));
        System.out.println(lengthOfSmallestMinMaxBruteForce(Arrays.asList( 8, 8, 8, 8, 8, 8 )));
        System.out.println();
        System.out.println(lengthOfSmallestMinMax(Arrays.asList( 2, 2, 6, 4, 5, 1, 5, 2, 6, 4, 1 )));
        System.out.println(lengthOfSmallestMinMaxBruteForce(Arrays.asList( 2, 2, 6, 4, 5, 1, 5, 2, 6, 4, 1 )));
        System.out.println("FIND MAXSUM OF SUBARRAY OF LENGTH K "+ computeMaxSumOfSubArrayOfLength(List.of( -3, 4, -2, 5, 3, -2, 8, 2, -1, 4 ), 5));
        System.out.println("MISSING NUMBER IN AP SERIES "+ findMissingNumberInArithmeticProgression(Arrays.asList(2, 4, 8, 10, 12, 14)));
        System.out.println("FIND THE MISSING NUMBER IN THE ARRAY "+ findMissingNumberInArithmeticProgression(Arrays.asList(3, 6, 9, 15, 18)));
        System.out.println("FIND THE MISSING NUMBER IN THE ARRAY "+ findMissingNumberInArithmeticProgression(Arrays.asList(3, 6, 9, 12, 15, 18, 21, 24)));
        System.out.println("IS NUMBER PERFECT NUMBER "+ isPerfectNumber(28));
        System.out.println("IS NUMBER PERFECT NUMBER "+ isPerfectNumber(100));
        System.out.println("MAX CONSECUTIVE ONES "+ maxNoOfConsecutiveOnes(Arrays.asList( 1, 1, 0, 1, 1, 1 )));
        System.out.println("MAX CONSECUTIVE ONES "+ maxNoOfConsecutiveOnes(Arrays.asList( 1, 1, 1, 1, 1, 0, 1, 1, 1 )));
        System.out.println("SUBARRAY EXISTS WITH SUM "+subArrayWithSumKExists(Arrays.asList(1, 10, 4, 0, 3, 5), 7));
        printSumOfAllSubArraysOfLength(Arrays.asList(1, 10, 4, 0, 3, 5), 3);
        System.out.println("MAX SUB-ARRAY SUM OF LENGTH K OPTIMIZED WITH SLIDING WINDOW TECHNIQUE " + maxSumOfSubArrayOfLength(List.of(3, -2, 4, -1, 2, 6), 3));
        System.out.println("MAX SUB-ARRAY SUM OF LENGTH K OPTIMIZED WITH SLIDING WINDOW TECHNIQUE " + maxSumOfSubArrayOfLengthAlternative(List.of(3, -2, 4, -1, 2, 6), 3));
        System.out.println("MAX SUB-ARRAY SUM OF LENGTH K OPTIMIZED WITH SLIDING WINDOW TECHNIQUE " + maximumSubarraySum(new int[]{ 3, -2, 4, -1, 2, 6 }, 3));
        System.out.println("NO OF SUBARRAYS WITH SIZE K AND SUM Q " + noOfSubarraysOfSizeKWithSum(List.of(1, 2, 3, 2, 3, 4), 2, 5));
        System.out.println("NO OF SUBARRAYS WITH SIZE K AND SUM Q " + noOfSubarraysOfSizeKWithSum(List.of(1, 2, 3, 2, 4, 5, 6), 2, 5));
        System.out.println("GET QUARTER FOR MONTH " + getQuarter("January"));
        System.out.println("GET QUARTER FOR MONTH " + getQuarter("April"));
        System.out.println("GET QUARTER FOR MONTH " + getQuarter("July"));
        System.out.println("INTERSECTION OF 2 ARRAYS "+ findIntersectionOfTwoArrays(new int[]{1, 2, 3, 4, 5}, new int[]{4, 5, 6, 7, 8}));
        System.out.println("INTERSECTION OF 2 ARRAYS "+ findIntersectionOfTwoArrays(new int[]{ 4, 5, 9 }, new int[]{ 4, 4, 8, 9, 9 }));
        System.out.println("MAX OF STOCKS "+findMaxOfProfit(new int[]{ 7, 1, 5, 3, 6, 4, 0, 2, 6, 10, 9 }));
        System.out.println("ROTATED ARRAY "+ Arrays.toString(rotateArray(new int[]{1, 2, 3, 4, 5, 6, 7, 8}, 1)));
        System.out.println("ROTATED ARRAY "+ Arrays.toString(rotateArray(new int[]{1, 2, 3, 4, 5, 6, 7, 8}, 2)));
        System.out.println("ARRAY INTERSECTION "+ Arrays.toString(intersection(new int[]{ 4, 4, 9, 5 }, new int[]{ 9, 4, 9, 8, 4 })));
        System.out.println("PRINT START AND END OF SUBARRAY OF LENGTH K ");
        printStartAndEndIndices(new int[]{ 3, 4, 2, -1, 6, 7, 8, 9, 3, 2, -1, 4 }, 3);
        System.out.println();
        printStartAndEndIndices(new int[]{ 3, 4, 2, -1, 6, 7, 8, 9, 3, 2, -1, 4 }, 6);
        System.out.println("FIRST NON REPEATED CHARACTER "+ firstNonRepeatedCharacter("werrwetss"));
        System.out.println("REVERSE SENTENCE WORD BY WORD "+ reverseSentenceWordByWord("I am a good boy"));
        System.out.println("REVERSE SENTENCE WORD BY WORD "+ reverseSentenceWordByWord("mailmen bring letters"));
        System.out.println("SECOND MAX OF ARRAY "+ ArrayUtils.findTheMaxAndSecondMaxOfAnArray(List.of(8, 8, 7, 6, 5)).getLeft());
        System.out.println("SUM OF N NATURAL NUMBERS "+ sum(3));
        System.out.println("IS PALINDROME "+ isPalindrome("MALAYALAM"));
        System.out.println("IS PALINDROME "+ isPalindrome("FEDERATION"));
        System.out.println("SUM OF DIGITS OF NUMBER "+ sumDigits(42689));
        System.out.println("THREE NUMBER SUM "+threeNumberSum(new int[]{ -8, -6, 1, 2, 3, 5, 6, 12 }, 0));
        System.out.println("LONGEST SUBSTRING WITH NON REPEATING CHARACTERS "+ longestSubstringWithNonRepeatingCharacters(
               "aebcabgeb@#gbkdb#"
        ));
       System.out.println("LARGEST AND SECOND LARGEST VALUES ");
       findLargestAndSecondLargest(new int[]{ 8, 8, 7, 6, 5 });
       System.out.println("MOVE ZEROS TO END "+ Arrays.toString(moveZerosToEnd(new int[]{ 3, 4, 0, 1, 0, 5 })));
       System.out.println("SUB ARRAYS WITH SUM K "+ subarraysWithSumK(new int[]{ 15, 2, 4, 8, 9, 5, 10, 23 }, 23));
       System.out.println("SORTED "+ Arrays.toString(sorted(new int[]{0, 1, 1, 0, 2, 0, 1, 1, 0, 0, 2})));
       System.out.println("SIZE OF ELEMENTS IN EACH SUBARRAY "+ buildMapWithSlidingWindow(new int[]{ 2, 4, 3, 8, 3, 9, 4, 9, 4, 10 }, 4));
    }


    private static Integer lengthOfLastWord(String s) {
        final String[] words = s.trim().split("\\s+");
        return words[words.length-1].length();
    }

    private static Integer lengthOfSmallestMinMax(List<Integer> arr) {
       Integer[] minMax = ArrayUtils.findMinAndMaxOfGivenArray(arr);
       int min = minMax[0];
       int max = minMax[1];
        if (min == max) {
            return 1;
        }
       int answer = Integer.MAX_VALUE;
       int minIndex = -1, maxIndex = -1;
       for (int i = arr.size()-1; i >= 0; i--) {
           if (arr.get(i) == min) {
               minIndex = i;
           }
           else if (arr.get(i) == max) {
               maxIndex = i;
           }
           if (minIndex != -1 && maxIndex != -1) {
               answer = Math.min(answer, Math.abs(maxIndex - minIndex) + 1);
           }
       }
       return answer;
    }

    private static Integer lengthOfSmallestMinMaxBruteForce(List<Integer> arr) {
        Integer[] minMax = ArrayUtils.findMinAndMaxOfGivenArray(arr);
        int min = minMax[0];
        int max = minMax[1];
        if (min == max) {
            return 1;
        }
        int answer = Integer.MAX_VALUE;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) == min) {
                for (int j = i+1; j < arr.size(); j++) {
                    if (arr.get(j) != max) {
                        continue;
                    }
                    answer = Math.min(answer, Math.abs(j - i) + 1);
                    break;
                }
            }
            else if (arr.get(i) == max) {
                for (int j = i+1; j < arr.size(); j++) {
                    if (arr.get(j) != min) {
                        continue;
                    }
                    answer = Math.min(answer, Math.abs(j - i) + 1);
                    break;
                }
            }
        }
        return answer;
    }

    private static Integer computeMaxSumOfSubArrayOfLength(final List<Integer> arr, final int K) {
        int maxSum = Integer.MIN_VALUE;
        final List<Integer> prefixSum = computePrefixSum(arr);
        int N = arr.size();
        for (int i = 0; i <= N - K; i++) {
            int j = K + i -1;
            int sum = i == 0 ? prefixSum.get(j) : prefixSum.get(j) - prefixSum.get(i - 1);
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }

    private static Integer findMissingNumberInArithmeticProgression(List<Integer> arr) {
        int minDifference = Integer.MAX_VALUE;
        for (int i = 1; i < arr.size(); i++) {
            minDifference = Math.min(minDifference, Math.abs(arr.get(i) - arr.get(i - 1)));
        }
        int first = arr.get(0);
        for (int i = 1; i < arr.size(); i++) {
            int expected = first + (i*minDifference);
            if (expected != arr.get(i)) {
                return expected;
            }
        }
        return -1;
    }

    private static boolean isPerfectNumber(int N) {
        int sum = 1;
        for (int i = 2; i*i < N; i++) {
            if (N % i == 0) {
                sum += i;
                if (i != N / i) {
                    sum += N / i;
                }
            }
        }
        return sum == N;
    }

    private static Integer maxNoOfConsecutiveOnes(List<Integer> arr) {
        int maxNoOfConsecutiveOnes = Integer.MIN_VALUE, currentOneCount = 0;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i) == 0) {
                maxNoOfConsecutiveOnes = Math.max(maxNoOfConsecutiveOnes, currentOneCount);
                currentOneCount = 0;
            } else {
                currentOneCount++;
            }
        }
        maxNoOfConsecutiveOnes = Math.max(maxNoOfConsecutiveOnes, currentOneCount);
        return maxNoOfConsecutiveOnes;
    }

    private static boolean subArrayWithSumKExists(final List<Integer> arr, final int K) {
        int i = 0, j = 0, sum = arr.get(i);
        while (j < arr.size()) {
            if (sum < K) {
                j++;
                sum += arr.get(j);
            } else if (sum > K) {
                sum = sum - arr.get(i);
                i++;
            } else {
                System.out.println("i and j is " + i + " and sum is " + j);
                return true;
            }
        }
        return false;
    }

    private static void printSumOfAllSubArraysOfLength(final List<Integer> arr, int K) {
        final List<Integer> prefixSum = computePrefixSum(arr);
        int N = arr.size();
        for (int i =0; i <= N - K; i++) {
            int j = K + i - 1;
            int sum = i == 0 ? prefixSum.get(j) : prefixSum.get(j) - prefixSum.get(i - 1);
            System.out.println("SUM FOR SUBARRAY OF SIZE "+ K +" FOR START AND END INDICES i and j "+ i + "  "+ j +" and sum is " + sum);
        }
    }

    private static List<Integer> getPrefixSumArray(final List<Integer> arr) {
        final List<Integer> prefixSum = new ArrayList<>();
        prefixSum.add(arr.get(0));
        for (int i = 1; i < arr.size(); i++) {
            prefixSum.add(arr.get(i) + prefixSum.get(i - 1));
        }
        return prefixSum;
    }

    private static Integer maxSumOfSubArrayOfLength(final List<Integer> arr, int K) {
        int maxSum = Integer.MIN_VALUE, sum = 0, N = arr.size();
        for (int i = 0; i < K; i++) {
            sum += arr.get(i);
        }
        maxSum = sum;
        for (int i = 1; i <= N - K; i++) {
            int j = K + i - 1;
            sum = sum + arr.get(j) - arr.get(i-1);
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }

    private static Integer maxSumOfSubArrayOfLengthAlternative(final List<Integer> arr, int K) {
        int maxSum = Integer.MIN_VALUE, sum = 0, N = arr.size();
        int end;
        int start = 0;
        for (end = 0; end < K; end++) {
            sum += arr.get(end);
        }
        while (end <  N) {
            sum = sum + arr.get(end) - arr.get(start);
            end++;
            start++;
            maxSum = Math.max(maxSum, sum);
        }
        maxSum = sum;
        return maxSum;
    }

    private static Integer noOfSubarraysOfSizeKWithSum(final List<Integer> arr, final int K, final int Q) {
        int count = 0, sum = 0, N = arr.size();
        for (int i = 0; i < K; i++) {
            sum += arr.get(i);
            if (sum == Q) {
                count++;
            }
        }
        for (int i = 1; i <=N-K; i++) {
            int j = K + i - 1;
            sum = sum + arr.get(j) - arr.get(i-1);
            if (sum == Q) {
                count++;
            }
        }
        return count;
    }

    private static long maximumSubarraySum(int[] nums, int k) {
        int st = 0, end = 0, N = nums.length, maxSum = Integer.MIN_VALUE, sum = 0;
        while (end < k) {
            sum = sum + nums[end];
            end++;
        }
        maxSum = sum;
        while (end < N) {
            sum = sum + nums[end];
            sum = sum - nums[st];
            maxSum = Math.max(maxSum, sum);
            st++;
            end++;
        }
        return maxSum;
    }

    private static String getQuarter(final String month) {
        return switch (month) {
            case "January", "February", "March" -> "Q1";
            case "April", "May", "June" -> "Q2";
            case "July", "August", "September" -> "Q3";
            case "October", "November", "December" -> "Q4";
            default -> {
                yield "Bad Response";
            }
        };
    }

    private static Set<Integer> findIntersectionOfTwoArrays(final int[] arr1, final int[] arr2) {
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        Set<Integer> intersection = new HashSet<>();
        int i = 0, j = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] == arr2[j]) {
                intersection.add(arr1[i]);
                i++;
                j++;
            } else if (arr1[i] < arr2[j]) {
                i++;
            } else {
                j++;
            }
        }
        return intersection;
    }

    private static  Integer findMaxOfProfit(final int[] arr) {
        int min = Integer.MAX_VALUE, ans = 0;
        for (int i: arr) {
            if (i < min) {
                min = i;
            }
            ans = Math.max(ans, i - min);
        }
        return ans;
    }

    private static int[] rotateArray(final int[] arr, int K) {
        int N = arr.length - 1;
        ArrayUtils.reversePartOfArray(arr, 0, N-1);
        ArrayUtils.reversePartOfArray(arr, 0, N-K-1);
        ArrayUtils.reversePartOfArray(arr, N-K, N-1);
        return arr;
    }

    private static int[] intersection(final int[] arr1, final int[] arr2) {
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        final List<Integer> intersection = new ArrayList<>();;
        int i = 0, j = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] == arr2[j]) {
                intersection.add(arr1[i]);
                i++;
                j++;
            } else if (arr1[i] < arr2[j]) {
                i++;
            } else {
                j++;
            }
        }
        return intersection.stream().mapToInt(Integer::intValue).toArray();

    }

   private int maxSumSubArray(final int[] arr, final int K) {
        int st = 0, end = 0, N = arr.length, maxSum = Integer.MIN_VALUE, sum = 0;
        while (end < K) {
            sum += arr[end];
            end++;
        }
        maxSum = sum;
        while (end < N) {
            sum = sum + arr[end] - arr[st];
            maxSum = Math.max(maxSum, sum);
            st++;
            end++;
        }
        return maxSum;
   }

   private int findMaxColumnSumOfMatrix(final int[][] arr) {
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
   }

    /**
     * Find length of max consecutive ones with max one swap allowed between
     * a 0 and 1
     * @param arr
     * @return
     */
   private int lengthOfMaxConsecutiveOnes(final int[] arr) {
        int maxCount = Integer.MIN_VALUE, st = 0, end = 0, count = 0;
        while (end < arr.length) {
            if (arr[end] == 0) {
                count++;
            }
            while (count >= 2) {
                if (arr[st] == 0) {
                    count--;
                }
                st++;
            }
            maxCount = Math.max(maxCount, end-st+1);
            end++;
        }
        return maxCount;
   }

   private static void printStartAndEndIndices(final int[] arr, final int K) {
       int st = 0, end = K-1;
       while (end < arr.length) {
           System.out.println("START AND END INDICES "+st +" "+ end);
           st++;
           end++;
       }
   }

   private static Character firstNonRepeatedCharacter(final String input) {
        Map<Character, Integer> frequencyMap = new LinkedHashMap<>();
        for (char c: input.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry: frequencyMap.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
   }

   private static Map<Character, Integer> getFrequencyMap(final String str) {
       return str.chars().mapToObj(c -> (char) c).collect(Collectors.toMap(c -> c,
               c -> 1, Integer::sum));
   }

   private static String reverseSentenceWordByWord(String input) {
       input = ArrayUtils.reversePartOfString(input, 0, input.length()-1);
       int st = 0, end = 0;
       while (end < input.length()) {
           while (input.charAt(end) != ' ') {
               end++;
               if (end == input.length()) {
                   break;
               }
           }
           input = ArrayUtils.reversePartOfString(input, st, end-1);
           st = end + 1;
           end = st;
       }
       return input;
   }

   private static int sum(int N) {
       if (N == 1) {
           return 1;
       }
       return N + sum(N-1);
   }

   private static boolean isPalindrome(String N) {
       return isPalindromeHelper(N, 0 , N.length()-1);
   }

   private static boolean isPalindromeHelper(final String N, final int i, final int j) {
       if (i >= j) {
           return true;
       }
       if (N.charAt(i) != N.charAt(j)) {
           return false;
        }
       return isPalindromeHelper(N, i+1, j-1);
   }

   private static int sumDigits(int N) {
       if (N < 10) {
           return N;
       }
       return N % 10 + sumDigits(N/10);
   }

    private static List<Integer[]> threeNumberSum(int[] array, int targetSum) {
        Arrays.sort(array);
        final List<Integer[]> result = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            int current = array[i];
            int j = i+1, k = array.length-1;
            while (j <= k) {
                int difference = targetSum - current;
                int currentSum = array[j] + array[k];
                if (currentSum == difference) {
                    result.add(new Integer[]{ current, array[j], array[k] });
                    j++;
                    k--;
                } else if (currentSum > difference) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return result ;
    }

    private static int longestSubstringWithNonRepeatingCharacters(String s) {
        int st = 0, end = 0, result = 0;
        final Map<Character, Integer> characterMap = new HashMap<>();
        while (end < s.length()) {
            char current = s.charAt(end);
            if (characterMap.containsKey(current)) {
                int index = characterMap.get(current);
                if (index >= st) {
                    st = index + 1;
                }
            }
            characterMap.put(current, end);
            result = Math.max(result, end - st + 1);
            end++;
        }
        return result;
    }

    private static void findLargestAndSecondLargest(int[] arr) {
       int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;
       for (Integer current: arr) {
           if (current > largest) {
               secondLargest = largest;
               largest = current;
           } else if (current > secondLargest && current < largest) {
               secondLargest = current;
           }
       }
       System.out.println("LARGEST AND SECOND LARGEST IS "+ secondLargest +" "+largest);
    }

    private static int[] moveZerosToEnd(int[] nums){
        int j = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                j = i;
                break;
            }
        }

        if (j == -1) {
            return nums;
        }

        for (int k = j+1; k < nums.length; k++) {
            if (nums[k] != 0) {
                int temp = nums[j];
                nums[j] = nums[k];
                nums[k] = temp;
                j++;
            }
        }
       return nums;
    }

    private static int subarraysWithSumK(int[] arr, int k) {
       int st = 0, end = 0, sum = 0, count = 0;
       while (end < arr.length) {
           sum += arr[end];
           while (sum > k && st < end) {
               sum = sum - arr[st];
               st++;
           }
           if (sum == k) {
               count++;
           }
           end++;
       }
       return count;
    }

    /**
     * SORT AN INITIAL ARRAY OF 0s, 1s and 2s by grouping them together without using
     * any sort library
     * @param input
     * @return
     */
    private static int[] sorted(int[] input) {
       final int[] countArray = new int[3];
       final int[] sortedArray = new int[input.length];
       for (int i = 0; i < input.length; i++) {
           countArray[input[i]]++;
       }
       int k = 0;
       for (int i = 0; i < countArray.length; i++) {
           int c= 0;
           while (c < countArray[i]) {
               sortedArray[k]=i;
               c++;
               k++;
           }
       }
       return sortedArray;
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
