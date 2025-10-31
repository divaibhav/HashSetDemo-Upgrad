import java.util.*;

public class DemoHashSet {
    public static void main(String[] args) {
        HashSet<Integer> hashSet = new HashSet<>();
        // add an element
        System.out.println("hashSet.add(10) = " + hashSet.add(10));
        System.out.println("hashSet.add(10) = " + hashSet.add(10));
        hashSet.add(5);
        hashSet.add(15);
        hashSet.add(525);
        hashSet.add(25);
        hashSet.add(51);
        System.out.println("hashSet = " + hashSet);
        Iterator<Integer> iterator = hashSet.iterator();
        while (iterator.hasNext()){
            //processing
            System.out.println(iterator.next());
        }
        for(Integer number : hashSet){
            //processing
            System.out.println(number);
        }

        System.out.println("hashSet.remove(100) = " + hashSet.remove(100));
        System.out.println("hashSet.remove(51) = " + hashSet.remove(51));

        System.out.println("hashSet.contains(5) = " + hashSet.contains(5));
        Object[] arr = hashSet.toArray();
        System.out.println("Arrays.toString(arr) = " + Arrays.toString(arr));
        Integer[] xyz = new Integer[1];
        Integer[] array1 = hashSet.toArray(xyz);
        System.out.println("Arrays.toString(array1) = " + Arrays.toString(array1));
        System.out.println("Arrays.toString(xyz) = " + Arrays.toString(xyz));

        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(20);
        arrayList.add(50);

        HashSet<Integer> temp = new HashSet<>(hashSet);

        boolean addAll = hashSet.addAll(arrayList);
        System.out.println("addAll = " + addAll);
        System.out.println("hashSet = " + hashSet);

        //System.out.println("hashSet.removeAll(arrayList) = " + hashSet.removeAll(arrayList));

        System.out.println("hashSet.retainAll(temp) = " + hashSet.retainAll(temp));
        System.out.println("hashSet = " + hashSet);

        System.out.println("temp = " + temp);
        var temp1 = hashSet;



    }
}
