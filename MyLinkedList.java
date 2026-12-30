import java.util.Iterator;
public class MyLinkedList implements MyList
{

    public class MyNode{
        Student data;
        MyNode next=null;
        MyNode last=null;
        
        private MyNode(Student data){ //only one node
            this.data = data;

        }
    }
        public void showAll(){
            MyNode current = this.head;
            System.out.println("Size: " + size);
            for(int i=0;i<size;i++){
                System.out.println("#"+i);
                System.out.println(current.data.getName());
                if(current.last!=null){
                    System.out.println("Last:" + current.last.data.getName());
                    if(current.last.next!=current) {
                        System.out.println("\t\t\tERROR! node "+ (i-1) + " and "+ i + " not connected");
                    }
                }
                if(current.next!=null){
                    System.out.println("Next:" + current.next.data.getName());
                    // if (current.next.last!=current){
                    //     System.out.println("ERROR! current.next.last!=current");
                    // }

                }
                current = current.next;
                

            }
        }
        private MyNode head;
        private MyNode tail;
        private int size;
        public MyLinkedList(){ // whole list
            head=null;
            tail=null;
            size=0;
        }

        private MyNode getNode(int index){
            if(index <0 || index >=size ) return null;
            MyNode current = this.head;
            for(int i=0;i<index;i++){
                current= current.next;
            }
            return current;
        }
        private Student unlink(MyNode node){
            
            // if(node.next!=null) {
            //     node.last.next=node.next; 
            //     node.next.last=   
            // }else this.head = node.next;
        
        
            // if (node.last!=null) {
            //         node.next.last=node.last;
            // }else{
            //     this.tail=node.last;
            // }

            if(node.last!=null)node.last.next=node.next;
            else{  // Situation where node is first
                node.next.last = null;
                this.head = node.next;
            }
            if(node.next!=null)node.next.last=node.last;
            else{ // situation where node is last
                node.last.next = null;
                this.tail = node.last;
            }
            this.size--;
            return node.data;
        }
//idk why do i need this, although gemini told me to add this
        @Override
        public void add(Student item){
            MyNode newnode = new MyNode(item);
            if(this.head==null){
                this.head = newnode;
                this.head.next = newnode;
                this.tail = newnode;
                this.tail.last = newnode;
            }else{
                this.tail.next = newnode;
                newnode.last = this.tail;
                this.tail = newnode;
                
            }

            this.size++;
        }

        @Override
        public void set(Student item,int index){
            MyNode node = getNode(index);
            node.data = item;

        }
        @Override
        public void add(Student item, int index){
            MyNode node = getNode(index);
            MyNode newnode = new MyNode(item);
            newnode.next = node;
            
            if(node.last!=null){
                newnode.last = node.last;
                node.last.next = newnode;
            }
            if (node.next!=null) {
                node.last = newnode;
            }   
            size++;

        }
        
        @Override
        public void addFirst(Student item){
            MyNode newnode = new MyNode(item);
            if (this.size == 0) {
                size=1;
                this.head = newnode;
                this.tail = newnode;
            }
            newnode.next=this.head;
            this.head.last = newnode;

            this.head = newnode;
            size++;
        }

        @Override
        public void addLast(Student item){
            MyNode newnode = new MyNode(item);
            MyNode lastnode = this.tail;
            lastnode.next = newnode;
            newnode.last = lastnode;
            this.tail = newnode;
            size++;
        }
        // ADD-s work done. Works fine
        


        @Override
        public Student get(int index){
            return getNode(index).data;
        }
        
        @Override
        public Student getFirst(){
            return this.head.data;
        }

        @Override
        public Student getLast(){
            return this.tail.data;
        }

        @Override
        public Student remove(int index){
            return unlink(getNode(index));
        }

        @Override
        public Student removeFirst(){
            return remove(0);
        }

        @Override
        public Student removeLast(){
            return unlink(this.tail);
        }
        

        // TO-DO
        @Override
        public void sort(){
            // use selection sort?
            MyNode newHead;
            MyNode newTail;
            int AmountOfPlaced=0;
            for(int i=0;i<size;i++){
                // int min = newHead;
                for(int j=i+1;j<size;j++){
                    
                }
            }
        }


        @Override
        public int indexOf(Student item){
            MyNode node = this.head;
            for(int i=0;i<size;i++){
                if(node.data.getName().equals(item.getName())) return i;
                node = node.next;
            }
            return -1;
        }

        @Override
        public int lastIndexOf(Student item){
            MyNode node = this.tail;
            for(int i=size;i>-1;i--){
                if(node.data.getName().equals(item.getName())) return i-1;
                node = node.last;
            }
            return -1;
        }
    
    
        @Override
        public boolean exists(Student item){
            if(indexOf(item)!=-1) return true;
            return false;
        }  
        
        @Override
        public Student[] toArray(){
            Student[] result = new Student[size];
            MyNode node = this.head;
            for(int i=0;i<size;i++){
                result[i]= node.data;
                node=node.next;
            }
            return result;
        }

        @Override
        public void clear(){
            this.head=null;
            this.tail=null;
            this.size=0;
        }

        @Override
        public int size(){
            return this.size;
        }



        @Override
        public Iterator<Student> iterator() {
            return new Iterator<Student>() {
                private int cursor = 0;

          @Override
          public boolean hasNext(){
              return cursor < size;
          }

          @Override
          public Student next() {
            MyNode node = head;
              if (hasNext()) {
                for(int i=0;i<cursor;i++){
                   node = node.next; 
                }
                cursor++;
                return node.data;
              }
              return null;
              
          }
      };
    }
}
