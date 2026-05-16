import algorithms.*;

class Main {
    public static void main(String[] args) {
        // Uncomment this line if you want to read from a file
         In.open("public/test1.in");
         Out.compareTo("public/test1.out");

        int t = In.readInt();
        for (int i = 0; i < t; i++) {
            testCase();
        }
        
        // Uncomment this line if you want to read from a file
         In.close();
    }

    public static void testCase() {
      
      int n = In.readInt();
      int m = In.readInt();
      int k = In.readInt();
      
      Graph e = new Graph(n+m+2);
      Graph o = new Graph(n+m+2);
      
      int oddsneeded=0;
      int evensneeded=0;
      
      for(int i=1; i<=n; i++){
        int a = In.readInt();
        o.addEdge(m+i, m+n+1, a);
        evensneeded+=a;
        
        int b = In.readInt();
        e.addEdge(0, i, b);
      }
      
      for(int i=1; i<=m; i++){
        int c = In.readInt();
        e.addEdge(n+i, m+n+1, c);
        oddsneeded+=c;
        
        int d =In.readInt();
        o.addEdge(0, i, d);
      }
      
      for(int i=0; i<k; i++){
        int u = In.readInt();
        int v = In.readInt();
        int c = e.getCapacity(0, u+1);
        e.addEdge(u+1, v+n+1, c);
        
        c = o.getCapacity(0, v+1);
        o.addEdge(v+1, u+m+1, c);
      }
      
      int maxfloweven = o.computeMaximumFlow(0, m+n+1);
      int maxflowodd =  e.computeMaximumFlow(0, m+n+1);
      
      if(maxfloweven>=evensneeded && maxflowodd>=oddsneeded){
        Out.println("yes");
      }
      else{
        Out.println("no");
      }
    }
}
