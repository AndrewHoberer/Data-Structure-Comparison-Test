public class SplayTree
{
    private Node head;
    
    public SplayTree(){head = null;}
    
    public void insert(int i)
    {
        if (head == null) // if tree is empty, insert becomes root
            head = new Node(i);
        else
        {
            Node parent = head, ptr = head;
            while (ptr != null) // move down tree until insertion location
            {
                parent = ptr;
                if (i < ptr.data)
                    ptr = ptr.left;
                else if (i > ptr.data)
                    ptr = ptr.right;
                else
                    return; // if node is already in tree, don't insert
            }
            if (i < parent.data)
                parent.left = new Node(i);
            else
                parent.right = new Node(i);
        }
    }
    
    public Node search(int i) 
    {
        head = splay(head, i);
        return head;
    }
    
    public void delete(int i)
    {
        Node ptr = head, parent = head;
        while (ptr != null && ptr.data != i) 
        { // loop until node is found
            parent = ptr;
            ptr = (i < ptr.data) ? ptr.left : ptr.right;
        }
        if ((ptr.left == null || ptr.right == null) && head.data != i) 
        { // if there is one or zero children
            if (ptr.data < parent.data)
                parent.left = (ptr.left != null) ? ptr.left : ptr.right;
            else
                parent.right = (ptr.left != null) ? ptr.left : ptr.right;
        }
        else if (ptr.left == null || ptr.right == null) // deleting root
            head = (head.left != null) ? head.left : head.right;
        else
        { // two children, replace with smallest value higher than node
            int hold = ptr.data;
            parent = null;
            Node child = ptr.right;
            while (child.left != null)
            {
                parent = child;
                child = child.left;
            }
            if (parent != null)
                parent.left = child.right;
            else
                ptr.right = child.right;
            ptr.data = child.data;
        }
    }
    
    private Node splay(Node root, int key) {
        if (root == null || root.data == key) 
            return root;
        if (key < root.data) 
        {
            if (root.left == null) 
                return root;
            if (key < root.left.data) // zig zig one swap
            {
                root.left.left = splay(root.left.left, key);
                root = rotateRight(root);
            } 
            else if (key > root.left.data) // zig zag double swap
            {
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null)
                    root.left = rotateLeft(root.left);
            }
            return (root.left == null) ? root : rotateRight(root);
        } 
        else 
        {
            if (root.right == null) 
                return root;
            if (key > root.right.data) // zig zig one swap
            {
                root.right.right = splay(root.right.right, key);
                root = rotateLeft(root);
            } 
            else if (key < root.right.data) // zig zag two swaps
            {
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null)
                    root.right = rotateRight(root.right);
            }
            return (root.right == null) ? root : rotateLeft(root);
        }
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        y.left = x.right;
        x.right = y;
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }
}