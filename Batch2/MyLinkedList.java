public class MyLinkedList {
    Node head;
    Node tail;

    public MyLinkedList() {
        head = null;
        tail = null;
    }

    public void insert(Shoe data) {
        // create the node with the given data
        Node newNode = new Node(data);
        // check if the linked is empty
        if (head == null) {
            head = newNode; // assign the newnode to head
        } else {
            tail.next = newNode; // assign the tail.next to the newnode
        }
        tail = newNode; // update the tail
        System.out.println("New data is inserted");
    }

    public void search(Shoe data) {
        Node node = new Node(data); // node that contains the search data

        // check first if the linkedlist is empty
        if (head == null) {
            System.out.println("List is currently empty");
            return;
        }
        // check if the data to be search is found on the tail
        if (tail.data == node.data) {
            System.out.println("Shoe data is found on the List");
            return;
        }
        // traverse the list starting from the head node
        Node curr = head;
        while (curr.next != null) {
            // check if the current node data is equal to the node data
            if (curr.data == node.data) {
                System.out.println("Shoe data is found on the List");
                return;
            }
            curr = curr.next;
        }
        System.out.println("No shoe data is found!");
    }

    public void delete(Shoe data) {
        Node delete_node = new Node(data);
        // check first if the list is empty
        if (head == null) {
            System.out.println("Cannot delete any data! List is empty!");
            return;
        }

        // if the node containing the object to be deleted is the head
        if (head.data == delete_node.data) {
            head = head.next;
            return;
        }

        // traverse the list to find the node containing the object to be deleted
        Node curr = head;
        while (curr.next != null) {
            if (curr.next.data == delete_node.data) {
                // if the tail node contains the data to be deleted
                if (curr.next.next == null && curr.next.data == delete_node.data) {
                    curr.next = null;
                    tail = curr;
                } else {
                    Node temp = curr.next.next;
                    curr.next = temp;
                }
                System.out.println("Data is Deleted");
                return;
            }
            curr = curr.next;
        }
        System.out.println("Cannot Delete data! No shoe data is found!");
    }

    public void displayAllData() {
        Node curr = head;
        if (head == null) {
            System.out.println("List is empty");
        }
        System.out.println("--------------------- SHOE LIST --------------------");
        while (curr != null) {
            System.out.println(curr.data.toString());
            curr = curr.next;
        }
        System.out.println("----------------------------------------------------");
    }

}
