class DynamicArray{
    int capacity;
    int size;
    int[] arr;

    DynamicArray(int capacity){
        arr = new int[capacity];
        this.capacity = capacity;
        size = 0;
    }

    void display(){
        for(int i = 0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

// Function for inserting the new element

    boolean insert(int index, int element){
        if(index < 0 || index > size){
            System.out.println("Cannot insert : Invalid index");
            return false;
        }if(size >= capacity) {
            resize();
        }
        for(int i = size; i > index; i--){
            arr[i] = arr[i-1];
        }
        arr[index] = element;
        size++;
        return true;
        
    }

// Function for getting element at certain index

    int get(int index){
        if(index<0 || index >=size) {
            System.out.println("Cannot Get : Index does not exist");
            return -1;
        }
        return arr[index];
    }

// Function for replacing element at a particular index

    void set(int index, int element){
        if(index<0 || index >=size) {
            System.out.println("Cannot replace : Index does not exist");
            return;
        }
        arr[index] = element;
    }

// Function for deleting an element

    void delete(int index){
        if(index<0 || index >=size) {
            System.out.println("Cannot Delete : Index does not exist");
            return;
        }
        for(int i = index; i < size-1; i++){
            arr[i] = arr[i+1];
        }
        size--;
    }

// Function for searching an element

    int search(int element){
        for(int i = 0; i < size; i++){
            if(arr[i] == element){
                return i;
            }
        }
        return -1;
    }

// Function for resizing the array
    void resize(){
        capacity = 2*capacity;
        int[] newArr = new int[capacity];
        for(int i = 0; i < size; i++){
            newArr[i] = arr[i];
        }
        arr=newArr;
    }

// Main function
    public static void main(String[] args) {
        DynamicArray arr1 = new DynamicArray(5);

        System.out.println("=== INSERT FUNCTION TEST ===");
        arr1.insert(0, 10);
        arr1.insert(1, 20);
        arr1.insert(1, 15);
        arr1.insert(3, 25);
        arr1.insert(4, 30);
        arr1.insert(5, 35); // triggers resize()
        arr1.display(); // Expected: 10 15 20 25 30 35

        System.out.println("\n=== GET FUNCTION TEST ===");
        System.out.println("Element at index 2: " + arr1.get(2)); // Expected: 20

        System.out.println("\n=== SET TEST ===");
        arr1.set(2, 99);
        arr1.display(); // Expected: 10 15 99 25 30 35

        System.out.println("\n=== SEARCH FUNCTION TEST ===");
        System.out.println("Index of 99: " + arr1.search(99)); // Expected: 2
        System.out.println("Index of 100: " + arr1.search(100)); // Expected: -1

        System.out.println("\n=== DELETE FUNCTION TEST ===");
        arr1.delete(1); // deletes 15
        arr1.display(); // Expected: 10 99 25 30 35

        System.out.println("\n=== DELETE LAST INDEX TEST ===");
        arr1.delete(arr1.size - 1); // delete last element
        arr1.display(); // Expected: 10 99 25 30

        System.out.println("\n=== INVALID OPERATIONS TEST ===");
        arr1.get(99);    // invalid
        arr1.set(-1, 50); // invalid
        arr1.delete(99);  // invalid
        arr1.insert(99, 5); // invalid

        System.out.println("\n=== FINAL ARRAY ===");
        arr1.display();
    }
}