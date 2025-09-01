public class HashTableChaining
{
    private Linkedlist[] array;
    private int maxSize;
    private int currentSize;
    
    public HashTableChaining(){
        array = new Linkedlist[100];
        maxSize = 100;
        currentSize = 0;
    }
    
    public void insert(int key)
    {
        if  (currentSize > 5 * maxSize)
            rehash();
        int hashcode = key % maxSize;
        if (array[hashcode] == null)
            array[hashcode] = new Linkedlist(key);
        else
            array[hashcode].insert(key);
        currentSize++;
    }
    
    private void rehash()
    {
        int oldSize = maxSize;
        currentSize = 0;
        Linkedlist[] oldArray = array;
        
        maxSize *= 2; // double size of array
        array = new Linkedlist[maxSize];
        for (int i = 0; i < oldSize; i++) // insert every node into new array
        {
            if (oldArray[i] != null)
            {
                Node ptr = oldArray[i].head;
                while (ptr != null)
                {
                    insert(ptr.data);
                    ptr = ptr.next;
                }
            }
        }
    }
    
    public void delete(int key)
    {
        array[key % maxSize].delete(key);
        if (array[key % maxSize].head == null) // if linked list is empty, delete
            array[key % maxSize] = null;
        currentSize--;
    }
    
    public Node search(int key) {return array[key % maxSize].search(key);}
    
    private class Linkedlist
    {
        public Node head = null;
        public Node tail = null;
        
        public Linkedlist(int i) // constructor
        {
            Node n = new Node(i);
            head = n;
            tail = n;
        }
        
        public void insert(int i)
        {
            if (tail != null)
            {
                tail.next = new Node(i);
                tail = tail.next;
            }
            else
            {
                head = new Node(i);
                tail = head;
            }
        }
        
        public void delete(int i)
        {
            if (head.data == i)
            {
                head = head.next;
                if (head == null)
                    tail = null;
            }
            else
            {
                Node ptr = head;
    
                while (ptr.next.data != i)
                    ptr = ptr.next;
                if (ptr.next == tail)
                {
                    tail = ptr;
                    ptr.next = null;
                }
                else
                {
                    ptr.next = ptr.next.next;
                }
            }
        }
        
        public Node search(int i)
        {
            Node ptr = head;
    
            while (ptr.data != i)
                ptr = ptr.next;
            return ptr;
        }
    }
}