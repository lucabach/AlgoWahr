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
        // Input using In.java class
        int n = In.readInt();
        int m = In.readInt();
        int r = In.readInt();
        
        int city = In.readInt();
        int zoo = In.readInt();
        int headq = In.readInt();
        
        Graph g = new Graph(n);
        
        for(int i=0; i<m; i++){
          int u = In.readInt();
          int v = In.readInt();
          int c = In.readInt();
          g.addEdge(u,v,c);
        }
        
        for(int i=0; i<r; i++){
          int u = In.readInt();
          int v = In.readInt();
          g.addEdge(u,v, 9999);
        }
        
        int maxflowOne = g.computeMaximumFlow(city, zoo);
        int maxflowTwo = g.computeMaximumFlow(zoo, headq);
        
        int maxflow = Math.min(maxflowOne, maxflowTwo);
        if(maxflow>=9999){
          Out.println("RICH");
        }
        else {
          Out.println(maxflow);
        }
        
    }
}
