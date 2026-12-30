# Assignment 2 — Logical Data Structures Specification

Implement `MyStack`, `MyQueue`, and `MyMinHeap` based on your previously implemented `MyArrayList` and `MyLinkedList`.
* **Constraint:** Do not use anything from `java.util.*` except `Iterator`.

## 1. `MyStack` (LIFO — Last In, First Out)

* **Recommended Backing Structure:** `MyLinkedList` or `MyArrayList` (both achieve $O(1)$ at the tail).
* **Required Methods:**
  * `push(Student item)` — add an element to the top.
  * `pop()` — remove and return the top element.
  * `peek()` — return the top element without removing it.
  * `isEmpty()` — return `true` if the stack has no elements.
  * `size()` — return the number of elements.

## 2. `MyQueue` (FIFO — First In, First Out)

* **Recommended Backing Structure:** `MyLinkedList` ($O(1)$ add to tail and $O(1)$ remove from head).
* **Required Methods:**
  * `enqueue(Student item)` — add an element to the back of the queue.
  * `dequeue()` — remove and return the front element.
  * `peek()` — return the front element without removing it.
  * `isEmpty()` — return `true` if the queue has no elements.
  * `size()` — return the number of elements.

## 3. `MyMinHeap` (Binary Min-Heap)

* **Recommended Backing Structure:** `MyArrayList` ($O(1)$ index access for parent/child calculations).
* **Index Formulas (0-based):**
  * `parent(i) = (i - 1) / 2`
  * `leftChild(i) = 2 * i + 1`
  * `rightChild(i) = 2 * i + 2`
* **Required Methods:**
  * `insert(Student item)` — add to the end and sift up (`heapifyUp`) to restore the heap property.
  * `extractMin()` — remove and return the root (minimum), move the last element to index `0`, and sift down (`heapifyDown`).
  * `getMin()` / `peek()` — return the minimum element without removing it.
  * `isEmpty()` — return `true` if the heap has no elements.
  * `size()` — return the number of elements.

## 4. Testing Checklist

* Verify normal operations for `MyStack`, `MyQueue`, and `MyMinHeap`.
* Verify edge cases:
  * Calling `pop()`, `dequeue()`, `extractMin()`, or `peek()` on an empty structure.
  * Operating on a structure with a single element.
  * Adding duplicate values.
  * Triggering array resizing in `MyMinHeap` (if backed by `MyArrayList`).




source : https://gemini.google.com/app/c290692da8786d63?hl=ru