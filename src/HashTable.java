public class HashTable {
    private static class Node {
        int id;
        String name;
        double grade;
        Node next;
        public Node(int id, String name, double grade, Node next) {
            this.id = id;
            this.name = name;
            this.grade = grade;
            this.next = null;
        }
    }
    private Node [] table;
    public HashTable(int size) {
        table = new Node [size];
    }
    private int hash(int id){
        return Math.abs(id)%table.length;
    }
    private void set(int id,String name,double grade){
        int index = hash(id);
        Node current = table[index];
        while(current!=null){
            if(current.id==id){
                current.name=name;
                current.grade=grade;
            }
            current=current.next;
        }
    }
}
