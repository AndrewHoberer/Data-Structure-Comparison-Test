public class AVLTree
{
    private Node head;
    
    public AVLTree(){head = null;}
    
    public void insert(int key) {head = insert(head, key);}
    
    private Node insert(Node node, int key)
    { // move pointer left or right based on data comparisons until leaf is reached
        if (node == null) return new Node(key);
        if (key < node.data) 
            node.left = insert(node.left, key);
        else if (key > node.data) 
            node.right = insert(node.right, key);
        else return node;
        
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node); // height of left child vs right child

        // make rotations based on formation of nodes
        if (balance > 1 && key < node.left.data) 
            return rotateRight(node);
        if (balance < -1 && key > node.right.data) 
            return rotateLeft(node);
        if (balance > 1 && key > node.left.data) 
        {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (balance < -1 && key < node.right.data) 
        {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }
    
    
    public Node search(int i)
    {
        Node ptr = head;
        while (ptr.data != i) // move to left or right child until key found
            ptr = (i < ptr.data) ? ptr.left : ptr.right;
        return ptr;
    }
    
    private int height(Node n) {return n == null ? 0 : n.height;}
    
    public void delete(int key) {head = delete(head, key);}

    // delete helper function
    private Node delete(Node node, int key) {
        if (node == null) 
            return null;
        if (key < node.data) 
            node.left = delete(node.left, key);
        else if (key > node.data) 
            node.right = delete(node.right, key);
        else {
        // if node has no children, cut it off. If it has one child, replace it with child
            if (node.left == null || node.right == null) 
                node = (node.left != null) ? node.left : node.right;
            else // if two children
            {
                Node ptr = node.right;
                while (ptr.left != null) 
                    ptr = ptr.left;
                node.data = ptr.data;
                node.right = delete(node.right, ptr.data);
            }
        }

        if (node == null) // if right node was null
            return null;
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // rebalance if neccesary
        if (balance > 1 && getBalance(node.left) >= 0) 
            return rotateRight(node);
        if (balance > 1 && getBalance(node.left) < 0) 
        {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (balance < -1 && getBalance(node.right) <= 0) 
            return rotateLeft(node);
        if (balance < -1 && getBalance(node.right) > 0) 
        {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }
    
    private int getBalance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }
    
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));
        return y;
    }
}