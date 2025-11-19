public class method {
    Node root;
    Node head;
    Node tail;

    public method() {
        this.head = null;
        this.tail = null;
        root = null;
    }

    public void insert(String nama, int nilai){
        root = insertRec(root, nama, nilai);
    }

    private Node insertRec(Node root, String nama, int nilai){
        if (root == null){
            return new Node(nama, nilai);
        }

        if (nilai < root.nilai){
            root.left = insertRec(root.left, nama, nilai);
        } else if (nilai > root.nilai){
            root.right = insertRec(root.right, nama, nilai);
        }
        
        return root;
    }

    public void inOrderRec(Node root) {
        if (root != null) {
            System.out.printf("| %15s | %10s |\n", root.nama, root.nilai);
            inOrderRec(root.left);
            inOrderRec(root.right);
        }
    }

    public void searchTerbesar() {
        Node result = searchRec(root);

        if (result != null) {
            System.out.println("Nilai paling besar: " + result.nama + " (" + result.nilai + ")");
        } else {
            System.out.println("Tak de nilai lahh");
        }
    }

    private Node searchRec(Node root) {
        if (root == null) {
            return null;
        }

        if (root.right != null) {
            return searchRec(root.right);
        }

        return root;
    }

    public void genap(Node root) {
    if (root != null) {
        genap(root.left);

        if (root.nilai /10 % 2 == 0) {
            System.out.print(root.nama + "(" + root.nilai + ") ");
        }

        genap(root.right);
        }
    }

    public void display() {
        if (root == null) {
            System.out.println("Tak de nilai lahh");
            return;
        }

        genap(root);
    }

    public void searchbyNama(Node root, String nama) {
        if (root == null) {
            return;
        }

        if(root.nama.equalsIgnoreCase(nama)) {
            System.out.println("Bunga kesukaan Mba Rania adalah bunga " + root.nama);
        }

        searchbyNama(root.left, nama);
        searchbyNama(root.right, nama);
    }
}
