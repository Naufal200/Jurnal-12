import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree<E> { //<E> artinya class ini pakai Generics,
                            //jadi bisa nyimpen tipe data apapun (Integer, Character, dll). root adalah node paling atas dari tree, dan dia private biar nggak bisa diubah sembarangan dari luar.
    private Node<E> root;

    public BinaryTree() { //Waktu tree pertama dibuat, rootnya masih kosong (null).
        this.root = null;
    }

    public void insert(E data) { //buat nambahin node baru ke tree, kalo tree kosong = null
        Node<E> newNode = new Node<>(data); //Kalau sudah ada isinya → pakai BFS (Queue) buat nyari slot kosong, dari kiri ke kanan
        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node<E>> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node<E> ptr = queue.poll();

            if (ptr.getLeft() == null) {
                ptr.setLeft(newNode);
                break;
            } else {
                queue.add(ptr.getLeft());
            }

            if (ptr.getRight() == null) {
                ptr.setRight(newNode);
                break;
            } else {
                queue.add(ptr.getRight());
            }
        }
    }

    public void inorder() { //inorder → kiri, node, kanan → hasilnya: H D I B J E K A L F C G
        inorder(root);
        System.out.println();
    }

    private void inorder(Node<E> node) {
        if (node != null) {
            inorder(node.getLeft());
            System.out.print(node.getData() + " ");
            inorder(node.getRight());
        }
    }

    public void preOrder() { //preOrder → node, kiri, kanan → hasilnya: A B D H I E J K C F L G
        preOrder(root);
        System.out.println();
    }

    private void preOrder(Node<E> node) {
        if (node != null) {
            System.out.print(node.getData() + " ");
            preOrder(node.getLeft());
            preOrder(node.getRight());
        }
    }

    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(Node<E> node) {
        if (node != null) {
            postOrder(node.getLeft());
            postOrder(node.getRight());
            System.out.print(node.getData() + " ");
        }
    }

    public void levelOrder() {
        if (root == null) return;
        Queue<Node<E>> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Node<E> ptr = queue.poll();
            System.out.print(ptr.getData() + " ");
            if (ptr.getLeft() != null) queue.add(ptr.getLeft());
            if (ptr.getRight() != null) queue.add(ptr.getRight());
        }
        System.out.println();
    }

    public int countNodes() {
        return countNodes(root);
    }

    private int countNodes(Node<E> node) {
        if (node == null) return 0;
        return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
    }

    public boolean search(E val) {
        return search(root, val);
    }

    private boolean search(Node<E> node, E val) {
        if (node == null) return false;
        if (node.getData().equals(val)) return true;
        return search(node.getLeft(), val) || search(node.getRight(), val);
    }

    // Method tambahan sesuai permintaan soal jurnalnya
    public int kedalaman() {
        return kedalaman(root);
    }

    private int kedalaman(Node<E> node) {
        if (node == null) return 0;
        int kedalamanKiri = kedalaman(node.getLeft());
        int kedalamanKanan = kedalaman(node.getRight());
        return 1 + Math.max(kedalamanKiri, kedalamanKanan);
    }
}