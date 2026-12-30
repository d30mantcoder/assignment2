import java.util.Iterator;
public class MyArrayList implements MyList
{
  private Student[] Students;
  private int length;
  private int currentLength; //last element's index + 1
  
  public MyArrayList(){
    Students=new Student[10];
    length=10;
    currentLength=0;
  }
  private void extendArray(){
    Student[] temp = Students;
    Students=null;
    Students = new Student[length*2];
    for(int i=0;i<length;i++){
      Students[i]=temp[i];
    }
    length*=2;
  }

  public void showAll(){
    for(int i=0;i<length;i++){
      if(Students[i]!=null)System.out.println(i+". "+ Students[i].getName());
    }
  } //used to test before making iterable
  @Override
  public void add(Student item){
    while(currentLength+1>=length) {
        extendArray();
    }
    Students[currentLength] = item;
    currentLength++;
  }

  @Override
  public void set(Student item,int index){

    if (index>length){
      System.out.println("Too big index");
    }
    else{
      while(currentLength+1>=length)extendArray();

      Students[index]=item;
      }
    }
  
  @Override
  public void add(Student item, int index){
    // set(item, index);
    if( currentLength+1>=length){
        extendArray();
    }
    while(index>=length)extendArray();

    for(int i=currentLength;i>index;i--){
      Students[i]=Students[i-1];
    }
    Students[index]=item;
    currentLength++;
  }

  
  @Override
  public void addFirst(Student item){
    for(int i=length-1;i>0;i--){
      if(Students[length-1]!=null) extendArray();
      Students[i]=Students[i-1];
    }
    Students[0]=item;
  }

  
  @Override
  public void addLast(Student item){
    if(currentLength+1>=length){
      extendArray();
    }
    Students[currentLength]=item;
    currentLength++;
  }

  
  @Override
  public Student get(int index){
    if(index<0 || index>(currentLength-1)) {
      return null;
    }
    return Students[index];
  }

  
  @Override
  public Student getFirst(){
    return Students[0];
  }
  
  @Override
  public Student getLast(){
    return Students[currentLength-1];
  }

  @Override
  public Student remove(int index) {
    if (index < 0 || index >= currentLength) {
        return null; 
    }

    Student removed = Students[index];

    for (int i = index; i < currentLength - 1; i++) {
        Students[i] = Students[i + 1];
    }

    currentLength--;
    Students[currentLength] = null;

    return removed;
}
  
  @Override
  public Student removeFirst(){
    return remove(0);
  }
  
  @Override
  public Student removeLast(){return remove(currentLength-1);}


  
  @Override
  public void sort(){
    for(int i=0;i<currentLength;i++){
      for(int j=0; j < currentLength-i-1;j++){
        if(Students[i].getAge() >Students[j].getAge()){
          Student temp = Students[i];
          Students[i]=Students[j];
          Students[j]=temp;
        }
      }
    }
  }
  

  
  @Override
  public int indexOf(Student item){
    int i=0;
    for(Student student : Students){
      if(student==item) return i;
      i++;
    }
    return -1;
  }

  @Override
  public int lastIndexOf(Student item) {
      for (int i = currentLength - 1; i >= 0; i--) {
          if (Students[i] == item || (Students[i] != null && Students[i].equals(item))) {
              return i;
          }
      }
      return -1;
  }
  
  @Override
  public boolean exists(Student item){
    for(Student student : Students){
      if(student==item)return true;
    }
    return false;
  }
  
  
  @Override
  public Student[] toArray() {
    Student[] result = new Student[currentLength];
    for (int i = 0; i < currentLength; i++) {
        result[i] = Students[i];
    }
    return result;
  }

  
  @Override
  public void clear(){
    Students=null;
    Students = new Student[10];
    currentLength=0;
    length=10;
  }
  
  @Override
  public int size(){
    return currentLength;
  }


@Override
  public Iterator<Student> iterator() {
      return new Iterator<Student>() {
          private int cursor = 0;

          @Override
          public boolean hasNext() {
              return cursor < currentLength;
          }

          @Override
          public Student next() {
              if (hasNext()) {
                  return Students[cursor++];
              }
              return null;
              
          }
      };
    }



  public static void main(String[] args) {}
  
}