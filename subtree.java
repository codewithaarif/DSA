import java.util.*;

public class subtree {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node (int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    } 
    
    // public static boolean isIdentical(Node node , Node subRoot){
    //     if(node == null &&  subRoot == null){
    //         return true;
    //     } else if(node == null || subRoot == null || node.data != subRoot.data){
    //         return false;
    //     }
    //     if(!isIdentical(node.left, subRoot.left)){
    //         return false;
    //     }
    //     if(!isIdentical(node.right, subRoot.right)){
    //         return false;
    //     }
    //     return true;
    // }
    // public static boolean isSubTree(Node root , Node subRoot){
    //      if(subRoot == null){
    //         return false;
    //     }
    //     if(root == null){
    //         return false;
    //     }
    //     if(root.data == subRoot.data){
    //         if(isIdentical(root , subRoot))
    //         return true;
    //     }

    //     return isSubTree(root.left, subRoot) || isSubTree(root.right, subRoot);
    // }

    static class Info{
        Node node ;
        int hd;

        public Info(Node node, int hd){
            this.node = node;
            this.hd = hd;
        }
    }
    public static void topView(Node root){
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer , Node> map = new HashMap<>();

        int min = 0 , max = 0;
        q.add(new Info(root , 0));
        q.add(null);

        while(!q.isEmpty()){

            Info curr = q.remove();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                } else{
                    q.add(null);
                }
            }  else {
                  if(!map.containsKey(curr.hd)){
                map.put(curr.hd , curr.node);
            }

            if(curr.node.left != null){
                q.add(new Info(curr.node.left ,curr.hd -1));
                min = Math.min(min , curr.hd-1);
            }

            if(curr.node.right != null){
                q.add(new Info(curr.node.right , curr.hd+1));
                max = Math.max(max , curr.hd+1);
            }
            }

          
        }

        for(int i = min ; i <= max; i++){
            System.out.print(map.get(i).data + " ");
        }
        System.out.println();
    }

    public static void Klevel(Node root , int level , int k){
        if(root == null){
            return;
        }

        if(level == k ){
            System.out.print(root.data+ " ");
            return;
        }
        
        Klevel(root.left, level+1, k);
        Klevel(root.right, level+1, k);
    }
    public static void main(String[] args) {
        
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);     
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        // Node subRoot = new Node(2);
        // subRoot.left = new Node(4);
        // subRoot.right = new Node(5);

        // System.out.println(isSubTree(root, subRoot));

        // topView(root);

        int k = 3;

        Klevel(root , 1 ,k);



    }
}
