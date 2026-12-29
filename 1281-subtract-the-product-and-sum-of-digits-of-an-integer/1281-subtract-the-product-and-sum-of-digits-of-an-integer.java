class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int pro = 1;
        int sub = 0;
        int temp = n;
        while(temp>0){
            int digit = temp % 10;
            temp /= 10;
            pro*=digit;
            sum+=digit;
            sub = pro - sum;
        }
        return sub;
    }
}