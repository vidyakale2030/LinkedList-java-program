import java.util.Scanner;
import java.util.Random;
class Game {
    public int number;
    public int inputNumber;
    private int noOfGuesses=0;

    public int getNoOfGuesses() {
        return noOfGuesses;
    }

    public void setNoOfGuesses(int noOfGuesses) {
        this.noOfGuesses = noOfGuesses;
    }
    Game(){
        Random rand= new Random();
        this.number= rand.nextInt(100);
    }
  void takeUserInput(){
        System.out.println("Guess the number");
        Scanner sc=new Scanner(System.in);
        inputNumber= sc.nextInt();
    }
    Boolean isCorrectNumber() {
        noOfGuesses++;
        if (inputNumber == number) {
            System.out.format("yes you Guesses it right,it wae %d\n you guessed it in %d  attempts", number, noOfGuesses);
            return true;
        } else if (inputNumber < number) {
            System.out.println("Too low....");
        } else {
            System.out.println("Too high...");
        }
        return false;
    }
}

public class GuessNumberGame {
    static void main(String[] args) {
        Game g = new Game();
        boolean b = false;
        while (!b) {
            g.takeUserInput();
            b = g.isCorrectNumber();
            System.out.println(b);
        }
    }
}