void main() {

    IO.print("Velkommen til Find Nissen!");
    IO.println();
    IO.print("Et prisvindende spil fyldt med eventyr og spænding(!)");
    IO.println();


    String name = IO.readln("Hvad er hedder du? ");
    IO.println(name + ", nissen gemmer sig i en af disse køleskape:");
    IO.println();
    IO.println("|_||_||_||_||_|");
    IO.println();

    Random rand = new Random();
    int max = 5, min = 1;
    final int randomNum = rand.nextInt(max - min + 1) + min;

    boolean fundet = false;
    int antal_gæt = 0;

    while (!fundet) {

        String guessInput = IO.readln("Kan du gætte hvilket nummer skab nissen gemmer sig i? ");
        int guess = Integer.parseInt(guessInput);

        IO.println("Du gættede på " + guess);

        // Del 2:
        // a og c


        if (guess == 0) {
            IO.println("Nul er ikke et gyldigt skab!");
            antal_gæt++;
        } else if (guess < 0) {
            IO.println("Der findes ingen skabe med negative numre ");
            antal_gæt++;
        } else if (guess > max) {
            IO.println("Der er kun " + max + " skabe, så " + guess + " findes slet ikke");
            antal_gæt++;
        } else if (guess == randomNum) {
            IO.println("Tillykke, du fandt nissen! Du gættede rigtigt! :DDD ");
            fundet = true;
            antal_gæt++;
            IO.println("Du brugte " + antal_gæt + " gæt");
        } else {

            IO.println("Du gættede desværre forkert :((( ");
            antal_gæt++;
        }
    }
}
