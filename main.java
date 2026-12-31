
public class main {
  
  public static void main(String[] args) {
    MyMinHeap stack = new MyMinHeap();
    stack.insert(new Student("10",10));
    stack.insert(new Student("15",15));
    for(int i=0;i<7;i++){
      int num = (int) (Math.random()*100);
      stack.insert(new Student(""+num, num));
    }
     System.out.print("before "); stack.showAll();
     System.out.println();
    stack.extractMin();
    System.out.print("After "); stack.showAll();
  }
}

