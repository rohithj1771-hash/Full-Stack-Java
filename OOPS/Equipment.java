class Equipment {
    int id;
    String name;
    int quantity;
    Equipment(int id,String name,int quantity){
        this.id=id;
        this.name=name;
        this.quantity=quantity;
     }
    void display(){
       System.out.println("id:"+id);
       System.out.println("name:"+name);
       System.out.println("quantity:"+quantity);
    }
}
