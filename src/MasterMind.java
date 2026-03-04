import java.util.Scanner;

public class MasterMind {
    int number[] = new int[4];
    void generate(){
        int i = 0;
        while(i<4){
            int gen = (int)(Math.random()*10);
            boolean exists = false;
            for(int j = 0; j<i-1; j++){
                if(number[j] == gen)
                    exists = true;
            }
            if(exists==false){
                number[i] = gen;
                i++;
            }
        }
    }
    void game(){
        Scanner sc  = new Scanner(System.in);
        int maxAttempts = 10, attempts = 0;
        int guess[] = new int[4];
        boolean win = false;
        while(attempts<maxAttempts && win == false){
            attempts++;
            System.out.println("Enter your 4 digit (non-repeated guess): ");
            for(int i = 0; i<4; i++){
                guess[i] = sc.nextInt();
            }
            int bulls = 0, cows = 0;
            for(int i = 0; i<4; i++){
                if(guess[i] == number[i])
                    bulls++;
            }
            for(int i = 0; i<3; i++){
                for(int j = 0; j<3; j++){
                    if(guess[i] == number[j] && i !=j)
                        cows++;
                }
            }
            System.out.println("No. of bulls: "+bulls);
            System.out.println("No. of cows: "+cows);
            System.out.println("Attempts left: " + (maxAttempts - attempts));

            if(bulls == 4){
                win = true;
                System.out.println("Congratulations! You win!");
            }
        }
        if(win == false){
            System.out.println("Game Over");
            System.out.println(number);
        }
    }
}
