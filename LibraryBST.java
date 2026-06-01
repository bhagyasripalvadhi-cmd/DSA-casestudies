public class LibraryBST {

    static class Node {
        int bookId;
        Node left, right;

        Node(int bookId) {
            this.bookId = bookId;
            left = right = null;
        }
    }

    static class BST {
        Node root;

        Node insert(Node root, int bookId) {
            if (root == null) {
                return new Node(bookId);
            }

            if (bookId < root.bookId)
                root.left = insert(root.left, bookId);
            else if (bookId > root.bookId)
                root.right = insert(root.right, bookId);

            return root;
        }

        boolean search(Node root, int bookId) {
            if (root == null)
                return false;

            if (root.bookId == bookId)
                return true;

            if (bookId < root.bookId)
                return search(root.left, bookId);

            return search(root.right, bookId);
        }

        Node minValue(Node root) {
            while (root.left != null)
                root = root.left;
            return root;
        }

        Node delete(Node root, int bookId) {
            if (root == null)
                return null;

            if (bookId < root.bookId)
                root.left = delete(root.left, bookId);
            else if (bookId > root.bookId)
                root.right = delete(root.right, bookId);
            else {
                if (root.left == null)
                    return root.right;
                if (root.right == null)
                    return root.left;

                Node temp = minValue(root.right);
                root.bookId = temp.bookId;
                root.right = delete(root.right, temp.bookId);
            }

            return root;
        }

        void inorder(Node root) {
            if (root != null) {
                inorder(root.left);
                System.out.print(root.bookId + " ");
                inorder(root.right);
            }
        }
    }

    public static void main(String[] args) {

        BST tree = new BST();

        int[] books = {50, 30, 70, 20, 40, 60, 80};

        for (int book : books) {
            tree.root = tree.insert(tree.root, book);
        }

        System.out.println("===== BOOK MANAGEMENT USING BST =====");

        System.out.print("Books in Sorted Order: ");
        tree.inorder(tree.root);

        System.out.println();

        int searchBook = 60;

        System.out.println("\nSearching Book ID " + searchBook);

        if (tree.search(tree.root, searchBook))
            System.out.println("Book Found");
        else
            System.out.println("Book Not Found");

        int deleteBook = 20;

        System.out.println("\nDeleting Book ID " + deleteBook);

        tree.root = tree.delete(tree.root, deleteBook);

        System.out.println("Book Deleted Successfully");

        System.out.print("\nBooks After Deletion: ");
        tree.inorder(tree.root);

        System.out.println();
    }
}D