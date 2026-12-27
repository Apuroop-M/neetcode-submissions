class DynamicArray {
    int UnderneathArray[];
    int capacity;
    int size;
// constructor
    public DynamicArray(int capacity) {
        if(capacity>0){
            this.capacity = capacity;
        this.UnderneathArray = new int [this.capacity];}
        

    }

    public int get(int i) {
    //Underneath arraylist it is array
    return UnderneathArray[i];

    }

    public void set(int i, int n) {
        UnderneathArray[i] = n;

    }

    public void pushback(int n) {
        if(size == capacity){
            resize();
            this.UnderneathArray[size] = n;
            size++;
        }
        else{
            UnderneathArray[size] = n;
            size++;
        }

    }

    public int popback() {
        int temp = UnderneathArray[size -1];
        size--;
        return temp;
    }

    private void resize() {
        int temp[] = new int[2*capacity];
        this.capacity= 2*capacity;
        for(int k =0;k < size;k++){
           temp[k] =this.UnderneathArray[k];
        }
        this.UnderneathArray = temp;

    }

    public int getSize() {
return this.size;
    }

    public int getCapacity() {
return this.capacity;
    }
}
