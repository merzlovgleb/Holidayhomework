public class MyArrayListMain {
    public static void main(String[] args) {
        MyArrayList<Integer> myArrayList = new MyArrayList<>(18);
        System.out.println("Size: " + myArrayList.getSize());
        for (int i = 0; i < 18; i++) {
            myArrayList.add(i);
            System.out.println(myArrayList);
        }
        System.out.println("Size: " + myArrayList.getSize());
        System.out.println(myArrayList.get(9));
        myArrayList.remove(2);
        System.out.println(myArrayList);
    }
}



