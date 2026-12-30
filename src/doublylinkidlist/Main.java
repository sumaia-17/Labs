package doublylinkidlist;

    public class Main {
        public static void main(String[] args) {
            doublylinkidlist<Integer> list = new doublylinkidlist<Integer>();

            // 1. الإضافة
            list.addFirst(7);
            list.addFirst(8);
            list.addFirst(5);
            list.addLast(6);
            list.addLast(2);
            list.addLast(1);
            list.removeFirst();
            list.removeLast();

            // 2. العرض والحجم
            System.out.println("List after adding:");
            list.display();
            System.out.println("Size: " + list.size());

            // 3. أول وآخر عنصر
            System.out.println("First element: " + list.getFirst());
            System.out.println("Last element: " + list.getLast());

            // 4. الحذف
            System.out.println("Removed First: " + list.removeFirst());
            System.out.println("Removed Last: " + list.removeLast());

            // 5. العرض بعد الحذف
            System.out.println("List after removing:");
            list.display();
            System.out.println("Final Size: " + list.size());
        }
    }

