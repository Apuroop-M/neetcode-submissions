class DynamicArray {
    int arraylist [];
        int size =0;
        int capacity = 0;

    public DynamicArray(int capacity) {
        this.capacity = capacity;
        arraylist = new int[capacity];
    }

    public int get(int i) {
        return arraylist[i];

    }

    public void set(int i, int n) {
        arraylist[i] = n;
    }

    public void pushback(int n) {
        if(this.size == capacity ){
          resize();}  
        arraylist[this.size] = n;
        size++;
    }

    public int popback() {
        int lastelement = arraylist[this.size -1];
        size--;
        return  lastelement;


    }

    private void resize() {
    
        capacity = capacity * 2;
        int newarray[] = new int[capacity];
        for(int i =0; i!=size;i++){
            newarray[i]= arraylist[i];
        }
        arraylist = newarray;



    }

    public int getSize() {
            return size;
    }
    public int getCapacity() {
        return capacity;


    }
}
