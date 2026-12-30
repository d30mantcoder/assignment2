public class testLinked {
  
  public static void main(String[] args) {
    MyLinkedList list = new MyLinkedList();
    // list.add(new Student("Add1"));
    // list.add(new Student("Add2"));
    // // Add works fine.
    // list.addFirst(new Student("AddFirst"));
    // // AddFirst works fine.
    // list.addLast(new Student("AddLast"));
    // // addLast works fine.
    // list.add(new Student("AddByIndex"), 1);
    // // add by index works fine.
    // list.set(new Student("Set"), 3);
    // // set works fine

    // list.showAll();
    // System.out.println("ADD-ers ended");
    
    // System.out.println();System.out.println();System.out.println();
    
    // System.out.println(list.get(2)); // Works great
    // System.out.println(list.getFirst());   // Works great
    // System.out.println(list.getLast());    // Works great
    
    // System.out.println("get-ters ended.");

    // System.out.println();System.out.println();System.out.println();

    // list.remove(2); //fine ,needs to delete Add1;
    // list.removeFirst(); //fine 
    // list.removeLast();  //fine

    // list.sort() //TO-DO

    // System.out.println(list.indexOf(new Student("AddLast"))); // Works fine.
    // System.out.println(list.lastIndexOf(new Student("AddLast"))); // Works fine.
    
    
    // list.showAll();
    for(int i=0;i<20;i++) list.add(new Student("Add"+i));

    for(Student i : list){
      System.out.println(i.getName());
    }
  }
}

