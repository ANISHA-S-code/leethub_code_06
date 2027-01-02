class Solution {
    public int addDigits(int num) {
        if(num==0){
            return 0;
        }
        else{
            int temp = num;
            int sum =0;
            while(temp>0){
                int digit = temp%10;
                sum += digit ;
                temp/=10;
                if(temp == 0 && sum>9){
                    temp = sum;
                    sum = 0;
                }
            }
            return sum;  
            }
        }
    }
