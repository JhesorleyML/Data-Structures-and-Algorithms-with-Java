public class MyArray {
    Shoe[] my_collections = null;
    int size;
    int count;

    public MyArray(int size) {
        this.size = size; // size of the array
        count = 0; // initial count value
        my_collections = new Shoe[size]; // initialize the array
    }

    // show all the data in the array
    public void showAllData() {
        System.out.println("------------SHOES COLLECTION-----------------");
        for (Shoe shoe : my_collections) {
            if (shoe != null) {
                System.out.println(shoe.toString());
            }
        }
        System.out.println("--------------------------------------------");
    }

    // add data
    public void insert(Shoe data) {
        // check if the array is full
        if (count == my_collections.length) {
            System.out.println("List is already full");
            return;
        }
        // insert if not full
        my_collections[count] = data;
        count++; // increment the count
    }

    // search for data
    public int search(Shoe data) {
        // do search only if list is not empty
        if (count == 0) {
            System.out.println("List is Empty");
            return -1;
        }
        int index = 0;
        for (Shoe shoe : my_collections) {
            if (shoe == data) {
                System.out.println("Shoe data is found");
                return index;
            }
            index++;
        }
        return -1;
    }

    // delete data
    public Shoe delete(Shoe data) {
        // do delete if the list is not empty
        if (count == 0) {
            System.out.println("List is empty");
            return null;
        }
        int isFound = search(data);
        if (isFound == -1) {
            System.out.println("Cannot delete shoe. It is not on the list");
            return null;
        } else {
            Shoe shoe = my_collections[isFound];
            // delete the element at the given index and shift all the elements to the
            // left [1,2,3,4] -> delete 2 => [1,3,4,0]
            shiftLeftAllElements(isFound);
            count--;
            return shoe;
        }
    }

    private void shiftLeftAllElements(int index) {
        for (int i = index; i < count; i++) {
            my_collections[i] = my_collections[i + 1];
        }
    }

    // update data
    public void update(Shoe dataOld, Shoe dataNew) {
        int index = search(dataOld);
        // update if the list is not empty or data is found
        if (count > 0 && index > -1) {
            my_collections[index] = dataNew;
        }
    }
}
