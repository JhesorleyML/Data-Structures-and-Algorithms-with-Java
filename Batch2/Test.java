public class Test {
    public static void main(String[] args) {
        Shoe s1 = new Shoe("Nike", "Blue/White", 47);
        Shoe s2 = new Shoe("Nike", "White", 35);
        Shoe s3 = new Shoe("Puma", "Green", 40);
        Shoe s4 = new Shoe("Adidas", "White", 40);
        Shoe s5 = new Shoe("WorldBalance", "Brown", 44);
        MyArray myCollection = new MyArray(20);

        // add shoes object to your collection
        myCollection.insert(s1);
        myCollection.insert(s2);
        myCollection.insert(s3);
        myCollection.insert(s5);

        // print all shoes data from your collection
        myCollection.showAllData();

        // search shoe data
        myCollection.search(s2);

        // delete shoe from collection
        System.out.println("Removed Shoe: " + myCollection.delete(s2).toString());
        myCollection.showAllData();

        // update data
        myCollection.update(s3, s4);
        myCollection.showAllData();

    }
}
