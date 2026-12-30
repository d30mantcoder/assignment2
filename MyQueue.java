public class MyQueue {
    private MyLinkedList stack = new MyLinkedList();


    public void enqueue(Student item){
        stack.addLast(item);
    }
    public Student dequeue(){
        return stack.removeFirst();
    }
    public Student peek(){
        return stack.getFirst();
    }
    public boolean isEmpty(){
        for(Student student : stack){
            if(student!=null) return false;
        }
        return true;
    }
    public int size(){
        return stack.size();
    }
}