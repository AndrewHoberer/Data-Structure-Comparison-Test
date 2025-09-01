public class HashTableQuadratic
{
    private Node[] array;
    private int maxSize;
    private int currentSize;
    private static final Node TOMBSTONE = new Node(-1); // to show a deleted node
    
    public HashTableQuadratic(){
        array = new Node[101]; // 101 is prime
        maxSize = 101;
        currentSize = 0;
    }
    
    public void insert(int key)
    {
        int index;
        if (currentSize == maxSize/2)
            rehash();
        int i = 0, hashcode = key % maxSize;
        while (true) // loop until open index found
        {
            index = (hashcode + i * i) % maxSize;
            if (array[index] == null || array[index] == TOMBSTONE)
                break;
            i++;
        }
        array[index] = new Node(key);
        currentSize++;
    }
    
    private void rehash()
    {
        int oldSize = maxSize;
        currentSize = 0;
        Node[] oldArray = array;
        
        maxSize *= 2;
        while(true) // increment size until it is prime
        {
            int root = (int)Math.sqrt(maxSize);
            boolean prime = true;
            for (int i = 2; i <= root; i++)
            {
                if (maxSize % i == 0)
                    prime = false;
            }
            if (prime)
                break;
            maxSize++;
        }
        array = new Node[maxSize];
        for (int i = 0; i < oldSize; i++) // insert all nodes to new array
        {
            if (oldArray[i] != null)
                insert(oldArray[i].data);
        }
    }
    
    public void delete(int key)
    {
        int i = 0, hashcode = key % maxSize;
        while (array[(hashcode + (int)Math.pow(i, 2)) % maxSize].data != key)
            i++;
        array[(hashcode + (int)Math.pow(i, 2)) % maxSize] = TOMBSTONE;
        currentSize--;
    }
    
    public Node search(int key)
    {
        int i = 0, hashcode = key % maxSize;
        while (array[(hashcode + (int)Math.pow(i, 2)) % maxSize].data != key)
            i++;
        return array[(hashcode + (int)Math.pow(i, 2)) % maxSize];
    }
}