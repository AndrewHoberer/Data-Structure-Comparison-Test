public class Node
{
    public int data;
    public Node left = null, right = null;
    public Node next = null; // for chaining hashtable
    public int height = 0;
    
    public Node(){data = 10;}
    public Node(int i){data = i;}
}