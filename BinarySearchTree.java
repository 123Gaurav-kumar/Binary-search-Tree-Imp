import com.sun.source.tree.BinaryTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.TreeVisitor;



class Node{
    int key;
    Node left, right;

    public Node(int item){
        key = item;
        left = right = null;
    }
}
public class BinarySearchTree{
    Node root;
    public BinarySearchTree(){
        root = null;
    }
//    insert Method
    public void insert(int key){
        root = insertRec(root, key);
    }
    private Node insertRec(Node root, int key){
        if(root == null){
            root = new Node(key);
            return root;
        }
        if(key < root.key){
            root.left = insertRec(root.left, key);
        }else if(key > root.key){
            root.right = insertRec(root.right, key);
        }
        return root;
    }
//    inorder Traversal Method
    public void inorder(){
        inorderTra(root);
    }
    private void inorderTra(Node root){
        if(root != null){
            inorderTra(root.left);
            System.out.print(root.key + " ");
            inorderTra(root.right);
        }
    }
//    Preorder Traversal method
    public void preorder(){
        preorderTra(root);
    }
    private void preorderTra(Node root){
       if(root != null){
           System.out.print(root.key + " ");
           preorderTra(root.left);
           preorderTra(root.right);
       }
    }
//    Postorder Traversal Method
    public void postorder(){
        postorderTra(root);
    }
    private void postorderTra(Node root){
        if(root != null){
            postorderTra(root.left);
            postorderTra(root.right);
            System.out.print(root.key + " ");
        }
    }

//    min value
    public int findmin(){
        return findminRec(root);
    }
    private int findminRec(Node root) {
        if (root == null) {
            throw new IllegalStateException("tree is empty");
        }
        if (root.left == null) {
            return root.key;
        }
        return findminRec(root.left);
    }

//    Search Method
    public boolean search(int key){
        return searchEle(root, key);
    }
    private boolean searchEle(Node root, int key){
        if(root == null){
            return false;
        }
        if(root.key == key){
            return true;
        }
        if(key < root.key){
            return searchEle(root.left, key);
        }else {
            return searchEle(root.right, key);
        }
    }

//    Delete Method
   public Node delete(Node root, int key) {
       if (root == null) return root;

    // Traverse the tree
       if (key < root.key)
         root.left = delete(root.left, key);
       else if (key > root.key)
         root.right = delete(root.right, key);
       else {
          // Case 1 & 2: Node with only one child or no child
          if (root.left == null)
             return root.right;
          else if (root.right == null)
             return root.left;

            // Case 3: Node with two children
          root.key = findminRec(root.right);  // Get inorder successor
          root.right = delete(root.right, root.key); // Delete successor
       }
       return root;
   }





    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        tree.insert(31);
        tree.insert(12);
        tree.insert(25);
        tree.insert(7);
        tree.insert(5);
        tree.insert(8);
        tree.insert(88);
        tree.insert(3);
        tree.insert(81);

        System.out.print("Inorder Traversal is: ");
        tree.inorder();

        System.out.print("\nPreorder Traversal is: ");
        tree.preorder();

        System.out.print("\nPostorder Traversal is: ");
        tree.postorder();

        int searchkey = 3;
        if(tree.search(searchkey)){
            System.out.println("\nkey " + searchkey + " found in the tree");
        }else{
            System.out.println("\nkey" + searchkey + " not found in the tree");
        }

        tree.root = tree.delete(tree.root, 88);

        System.out.print(" After delete an Element Inorder Traversal is: ");
        tree.inorder();


    }
}