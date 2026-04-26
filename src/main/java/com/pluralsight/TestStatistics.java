package com.pluralsight;
import java.util.ArrayList;
import java.util.Collections;

public class TestStatistics {
    public static void main(String[] args) {

        ArrayList<Integer> testScores = new ArrayList<>();
        testScores.add(90);
        testScores.add(82);
        testScores.add(69);
        testScores.add(54);
        testScores.add(17);
        testScores.add(38);
        testScores.add(14);
        testScores.add(100);
        testScores.add(94);
        testScores.add(85);


        // calculate average = total/no of parts and print
        // start with a variable to hold sum
        int sum = 0;
        // create a loop to add all array members
        for (Integer testScore : testScores) {
            sum += testScore;
        }
        //create a variable to hold the average
        double average = (double) sum / testScores.size();
        System.out.println("The average is: " +average);

        //create variable for max score
        int max = testScores.get(0);

        //Get max score by looping through array
        // for loop formula: for (start; condition; change)
        for (Integer score : testScores) {
            if (score < max) {
                max = score;
            }
        }// end of max loop
            System.out.println("The highest score is: " + max);


            // make variable for min
            int min = testScores.get(0);

            // create loop for min as well
        for (Integer testScore : testScores) {
            if (testScore < min) {
                min = testScore;
            }//end of if loop
        } //end of min loop

            //print outside of loop
            System.out.println("The lowest score is: " + min);

            //BONUS
        //Create loop for finding median
        // formula: array size/2, find middle value and display
        // Sort scores in order
        Collections.sort(testScores);

        //create variables to hold info
        int middle = testScores.size()/2;
            int median = testScores.get(middle);
        System.out.println("The median is: "+ median);


        }//end of main


    }//end of public class


