public class MyMinHeap {
    private MyArrayList stack = new MyArrayList();

    private void swap(int i, int j) {
        Student temp = stack.get(i);
        stack.set(stack.get(j),i);
        stack.set(temp,j);
    }
    private Student getParent(int i){
        return stack.get((int) (i-1)/2);
    }
    private void checkCompability(Student item){
        int index = stack.indexOf(item);
        if (index == -1) return;
        if(getParent(index).getAge()>item.getAge()){
            System.out.println("Swapped "+item.getAge()+" "+ getParent(index).getAge());
            swap(index,stack.indexOf(getParent(index)));
            checkCompability(getParent(index));
        }

        // while(index>0){
        //     int parentIndex=(index-1)/2;
        //     Student parent = stack.get(parentIndex);
        //     if (parent.getAge()<=item.getAge()) {
        //         break;
        //     }
        //     swap(index, parentIndex);
        //     index=parentIndex;
        // }
    }
    public void insert(Student item){
        stack.addLast(item);
        checkCompability(item);
    }
    public Student peek(){
        return stack.getFirst();
    }

    private Student getLeft(int index) {
        if (index*2+1>=stack.size()) {
            return null;
        }
        return stack.get(index*2+1);
    }
    private Student getRight(int index){
        if (index*2+2>=stack.size()) {
            return null;
        }
        return stack.get(index*2+2);
    }
    private void fixPosition(int index){
        // stack.set(Math.min(getRight(index).getAge(),getLeft(index).getAge()), index);
        Student right = getRight(index);
        Student left = getLeft(index);
        if(right==null && left == null){
            
        }
        else if(right==null || left.getAge()<right.getAge()){
            swap(index, index*2+1);
            fixPosition(index*2+1);
        }
        else if(left==null || left.getAge()>right.getAge()) {
            swap(index, index*2+2);
            fixPosition(index*2+2);
        }
    }
    public Student extractMin(){
        Student ans = peek();
        stack.set(null,0);
        fixPosition(0);

        return ans;
    }
    

    public boolean isEmpty(){
        return stack.size()==0;
    }
    public int size(){
        return stack.size();
    }
    
    public void showAll(){
        for(Student i : stack){
            if(i!=null)System.out.print(i.getAge()+" ");
        }
    }
}