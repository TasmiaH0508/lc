class Solution {
    public int compress(char[] chars) {
        int writePtr = 0;
        int groupSize = 1;
        for (int i = 1; i <= chars.length; i++) {
            char prevChar = chars[i - 1];
            if (i < chars.length && chars[i] == prevChar) {
                groupSize++;
                continue;
            }

            chars[writePtr] = prevChar;
            writePtr++;
            if (groupSize == 1) {
                continue;
            }

            int[] digits = new int[4];
            int digitsPtr = digits.length - 1;
            while (groupSize >= 1) {
                int lastDigit = groupSize % 10;
                digits[digitsPtr] = lastDigit;
                digitsPtr--;
                groupSize /= 10;
            }

            for (int j = digitsPtr + 1; j < digits.length; j++) {
                chars[writePtr] = (char) ('0' + digits[j]);
                writePtr++;
            }

            groupSize = 1;
        }
        return writePtr;
    }
}