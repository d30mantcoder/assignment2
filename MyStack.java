public class MyStack {
    private MyLinkedList stack = new MyLinkedList();


    public void push(Student item){
        stack.addFirst(item);
    }
    public Student peek(){
        return stack.getFirst();
    }
    public Student pop(){
        return stack.removeFirst();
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
