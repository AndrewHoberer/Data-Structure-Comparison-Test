import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Random random = new Random();
		long[] results = new long[72];
		int[] numbers = {1000, 10000, 100000};
		
		for (int j = 0; j < 3; j++)
		{
		    int[] insert = random.ints(numbers[j], 0, 1000000).toArray(); // random numbers 0 - 1,000,000
		    int[] search = shuffle(insert); // Same numbers as insert array in different order
		    int[] delete1 = shuffle(insert); // Same numbers as other arrays in different order
		    int hold, count = 0;
		    for (int i = 0; i < numbers[j]; i++)
		    {
		        for (int k = i + 1; k < numbers[j]; k++)
		        {
		            if (delete1[i] == delete1[k]) // remove dupicate numbers from delete array
		            {
		                hold = delete1[count];
		                delete1[count] = delete1[k];
		                delete1[k] = hold;
		                count++; // keep track of number of duplicates
		            }
		        }
		    } // move to new array with correct size
		    int[] delete = new int[delete1.length - count];
            for (int i = 0; i < delete.length; i++)
                delete[i] = delete1[i + count];
		    
		    AVLTree Avl = new AVLTree();
            SplayTree Splay = new SplayTree();
            HashTableChaining Chain = new HashTableChaining();
            HashTableQuadratic Quad = new HashTableQuadratic();
		    
		    // all insert, search, and delete operations
		    doOperation(results, 1 + 24 * j, () -> {
                for (int num : insert) Avl.insert(num);
            });
            
            doOperation(results, 3 + 24 * j, () -> {
                for (int num : insert) Splay.insert(num);
            });
            
            doOperation(results, 5 + 24 * j, () -> {
                for (int num : insert) Chain.insert(num);
            });
            
            doOperation(results, 7 + 24 * j, () -> {
                for (int num : insert) Quad.insert(num);
            });
            
            
            doOperation(results, 9 + 24 * j, () -> {
                for (int num : search) Avl.search(num);
            });
            
            doOperation(results, 11 + 24 * j, () -> {
                for (int num : search) Splay.search(num);
            });
            
            doOperation(results, 13 + 24 * j, () -> {
                for (int num : search) Chain.search(num);
            });
            
            doOperation(results, 15 + 24 * j, () -> {
                for (int num : search) Quad.search(num);
            });
            
            doOperation(results, 17 + 24 * j, () -> {
                for (int num : delete) Avl.delete(num);
            });
            
            doOperation(results, 19 + 24 * j, () -> {
                for (int num : delete) Splay.delete(num);
            });
            
            doOperation(results, 21 + 24 * j, () -> {
                for (int num : delete) Chain.delete(num);
            });
            
            doOperation(results, 23 + 24 * j, () -> {
                for (int num : delete) Quad.delete(num);
            }); 
		}
		// output results
		System.out.println("Insertion Performance Comparison (Time in milliseconds)");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Data Structure", "1,000 Elements", "10,000 Elements", "100,000 Elements");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "AVL Tree", results[0] + "ms", results[24] + "ms", results[48] + "ms");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Splay Tree", results[2] + "ms", results[26] + "ms", results[50] + "ms");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Hash Table (Chaining)", results[4] + "ms", results[28] + "ms", results[52] + "ms");
		System.out.printf("%-35s %-20s %-20s %-20s%n%n", "Hash Table (Quadratic Probing)", results[6] + "ms", results[30] + "ms", results[54] + "ms");
		
		System.out.println("Search Performance Comparison (Time in milliseconds)");
		System.out.printf("%-35s %-30s %-20s %-20s%n", "Data Structure", "1,000 Elements", "10,000 Elements", "100,000 Elements");
		System.out.printf("%-35s %-30s %-20s %-20s%n", "AVL Tree", results[8] + "ms", results[32] + "ms", results[56] + "ms");
		System.out.printf("%-35s %-30s %-20s %-20s%n", "Splay Tree", results[10] + "ms(for frequent access)", results[34] + "ms", results[58] + "ms");
		System.out.printf("%-35s %-30s %-20s %-20s%n", "Hash Table (Chaining)", results[12] + "ms", results[36] + "ms", results[60] + "ms");
		System.out.printf("%-35s %-30s %-20s %-20s%n%n", "Hash Table (Quadratic Probing)", results[14] + "ms", results[38] + "ms", results[62] + "ms");
		
		System.out.println("Deletion Performance Comparison (Time in milliseconds)");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Data Structure", "1,000 Elements", "10,000 Elements", "100,000 Elements");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "AVL Tree", results[16] + "ms", results[40] + "ms", results[64] + "ms");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Splay Tree", results[18] + "ms", results[42] + "ms", results[66] + "ms");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Hash Table (Chaining)", results[20] + "ms", results[44] + "ms", results[68] + "ms");
		System.out.printf("%-35s %-20s %-20s %-20s%n%n", "Hash Table (Quadratic Probing)", results[22] + "ms", results[46] + "ms", results[70] + "ms");
		
		System.out.println("Insertion Performance Comparison (Memory in kilobytes)");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Data Structure", "1,000 Elements", "10,000 Elements", "100,000 Elements");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "AVL Tree", results[1] + "KB", results[25] + "KB", results[49] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Splay Tree", results[3] + "KB", results[27] + "KB", results[51] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Hash Table (Chaining)", results[5] + "KB", results[29] + "KB", results[53] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n%n", "Hash Table (Quadratic Probing)", results[7] + "KB", results[31] + "KB", results[55] + "KB");
		
		System.out.println("Search Performance Comparison (Memory in kilobytes)");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Data Structure", "1,000 Elements", "10,000 Elements", "100,000 Elements");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "AVL Tree", results[9] + "KB", results[33] + "KB", results[57] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Splay Tree", results[11] + "KB", results[35] + "KB", results[59] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Hash Table (Chaining)", results[13] + "KB", results[37] + "KB", results[61] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n%n", "Hash Table (Quadratic Probing)", results[15] + "KB", results[39] + "KB", results[63] + "KB");
		
		System.out.println("Deletion Performance Comparison (Memory in kilobytes)");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Data Structure", "1,000 Elements", "10,000 Elements", "100,000 Elements");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "AVL Tree", results[17] + "KB", results[41] + "KB", results[65] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Splay Tree", results[19] + "KB", results[43] + "KB", results[67] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Hash Table (Chaining)", results[21] + "KB", results[45] + "KB", results[69] + "KB");
		System.out.printf("%-35s %-20s %-20s %-20s%n", "Hash Table (Quadratic Probing)", results[23] + "KB", results[47] + "KB", results[71] + "KB"); 
	}
	
    public static int[] shuffle(int[] original)
    {
        // copy to new array
        int[] array = new int[original.length];
        for (int i = 0; i < original.length; i++)
            array[i] = original[i];
        Random random = new Random();
        for (int i = array.length - 1; i > 0; i--)
        { // randomize the index of each number
          int index = random.nextInt(i + 1);
          int a = array[index];
          array[index] = array[i];
          array[i] = a;
        }
        return array;
    }
    
    public static void doOperation(long[] results, int index, Runnable operation) {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc(); // force garbage collection to run
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        long beforeMemory = runtime.totalMemory() - runtime.freeMemory();
        long startTime = System.nanoTime();

        operation.run();

        long endTime = System.nanoTime();
        long afterMemory = runtime.totalMemory() - runtime.freeMemory();

        results[index - 1] = (endTime - startTime)/1000000; // total time in me
        results[index] = (afterMemory - beforeMemory)/1000; // memory used in bytes
    }
}
