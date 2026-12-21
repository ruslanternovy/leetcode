public class BinarySearchTree {
    //Definition for a binary tree node.
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }

        public TreeNode searchBST(TreeNode root, int val) {
            if (root == null || root.val == val) {
                return root;
            }

            if (val < root.val) {
                return searchBST(root.left, val);
            }

            return searchBST(root.right, val);
        }

        public TreeNode insertIntoBST(TreeNode root, int val) {
            if (root == null) {
                return new TreeNode(val);
            }
            // if key is already present
            if (root.val == val) {
                return root;
            }

            //Isert into left subtree
            if (root.val > val) {
                root.left = insertIntoBST(root.left, val);
                return root;
            }

            //Insert into right subtree
            root.right = insertIntoBST(root.right, val);
            return root;
        }

        public TreeNode deleteNode(TreeNode root, int key) {
            if (root == null) return null;

            if (root.val > key) {
                root.left = deleteNode(root.left, key);
                return root;
            } else if (root.val < key) {
                root.right = deleteNode(root.right, key);
                return root;
            } else {
                if (root.left == null) {
                    return root.right;
                } else if (root.right == null) {
                    return root.left;
                } else {
                    TreeNode successor = root.left;

                    while (successor.right != null) {
                        successor = successor.right;
                    }
                    root.val = successor.val;
                    root.left = deleteNode(root.left, root.val);
                    return root;
                }
            }
        }
    }
}
