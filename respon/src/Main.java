public class Main {
    public static void main(String[] args) {
        method tree = new method();
        tree.insert("Mawar", 50);
        tree.insert("Melati", 30);
        tree.insert("Anggrek", 70);
        tree.insert("Lavender", 20);
        tree.insert("Tulip", 40);
        tree.insert("Dahlia", 60);
        tree.insert("Sakura", 80);

        System.out.printf("| %15s | %10s |\n", "nama Bunga", "Nilai");
        System.out.println("|-----------------| -----------|");
        tree.inOrderRec(tree.root);
        System.out.println();

        tree.searchTerbesar();
        System.out.println();

        tree.searchbyNama(tree.root, "mawar");
        System.out.println();

        System.out.print("Nilai genap: ");
        tree.display();
        System.out.println();
    }
}
