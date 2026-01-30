//Factorial Sum iterative David Roman Jan 30 2026

/*
    pseudocode

func factorial(n)
    if n == 0 OR n == 1            //base case
        ret 1
    else
        ret n * factorial(n-1)  //reduction step


*/



public class FactorialSumIterative {




    public static int factorial(int imp){
       

       //if we are asked to multiply by each; the factorial chain is done.
        if (imp == 0 || imp == 1){
        return 1;
       }
       


        return imp * factorial(imp - 1);

    }


    public static void main(String[] args) {
        int imput = 10; 
        
        int out = factorial(imput);
        System.out.println("The factorial sum of " + imput + " results in " + out);


    }
}
