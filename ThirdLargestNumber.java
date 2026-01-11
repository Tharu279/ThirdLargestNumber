public class ThirdLargestNumber {
    public static void main(String[] args){
        int number[]={21,34,45,67,78,54,87};
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        int thirdlargest=Integer.MIN_VALUE;
        for(int num:number){
            if(num>largest){
                thirdlargest=secondlargest;
                secondlargest=largest;
                largest=num;
                
            }
            else if(num>secondlargest && num<largest){
                secondlargest=thirdlargest;
                thirdlargest=num;
                
            }
            else if(num>thirdlargest && num<secondlargest){
                thirdlargest=num;
            }
        }
        if(thirdlargest==Integer.MIN_VALUE){
            System.out.println("all numbers are same");
            
        }
        else{
            System.out.println("the third largest number ="+thirdlargest);
        }
    }
}

