package com.pluralsight;
import java.util.Arrays;
public class TestStatisticsDemo {
    public static void main(String[] args) {

        int[] scores = {12, 31, 72, 83, 25, 12, 96, 46, 86, 24, 73, 21, 82, 88, 43};

       // System.out.println(Arrays.stream(scores).average());


        int highest = 0;
        int lowest = 100;
        int sum = 0;

        //loop
        for (int score : scores) {
            sum += score;
            highest = Math.max(highest, score);
            lowest = Math.min(lowest, score);
        }

        float average = sum / scores.length;

        System.out.println(average);
        System.out.println(lowest);
        System.out.println(highest);
    }
}

//OptionalDouble[52.93333] -- ??