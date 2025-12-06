package util;

public class Pair<U, V> {
    U left;

    V right;

    public Pair(U left, V right) {
        this.left = left;
        this.right = right;
    }

    public U getLeft() {
        return left;
    }

    public void setLeft(U left) {
        this.left = left;
    }

    public V getRight() {
        return right;
    }

    public void setRight(V right) {
        this.right = right;
    }
}
