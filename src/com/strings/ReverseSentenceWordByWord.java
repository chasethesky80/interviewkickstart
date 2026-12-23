package com.strings;

import com.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

//GIVEN A CHARACTER ARRAY STORING A SENTENCE REVERSE IT WORD BY WORD
// CONSTRAINTS:
// 1) NO EXTRA SPACE CAN BE USED
// 2) EVERY WORD SEPARATED BY SINGLE SPACE
// 3) NO INBUILT METHOD CAN BE USED
// EG: INPUT: "here is a boy"
// OUTPUT: "boy a is here"
public class ReverseSentenceWordByWord {

    public static void main(String[] args) {
        System.out.println("REVERSE SENTENCE WORD BY WORD " + reverseSentenceWordByWord("  here is  a boy"));
        System.out.println("REVERSE SENTENCE WORD BY WORD " + reverseSentenceWordByWordUsingExtraSpace("  here is a  boy"));
        System.out.println("REVERSE SENTENCE WORD BY WORD " + reverseSentenceWordByWord("MAILMEN BRING LETTERS"));
        System.out.println("REVERSE SENTENCE WORD BY WORD " + reverseSentenceWordByWordUsingExtraSpace(" MAILMEN BRING  LETTERS  "));
    }

    // 2 STEP APPROACH:
    //2-A) REVERSE THE ENTIRE STRING
    //2-B) REVERSE EACH WORD OF SENTENCE THAT ARE SEPARATED BY SPACE
    private static String reverseSentenceWordByWord(String input) {
        input = StringUtils.reversePartOfString(input, 0, input.length() - 1);
        int left = 0, right = 0;
        while (right < input.length()) {
            while (input.charAt(right) != ' ') {
                right++;
                if (right >= input.length()) {
                    break;
                }
            }
            input = StringUtils.reversePartOfString(input, left, right - 1);
            left = right + 1;
            right = left;
        }
        return input;
    }

    private static String reverseSentenceWordByWordUsingExtraSpace(String s) {
        int left = 0, right = 0;
        final List<String> temp = new ArrayList<>();
        while (right < s.length()) {
            while (left < s.length() && s.charAt(left) == ' ') {
                left++;
            }
            if (left >= s.length()) {
                break;
            }
            right = left;
            while (right < s.length() && s.charAt(right) != ' ') {
                right++;
            }
            temp.add(s.substring(left, right));
            left = right;
        }
        return String.join(" ", temp);
    }
}
