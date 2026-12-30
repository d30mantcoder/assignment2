public interface MyList extends Iterable<Student>{
    void add(Student item);
    void set(Student item, int index);
    void add(Student item, int index); //whats the point of this?
    void addFirst(Student item);
    void addLast(Student item);
    Student get(int index);
    Student getFirst();
    Student getLast();
    Student remove(int index); // why is it Student, not void ???? Skip
    Student removeFirst();
    Student removeLast();
    void sort(); // or void sort(Comparator<Student> cmp);
    int indexOf(Student item);
    int lastIndexOf(Student item); // ??????
    boolean exists(Student item);
    Student[] toArray(); // ???
    void clear();
    int size();
} // used claude to write down this

    