package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("Arwa");
        slist.addFirst("Alanood");
        slist.addFirst("Safa");
        slist.addFirst("Batool");
        slist.addLast("Shahad");
        slist.addLast("Aisha");
        System.out.println(slist.getFirst());//batool
        System.out.println(slist.getLast());//aisha
        slist.removeFirst();
        slist.removeLast();
        slist.display();









    }


}