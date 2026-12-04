public class CustomHashMap {

    static class Node {

        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    Node[] table = new Node[10];

    int hash(int key) {
        return Math.floorMod(key, 10);
    }

    void put(int key, int value) {

        int index = hash(key);

        Node temp = table[index];

        while (temp != null) {

            if (temp.key == key) {
                temp.value = value;
                return;
            }

            temp = temp.next;
        }

        Node newNode = new Node(key, value);

        newNode.next = table[index];

        table[index] = newNode;
    }

    Integer get(int key) {

        int index = hash(key);

        Node temp = table[index];

        while (temp != null) {

            if (temp.key == key) {
                return temp.value;
            }

            temp = temp.next;
        }

        return null;
    }

    void remove(int key) {

        int index = hash(key);

        Node temp = table[index];
        Node previous = null;

        while (temp != null) {

            if (temp.key == key) {

                if (previous == null) {
                    table[index] = temp.next;
                } else {
                    previous.next = temp.next;
                }

                return;
            }

            previous = temp;
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        CustomHashMap map = new CustomHashMap();

        map.put(1, 100);
        map.put(2, 200);

        System.out.println(map.get(1));
        System.out.println(map.get(2));

        map.remove(1);

        System.out.println(map.get(1));
    }
}