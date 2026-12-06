class TimeMap {

    class Entity{
        int timestamp;
        String value;
        Entity(String value,int timestamp){
            this.value=value;
            this.timestamp=timestamp;
        }
    }

    HashMap<String,ArrayList<Entity>> map;
    public TimeMap() {


        map = new HashMap<>();
        // Class Entry{
        //     int timestamp;
        //     String value;
        //     Entry(String value,int timestamp){
        //         this.value=value;
        //         this.timestamp=timestamp;
        //     }
        // }

        // HashMap<String,ArrayList<Entry>> map;

        // HashMap<String,ArrayList<Entry>> map=new HashMap<>();

        // TimeMap(){
        //     map=new HashMap<>();
        // }

    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<Entity>());
        map.get(key).add(new Entity(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }
        String result="";
        ArrayList<Entity> suj=map.get(key);
        int i=0,j=suj.size()-1;
        while(i<=j)
        {
            int mid=i+(j-i)/2;
            Entity entity=suj.get(mid);
            if(entity.timestamp==timestamp)
            {
                return entity.value;
            }
            else if(entity.timestamp<timestamp)
            {
                i=mid+1;
                result=entity.value;
            }
            else{
                j=mid-1;
                // result=entity.value;
            }
        }
        return result;
    }
}
