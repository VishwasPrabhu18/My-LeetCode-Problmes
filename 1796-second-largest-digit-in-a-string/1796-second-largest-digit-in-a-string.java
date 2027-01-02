class Solution {
    public int secondHighest(String s) {
        int largest = -1, secondLargest = -1;

        for(char ch: s.toCharArray()) {
            if(ch >= '0' && ch <= '9') {
                int digit = ch - '0';

                if(digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                } else if (digit < largest && digit > secondLargest) {
                    secondLargest = digit;
                }
            }
        }

        return secondLargest;
    }
}