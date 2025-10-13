class DynamicArrays{

    //    Instances
    int[] arr;
    int size;
    int capacity;

    //    Constructor
    DynamicArrays(int capacity) {
        arr = new int[capacity];
        this.capacity = capacity;
        size = 0;
    }

    //    Insert function
    boolean insert(int index, int element) {

        if (size >= capacity) {
            resize();
        }
        if (index < 0 || index > size) {
            System.out.println("Invalid index no. : Cannot insert element at this index");
            return false;
        }

        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = element;
        size++;
        return true;

    }

    //    Delete function
    boolean delete(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid index no. : Index number does not exist!");
            return false;
        } else {
            for (int i = index; i < size - 1; i++) {
                arr[i] = arr[i + 1];
            }
            size--;
            return true;
        }
    }

    //    Set function
    boolean set(int index, int element) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid index no. : Cannot set element");
            return false;
        } else {
            arr[index] = element;
            return true;
        }
    }

    //    Get function
    int get(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid index no. : Cannot get element");
            return -9999;
        } else {
            return arr[index];
        }
    }

    //    Search function
    int search(int element) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == element) {
                System.out.println("Element found at the index no. " + i);
                return i;
            }
        }
        System.out.println("Element not found");
        return -9999;
    }

    //    Display function
    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

//    Resizing function
    void resize(){
        capacity = 2*capacity;
        int[] newarr = new int[capacity];
        for(int i = 0; i < size; i++){
            newarr[i] = arr[i];
        }
        arr = newarr;
    }

    //    Main class
    public static void main(String[] args) {
        DynamicArrays array1 = new DynamicArrays(5);

        array1.insert(0, 10);
        array1.insert(1, 20);
        array1.insert(1, 30);
        array1.insert(1, 40);
        array1.insert(1, 60);
        array1.insert(2, 80);
        array1.display();

        System.out.println(array1.capacity);

        array1.set(1, 100);
        array1.display();

        array1.search(100);

        System.out.println(array1.get(2));

        array1.delete(1);
        array1.display();
    }
}