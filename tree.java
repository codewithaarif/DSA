
public class tree {
static class  Node{
    int data;
    Node left,right;

    public Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

    public static int heightOfTree(Node root){
        if(root == null){
            return 0;
        }
        int lh = heightOfTree(root.left);
        int rh = heightOfTree(root.right);
        return Math.max(lh, rh) + 1;
    }
    public static int countNode(Node root){
        if(root == null){
            return 0;
        }
        int lc = countNode(root.left);
        int rc = countNode(root.right);
        return lc + rc + 1;
        
    }
    
    public static int sumOfNode(Node root){
        if(root == null){
            return 0;
        }
        int sl = sumOfNode(root.left);
        int rl = sumOfNode(root.right);
        return sl + rl + root.data;
    }
    public static int diameter(Node root){
        if(root == null){
            return 0;
        }
        int leftdia = diameter(root.left);
        int leftheight = heightOfTree(root.left);
        int rightdia = diameter(root.right);
        int rightheight = heightOfTree(root.right);
        int total = leftheight + rightheight + 1;
        return Math.max(total, Math.max(leftdia, rightdia));
    }
    static class Info{
        int diam;
        int ht;

        public Info(int diam , int ht){
            this.diam = diam;
            this.ht = ht;
        }
    }
    public static Info diametr(Node root){
        if(root == null){
            return new Info(0,0);
        }

        Info leftInfo = diametr(root.left);
        Info rightInfo = diametr(root.right);

        int diametr = Math.max( Math.max(leftInfo.diam, rightInfo.diam), rightInfo.ht + leftInfo.ht + 1);
        int ht = Math.max(rightInfo.ht , leftInfo.ht) + 1;

        return new Info(diametr, ht);


    }
    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println(heightOfTree(root));
        System.out.println(countNode(root));
        System.out.println(sumOfNode(root));
        System.out.println(diametr(root).diam);
        System.out.println(diametr(root).ht);
    }
}