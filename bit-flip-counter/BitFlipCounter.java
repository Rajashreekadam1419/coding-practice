class BitFlipCounter {

    public static int countFlips(String str) {
        int flips = 0;

        for (int i = 0; i < str.length() - 1; i += 2) {
            char first = str.charAt(i);
            char second = str.charAt(i + 1);

            if (first != second) {
                flips++;
            }
        }

        return flips;
    }

    public static void main(String[] args) {

        String str1 = "00110111";
        String str2 = "010101";

        int flips1 = countFlips(str1);
        int flips2 = countFlips(str2);

        System.out.println("Flips needed for str1: " + flips1);
        System.out.println("Flips needed for str2: " + flips2);
    }
}