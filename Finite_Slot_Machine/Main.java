import algorithms.*;

class Main {
  
  public static double [][] dp;
  
  
    public static void main(String[] args) {
        // Uncomment this line if you want to read from a file
         In.open("public/sample.in");
         Out.compareTo("public/sample.out");

        int t = In.readInt();
        for (int i = 0; i < t; i++) {
            testCase();
        }
        
        // Uncomment this line if you want to read from a file
         In.close();
    }


    public static void testCase() {
        // Input using In.java class
        int n = In.readInt();
        int m = In.readInt();
        
        int[] cards = new int[n];
        double totalcards = 0;
        double prob = 0;
        
        for(int i=0; i<n; i++){
          cards[i] = In.readInt();
          totalcards += cards[i];
        }
        
        dp = new double[n][m];
        
        double totalcardsOne = totalcards -1;
        
        for(int i = 0; i<n; i++){
          dp[i][0]=cards[i]/totalcards;
        }
        
        
        for(int j=1; j<m; j++){
          
          totalcards--;
          
          for(int i=0; i<n; i++){
           dp[i][j] = probbefore(i, j)*cards[i]/totalcards;
           prob += dp[i][j-1] * ((cards[i]-1)/(totalcards));
          }
        }
        
         Out.println(prob);
        //printTable(dp);
    }
    
    
    public static double probbefore(int i, int j){
      double prob = 0;
      for(int k=0; k<i; k++){
        prob += dp[k][j-1];
      }
      return prob;
    }
    
    
    public static void printTable(double[][] table) {
      for(int i=0; i<table.length; i++) {
        for(int j=0; j<table[0].length; j++) {
          System.out.print(table[i][j] + " ");
        }
        System.out.println();
      }
    }
    
}
