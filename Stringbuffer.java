public class Stringbuffer {

    public static char MostFrequent(StringBuffer sb) {
        String str = sb.toString();
        int[] frequency = new int[256];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            frequency[ch]++;
        }

        int maxCount = -1;
        char mostFrequentChar = ' ';

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > maxCount) {
                maxCount = frequency[i];
                mostFrequentChar = (char) i;
            }
        }
        return mostFrequentChar;
    }

    public static void main(String[] args) {
        StringBuffer inputBuffer = new StringBuffer("programmingisfun");
        char mostFrequentChar = MostFrequent(inputBuffer);

        System.out.println("The original string is: " + inputBuffer);
        System.out.println("The most frequently occurring character is: " + mostFrequentChar);
    }
}