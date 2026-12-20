import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
public class MySet<E> implements Set<E> { //เช็คว่าคลาสนี้จะทำตามกฎของ Set ให้ครบ
    private HashMap<E, Boolean> map = new HashMap<>();
    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object o) { //Object เป็นอะไรก็ได้ ไม่เหมือน E ที่จะล๊อคตอนสร้าง
        return map.containsKey(o);
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    @Override
    public Object[] toArray() { //ไม่ทำ
        return new Object[0];
    }

    @Override
    public <T> T[] toArray(T[] a) { //ไม่ทำ
        return null;
    }

    @Override
    public boolean add(E e) {
        if (!map.containsKey(e)) {
            map.put(e, true);
            return true;
        }
        return false;
    }

    @Override
    public boolean remove(Object o) { //Object เป็นอะไรก็ได้ ไม่เหมือน E ที่จะล๊อคตอนสร้าง
        if (map.containsKey(o)) {
            map.remove(o);
            return true;
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) { //รับกลุ่มของ List Set)
        return map.keySet().containsAll(c);
    }

    @Override
    public boolean addAll(Collection<? extends E> c) { //ใส่ ? extends E เข้าไป เพื่อให้เรารับกลุ่มของลูกได้
        boolean changed = false;
        for (E item : c) {
            if (add(item)) {
                changed = true;
            }
        }
        return changed; //คืนค่าบอกว่าเซตเปลี่ยนแปลงไหม
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return map.keySet().retainAll(c); //ไว้ทำIntersection เเล้ว return ว่าเปลี่ยนเเปลงมั้ย
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return map.keySet().removeAll(c);
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public String toString() {
        return map.keySet().toString();
    }
}