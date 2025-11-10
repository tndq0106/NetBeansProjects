/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package quiz;

/**
 *
 * @author mac
 */
class Link {
    int data;
    Link next;

    public Link() {
        this.data = 0;
        this.next = null;
    }

    public Link(int data) {
        this.data = data;
        this.next = null;
    }

    public void displayLink() {
        System.out.print(data + " ");
    }

    public void insert(Link head, int x) {
        Link newLink = new Link();
        newLink.data = x;
        newLink.next = null;

        if (head == null) {
            head = newLink;
        } else {
            Link current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newLink;
        }
    }

    public void printOdd(Link head) {
        Link current = head;
        while (current != null) {
            if (current.data % 2 != 0) {
                System.out.print(current.data + " ");
            }
            current = current.next;
        }
    }

    public void print(Link head) {
        Link current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }

    public void sort(Link head) {
        Link current = head;
        Link index = null;
        int temp;

        if (head == null) {
            return;
        } else {
            while (current != null) {
                index = current.next;
                while (index != null) {
                    if (current.data > index.data) {
                        temp = current.data;
                        current.data = index.data;
                        index.data = temp;
                    }
                    index = index.next;
                }
                current = current.next;
            }
        }
    }

    public void insertSorted(Link head, int x) {
        Link newLink = new Link();
        newLink.data = x;
        newLink.next = null;

        if (head == null) {
            head = newLink;
        } else {
            Link current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newLink;
        }
        sort(head);
    }
}

class LinkedListApp {
    public static void main(String[] args) {
        Link head = new Link();
        head.insert(head, 4);
        head.insert(head, 5);
        head.insert(head, 2);
        head.insert(head, 6);
        head.insert(head, 8);
        head.insert(head, 1);
        head.insert(head, 10);
        head.insert(head, 3);
        head.insert(head, 9);
        head.insert(head, 7);
        head.print(head);
        System.out.println();
        head.printOdd(head);
        System.out.println();
        head.sort(head);
        head.print(head);
        System.out.println();
        head.insertSorted(head, 11);
        head.print(head);
    }
}
