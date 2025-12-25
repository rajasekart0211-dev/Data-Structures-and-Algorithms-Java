class Array{
    int capacity;
    int size;
    int[] arr;

    Array(int capacity){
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
            System.out.println("Cannot insert : Array Full");
            return false;
        }else{
            for(int i = size; i > index; i--){
                arr[i] = arr[i-1];
            }
            arr[index] = element;
            size++;
            return true;
        }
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

// Main function
    public static void main(String[] args) {
        Array arr1 = new Array(5);

        System.out.println("---- INSERT FUNCTION TEST ----");
        arr1.insert(0, 10);
        arr1.insert(1, 20);
        arr1.insert(1, 15);
        arr1.insert(3, 25);
        arr1.display(); // OUTPUT : 10 15 20 25

        System.out.println("\n---- GET FUNCTION TEST ----");
        System.out.println("Element at index 2: " + arr1.get(2)); // OUTPUT : 20

        System.out.println("\n---- SET TEST ----");
        arr1.set(2, 99);
        arr1.display(); // OUTPUT : 10 15 99 25

        System.out.println("\n---- SEARCH FUNCTION TEST ----");
        System.out.println("Index of 99: " + arr1.search(99)); // OUTPUT : 2
        System.out.println("Index of 50: " + arr1.search(50)); // OUTPUT : -1

        System.out.println("\n---- DELETE FUNCTION TEST ----");
        arr1.delete(1); // DELETES 15
        arr1.display(); // OUTPUT : 10 99 25

        System.out.println("\n---- FINAL ARRAY ----");
        arr1.display();
    }
}