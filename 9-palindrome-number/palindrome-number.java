class Solution {
    public boolean isPalindrome(int x) {
        int reverse = 0;

        int number;
        if ( x > 0){
            number = x;
        }
        else{
            number = -x;
        }
        while (number != 0){
            int last = number % 10;
            reverse = reverse*10 + last;
            number/=10;
        }
        return (x == reverse);
    }
}