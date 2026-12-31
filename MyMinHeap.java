public class MyMinHeap {
    private MyArrayList stack = new MyArrayList();

    private boolean swap(int i, int j) {
        if(j>=stack.size() || i>=stack.size() || i==-1 || j==-1) return false;
        Student temp = stack.get(i);
        stack.set(stack.get(j),i);
        stack.set(temp,j);
        return true;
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


    private void fixPosition(int index){
        System.out.println("Recursed, index = " + index);
        Student left = stack.get(2*index+1);
        Student right = stack.get(2*index+2);
        if(right!=null && left!=null){
            int leftval = left.getAge();
            int rightval = right.getAge();
            if (leftval > rightval){
                swap(index, 2*index+2);
                fixPosition(2*index+2);
            }else{
                swap(index, 2*index+1);
                fixPosition(2*index+1);
            }
        }
    }
    public Student extractMin(){
        Student ans = peek();
        swap(0, stack.size()-1);
        stack.removeLast();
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