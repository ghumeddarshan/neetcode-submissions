class MyHashMap {

    ArrayList<Integer>keys;
    ArrayList<Integer>values;

    public MyHashMap() {
        this.keys=new ArrayList<Integer>();
        this.values=new ArrayList<Integer>();
    }
    
    public void put(int key, int value) {
        if(this.keys.contains(key))
        {
            Integer pos=this.keys.indexOf((Integer)key);
            this.values.add(pos,value);
            this.values.remove(pos+1);
        }
        else
        {this.keys.add(key);
        this.values.add(value);}
    }
    
    public int get(int key) {
        if(this.keys.contains(key))
        {
            int pos=this.keys.indexOf((Integer)key);
            return this.values.get(pos);
        }
        return -1;
    }
    
    public void remove(int key) {
        if(this.keys.contains(key))
        {
            Integer pos=this.keys.indexOf(key);
            this.keys.remove(this.keys.get(pos));
            this.values.remove(this.values.get(pos));
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */