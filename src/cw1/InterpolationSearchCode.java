package cw1;

public class InterpolationSearchCode {
	public static void main(String args[]) {
		int arr[] = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
		int index = interpolationSearch(arr,0,arr.length-1,70);
		if (index!=-1) {
			System.out.println("Element found at array index "+index+".");
		}
		else {
			System.out.println("Element was not found in the array.");
		}
	}
	public static int interpolationSearch(int arr[], int start, int end, int key) {
		int pos;
		if (start<end&&key>=arr[start]&&key<=arr[end]) {
			pos = start + (key-arr[start])*(end-start)/(arr[end]-arr[start]);
			if (key==arr[pos]) {
				return pos;
			}
			if (key>arr[pos]) {
				return interpolationSearch(arr,pos+1,end,key);
			}
			if (key<arr[pos]) {
				return interpolationSearch(arr,start,pos-1,key);
			}
		}
		return -1;
	}
}
