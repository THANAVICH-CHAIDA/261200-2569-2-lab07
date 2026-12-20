import java.util.List;
import java.util.Set;
public class Lab07 {
    public static void main(String[] args) {
        Set<String> mySet = new MySet<>();

        // 1. ทดสอบ add และห้ามซ้ำ
        System.out.println("add A: " + mySet.add("A"));     // true
        System.out.println("add B: " + mySet.add("B"));     // true
        System.out.println("add A ซ้ำ: " + mySet.add("A")); // false
        System.out.println("MySet: " + mySet);              // [A, B]
        System.out.println("size: " + mySet.size());        // 2

        // 2. ทดสอบ contains และ remove
        System.out.println("contains A: " + mySet.contains("A")); // true
        System.out.println("contains Z: " + mySet.contains("Z")); // false
        System.out.println("remove B: " + mySet.remove("B"));     // true
        System.out.println("MySet หลังลบ B: " + mySet);            // [A]

        // 3. ทดสอบ addAll, retainAll, removeAll
        mySet.addAll(List.of("B", "C", "D"));
        System.out.println("หลัง addAll [B, C, D]: " + mySet);    // [A, B, C, D]

        mySet.retainAll(List.of("A", "C", "Z"));
        System.out.println("หลัง retainAll [A, C, Z]: " + mySet); // [A, C]

        mySet.removeAll(List.of("A"));
        System.out.println("หลัง removeAll [A]: " + mySet);       // [C]

        // 4. ทดสอบ clear และ isEmpty
        mySet.clear();
        System.out.println("หลัง clear -> size: " + mySet.size() + ", isEmpty: " + mySet.isEmpty()); // 0, true
    }
}