public class testArray {
  
  public static void main(String[] args) {
    MyArrayList list = new MyArrayList();
    for(int i=0;i<20;i++) list.add(new Student("Add"+i));
    // list.set(new Student("Set"),2);
    // list.add(new Student("addByIndex"), 1);
    // list.add(new Student("addByIndex2"), 2);
    // list.addFirst(new Student("AddFirst"));
    // list.addLast(new Student("AddLast"));

    for(Student i : list){
        System.out.println(i.getName());
    }

    }
}

