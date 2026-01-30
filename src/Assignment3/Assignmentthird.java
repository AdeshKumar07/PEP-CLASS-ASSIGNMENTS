package Assignment3;

import java.util.*;

interface MyList<T> {
    void add(T ele);
    void insert(T ele, int idx);
    T get(int idx);
    void delete(int idx);
    int size();
    boolean isEmpty();
}

// Fixed: Added generic type <T> to interface implementation
class MyArrayList<T> implements MyList<T> {
    int size;
    int cap;
    Object[] arr;

    MyArrayList() {
        this.size = 0;
        this.cap = 1;
        this.arr = new Object[this.cap];
    }

    public void resize() {
        this.cap = this.cap * 2;
        Object[] temp = new Object[this.cap];
        for (int i = 0; i < this.size; i++) {
            temp[i] = this.arr[i];
        }
        this.arr = temp;
    }

    public void add(T ele) {
        if (this.size == this.cap) {
            this.resize();
        }
        this.arr[this.size++] = ele;
    }

    public void insert(T ele, int pos) {
        if (pos < 0 || pos > size) {
            throw new IndexOutOfBoundsException("Index  is out of bounds");
        }
        if (this.size == this.cap) {
            this.resize();
        }
        for (int i = this.size; i > pos; i--) {
            this.arr[i] = this.arr[i - 1];
        }
        this.arr[pos] = ele;
        this.size++;
    }

    public void delete(int pos) {
        if (pos < 0 || pos >= size) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        for(int i=pos; i<this.size-1;i++){
            this.arr[i]=this.arr[i+1];
        }
        this.size--;
    }

    public T get(int idx) {
        if (idx < 0 || idx >= size) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        return (T) this.arr[idx];
    }

    //size();
    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }
}
class MyLinkedList<T> implements MyList<T>{
    private static class Node<T>{
        T data;
        Node<T> next;
        Node(T data){
            this.data=data;
            this.next=null;
        }
    }
    private Node<T> head;
    private int size;

    MyLinkedList(){
        head=null;
        size=0;
    }
    public void add(T ele){
        Node<T> newNode=new Node<>(ele);
        if(head == null){
            head=newNode;
        }
        else{
            Node<T> temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
        size++;
    }

    public void insert(T ele,int idx){
        if(idx<0 || idx>size){
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        Node<T> newNode=new Node<>(ele);

        if(idx==0){
            newNode.next=head;
            head=newNode;
        }
        else{
            Node<T> temp=head;
            for(int i=0; i<idx-1; i++){
                temp=temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
        }
        size++;
    }

    public void delete(int idx){
        if(idx <0 || idx >= size){
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        if(idx ==0){
            head=head.next;
        }
        else{
            Node<T> temp=head;
            for(int i =0; i<idx-1 ; i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
        }
        size--;
    }

    public T get(int idx){
        if(idx < 0 || idx >=size){
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        Node<T> temp = head;
        for(int i=0;i<idx ; i++){
            temp=temp.next;
        }
        return temp.data;
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return size == 0;
    }




}


class Assignmentthird {
    public static void main(String[] args) {
        System.out.println("----Checking Operations on ArrayList----");
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(10);
        list.add(20);
        list.insert(15, 1);
        System.out.println("Size: " + list.size());
        System.out.println("Element at idx: "+list.get(1));
        System.out.println("ArrayList size: "+list.size());

        System.out.println("----Operation on LinkedList----");
        MyLinkedList<Integer> linkedList = new MyLinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.insert(15, 1);
        System.out.println("LinkedList Size: " + linkedList.size());
        System.out.println("Element at index 1: " + linkedList.get(1));
        linkedList.delete(1);
        System.out.println("After deletion, element at index 1: " + linkedList.get(1));


    }
}
