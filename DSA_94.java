public class DSA_94 {
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val = val;
            left = null;
            right = null;
        }

        public static int sumOfLeftLeaves(TreeNode root){
            int sum = 0;
            if(root == null){
                return 0;
            }
            if(root.left != null){
                if(root.left.left == null && root.left.right == null){
                    sum += root.left.val;
                }
                else{
                    sum += sumOfLeftLeaves(root.left);
                }
            }
            sum += sumOfLeftLeaves(root.right);
            return sum;
        }


    }

    public static void main(String[] args){
        TreeNode root = new TreeNode(7);
        root.left = new TreeNode(12);
        root.left.left = new TreeNode(1);
        root.right = new TreeNode(9);
        root.right.left = new TreeNode(7);

        System.out.println(root.sumOfLeftLeaves(root));

    }

    
}
