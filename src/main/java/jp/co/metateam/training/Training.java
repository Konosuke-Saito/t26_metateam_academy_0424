package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 
        int weightLastyear = 10;
        int weightNow = 30;
        int weightGain = weightNow - weightLastyear;
        System.out.println(weightGain);


        // 問2
        int n = 50; 
        int m = 3;
        int p = 10;
        int remainingCard = n - (m * p);
        System.out.println(remainingCard);

        // 問3
        String[] keywords = {"book", "pen", "car", "computer"};
        int totallength = 0;
        for (int i = 0; i < keywords. length; i++){totallength 
            += keywords[i].length();
        }
        System.out .println(totallength);
    }
}
