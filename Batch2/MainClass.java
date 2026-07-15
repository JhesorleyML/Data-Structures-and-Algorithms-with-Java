public class MainClass {
    public static void main(String[] args) {
        Shoe s1 = new Shoe("Nike", "Blue/White", 47);
        Shoe s2 = new Shoe("Nike", "White", 35);
        Shoe s3 = new Shoe("Puma", "Green", 40);
        Shoe s4 = new Shoe("Adidas", "White", 40);
        Shoe s5 = new Shoe("WorldBalance", "Brown", 44);

        MyLinkedList collections = new MyLinkedList();
        collections.insert(s1);
        collections.insert(s2);
        collections.insert(s5);
        collections.insert(s4);
        collections.displayAllData();

        collections.search(s3);

        collections.delete(s4);
        collections.displayAllData();

        collections.insert(s3);
        collections.displayAllData();
    }
}
