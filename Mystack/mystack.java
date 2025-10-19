public class mystack<E> {
    private static final int DEFAULT_SIZE = 3;
    private E[] elements;
    private int top;

    public mystack() {
        this(DEFAULT_SIZE);
    }

    public mystack(int initialCapacity) {
        elements = (E[]) new Object[initialCapacity];
        top = 0;
    }

    public void addItem(E item) {
        if (top == elements.length) {
            enlargeCapacity();
        }
        elements[top++] = item;
    }

    public E removeItem() {
        if (checkEmpty())
            throw new RuntimeException("Stack is empty!");

        E removed = elements[--top];
        elements[top] = null;
        return removed;
    }

    public E topElement() {
        if (checkEmpty())
            throw new RuntimeException("Stack is empty!");
        return elements[top - 1];
    }

    public boolean checkEmpty() {
        return top == 0;
    }

    public int countItems() {
        return top;
    }

    public String showStack() {
        if (checkEmpty()) {
            return "Stack is empty!";
        }
        StringBuilder sb = new StringBuilder("Stack elements (bottom → top): ");
        for (int i = 0; i < top; i++) {
            sb.append(elements[i]);
            if (i < top - 1) sb.append(", ");
        }
        return sb.toString();
    }

    private void enlargeCapacity() {
        int newSize = elements.length * 2;
        E[] newArray = (E[]) new Object[newSize];
        for (int i = 0; i < elements.length; i++) {
            newArray[i] = elements[i];
        }
        elements = newArray;
    }

    public static void main(String[] args) {
        mystack<String> s = new mystack<>(2);

        s.addItem("Hani");
        s.addItem("Jamhuuriya");
        s.addItem("Mogadishu");

        System.out.println(s.showStack());
        System.out.println("Top element: " + s.topElement());
        System.out.println("Count: " + s.countItems());

        s.removeItem();
        System.out.println("After remove: " + s.showStack());
    }
}