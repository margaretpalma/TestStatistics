package com.pluralsight;

public class TestStatistics {
    public static void main(String[] args){

        //array
        int[] testScores = {34, 99, 100, 35, 80, 54, 56, 82, 66, 95};

        int sum = 0;
        for(int i = 0; i < testScores.length; i++) {
            int score = testScores[i]; {
                sum += testScores[i];
            }
            double average = (double) sum / testScores.length;

            System.out.println(score);
        }
    }

}
