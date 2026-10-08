import java.util.Arrays;

public class ArrayQueue {

    // Declare the required instance variables.
    // Since zero values are rejected, 0 will mean empty
    private int[] q;
    private int back = 0;
    // The front is always 0

    public ArrayQueue() {
        // Initialize the queue.
        q = new int[1];
    }

    public void enqueue(int value) {
        // Add a value to the back of the queue.
        if(back >= q.length) {
            q = Arrays.copyOf(q, q.length + 1); // Make some room, maintaining the existing values
        }
        q[back] = value;
        back++;
    }

    public int dequeue() {
        // Remove and return the value at the front.
        int removed = q[0]; // Save for return
        for(int i = 0; i < back - 1; i++) {
            q[i] = q[i + 1]; // Back-pedal everything down one
        }
        q[back - 1] = 0; // Clear the last element, as without this it is just duplicated
        back--; // Record that we moved back
        System.out.println(removed); // Output removed value to console
        return removed;
    }

    public boolean isEmpty() {
        return back == 0; // Back already tracks the number of things queued, so it's like the length
    }

    @Override
    public String toString() {
        // Return the current queue contents.
        return Arrays.toString(Arrays.copyOf(q, back)); // Only return the part of the array that is actually used
    }
}
