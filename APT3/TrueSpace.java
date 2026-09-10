public class TrueSpace {
      public long calculateSpace(int[] sizes, int clusterSize) {
        int count = 0;
        for(int i =0; i<sizes.length; i++)
        {
            if(sizes[i] > clusterSize)
            {
                sizes[i] = sizes[i] - clusterSize;
                i--;
            }
            count++;
        }
        

        return count * clusterSize;
      }
   }