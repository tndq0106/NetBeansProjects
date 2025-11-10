/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mac
 */
import java.util.Random;

// --------------------------- Question 2 ------------------------- // 

class Array {
    private Integer nElems;
		private Long[] a;
		
    public Array(Integer maxElems) {
			a = new Long[maxElems];
		}

    public void randomInit(int numElements) {
      Random aRandom = new Random();
      nElems = numElements;
      for (int i = 0; i < nElems; i++) {
        a[i] = aRandom.nextLong() % 100000;
      }
    }
    
    public void bubbleSort() {
		Long temp;
		for (int out = 0; out < nElems-1; out++) {
			for (int in = 0; in < nElems-in-1; in++) {
				if (a[in] > a[in+1]) {
					temp = a[in];
					a[in] = a[out];
					a[out] = temp;
				}
			}
		}
	}

		public void selectionSort() {
			int min;
			for (int out=0; out < nElems-1; out++) {
				min = out;
				for (int in = out+1; in<nElems; in++) {
					if (a[in] < a[min])
						min = in;
				}
				
				long smallerNum = a[min];
				a[min] = a[out];
				a[out] = smallerNum;
			}
		}

		public void insertionSort() {
			int in = 0;
			Long temp = (long) 0;
			for (int out = 1; out < nElems; out++) {
				temp = a[out];
				in = out;
				while ((in > 0) && (a[in - 1] >= temp)) {
					a[in] = a[in - 1];
					--in;
				}
				a[in] = temp;
			}
		}

		public void inverse(Integer testNum) {
			Long[] inver = new Long[testNum];
			for (int i=0; i<nElems; i++) {
				inver[i] = a[nElems-i-1];
			}
			a = inver;
		}

		public void display() {
			for (int i = 0; i < nElems; i++) {
				System.out.print(a[i] + " ");
			}
			System.out.println("");
		}
}


class SortingAlgorithmsApp {
	public static void main(String[] args) {
			long startTime, endtime;
      Integer testNum = (Integer) 10000;
			Array arr;
			
			arr = new Array(testNum);
			
			// For question 2-b
			arr.randomInit(testNum);
			arr.selectionSort();
			// arr.inverse(testNum);

			// arr.display();
			System.out.println("Test case: " + testNum);
			
			// For question 2-a
			// Bubble sort
			// arr.randomInit(testNum); // Create random array for bubble sort 
			startTime = System.currentTimeMillis();
			arr.bubbleSort();
			endtime = System.currentTimeMillis();
			System.out.printf("Bubble Sort: %d ms\n", endtime - startTime);

			// Selection sort
			// arr.randomInit(testNum); // Create random array for bubble sort
			startTime = System.currentTimeMillis();
			arr.selectionSort();
			endtime = System.currentTimeMillis();
			System.out.printf("Selection Sort: %d ms\n", endtime - startTime);

			// Insertion sort
			// arr.randomInit(testNum); // Create random array for bubble sort
			startTime = System.currentTimeMillis();
			arr.insertionSort();
			endtime = System.currentTimeMillis();
			System.out.printf("Insertion Sort: %d ms\n", endtime - startTime);			
    }
}