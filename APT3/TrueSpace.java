public class TrueSpace {
      public long calculateSpace(int[] sizes, int clusterSize) {
        long count = 0;
        for(int i =0; i<sizes.length; i++)
        {
            long test = (long)sizes[i];
            if(test != 0)
            {
                if(test > (long)clusterSize)
                {
                    if(test % (long)clusterSize != 0)
                    {
                        count = count + 1 + (test/(long)clusterSize);
                    }
                    else
                        count += (test/(long)clusterSize);
                }
                else 
                    count++;
            }
        }
        

        return (long)count * (long)clusterSize;
      }
   }