import algorithms.*;

class Main {
    public static void main(String[] args) {
        // Uncomment this line if you want to read from a file
         In.open("public/test3.in");
         Out.compareTo("public/test3.out");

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
        double ale = In.readDouble();
        double lager = In.readDouble();
        double total = ale + lager;
        int q = In.readInt();
        
        double p = In.readDouble();
        double f = In.readDouble();
        
        if (q==1) {
          double problager = (lager / total) * p;
          Out.println(problager);
        }
        
        
        if (q==2) {
          double probfail = (1-p) * p*(lager/total);
          double problager = p*(lager / total)* p*f*((lager-1)/(total-1));
          double probale = p*(ale / total)* p*f*((lager)/(total-1));
          
          double prob2 = probale / (probfail + problager + probale);
          Out.println(prob2);
        }
        
        
        if (q==3){
        
        double[] allLager = new double[n];
        allLager[0] = p* lager/total;
        
        double[] oneAle = new double[n];
        oneAle[0] = p * ale/total;

        double[] oneMiss = new double[n];
        oneMiss[0] = (1-p);
        
        
        for(int i=1; i<n; i++){
          allLager[i] = allLager[i-1]*Math.pow(f, i)*p*(lager-i)/(total-i);
          
          oneAle[i] = oneAle[i-1]*Math.pow(f, i)*p*((lager-i+1)/(total-i))
                    + allLager[i-1]*Math.pow(f, i)*p*(ale/(total-i));
                    
          oneMiss[i] = oneMiss[i-1]*Math.pow(f, i-1)*p*((lager-i+1)/(total-i+1))
                     + allLager[i-1]*(1.0- Math.pow(f, i)*p);
        }
        
      
        //System.out.format("allLager: %s, oneAle: %s, oneMiss> %s", Arrays.toString(allLager), Arrays.toString(oneAle), Arrays.toString(oneMiss));
        
        Out.println(allLager[n-1]+oneAle[n-1]+oneMiss[n-1]);
        }
        
        }
    
}
