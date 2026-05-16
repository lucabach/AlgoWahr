import algorithms.*;

class Main {
  
    public static void main(String[] args) {
        // Uncomment this line if you want to read from a file
        In.open("public/test2.in");
        Out.compareTo("public/test2.out");

        int t = In.readInt();
        for (int i = 0; i < t; i++) {
            testCase();
        }
        
        // Uncomment this line if you want to read from a file
        In.close();
    }

    public static void testCase() {
      
        // Input using In.java class
        double n = In.readDouble();
        double m = In.readDouble();
        int x = In.readInt();
        int q = In.readInt();
        
        int mo = (int) m;
        int no = (int) n;
        
        
        
        double[][] DP = new double[mo+1][mo+1];

        DP[0][0] = (n-m)/n;
        DP[0][1] = m/n;
        
        for(int i=1; i<=m; i++){
          for(int j=0; j<=m; j++){
            
            if(j==0){
              DP[i][j] = DP[i-1][j] * ((n-m-i)/(n-i));
            }
            
            else {
              DP[i][j] = DP[i-1][j-1] * ((m-j+1)/(n-i)) 
                       + DP[i-1][j] * (1.0-((m-j)/(n-i)));
            }
          }
        }
        
        
        if (q==1){
        double sum = 0;
        for(int j=x; j<=mo; j++){
          sum += DP[mo-1][j];
        }
        
        Out.println(sum);
        }
    
    
    if(q==2){
      double d = In.readInt();
      double s = In.readInt();
      
      int doo = (int) d;
      int so  = (int) s;
      
      double [][] dp = new double[mo-doo+1][mo-doo+1];
      dp[0][0] = (1.0-((m-s)/(n-d)));
      dp[0][1] = ((m-s)/(n-d));
      
      m = m-s;
      n = n-d;
      
      for(int i=1; i<=(mo-doo); i++){
          for(int j=0; j<=(mo-doo); j++){
            
            if(j==0){
              dp[i][j] = dp[i-1][j] * ((n-m-i)/(n-i));
            }
            
            else {
              dp[i][j] = dp[i-1][j-1] * ((m-j+1)/(n-i)) 
                       + dp[i-1][j] * (1.0-((m-j)/(n-i)));
            }
          }
        }
        
      double sum = 0;
        for(int j=x-so; j<=mo-doo; j++){
          sum += dp[mo-doo-1][j];
        }
        Out.println(dp[0][1]);
    }
    }
}
