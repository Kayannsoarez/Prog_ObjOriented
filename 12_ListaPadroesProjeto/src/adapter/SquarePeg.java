package adapter;

public class SquarePeg implements Peg {

    @Override
    public void insert(String str) {
        System.out.println("SquarePeg insert(): " + str);
    }
}
