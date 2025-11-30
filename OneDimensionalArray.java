public class OneDimensionalArray{

    public static void traverseArray(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.println("Array passed as arguments: "+a[i]);
        }
    }
      

    static void minArray(int a[]){
        int min = a[0];
        for(int i=1;i<a.length;i++){
            if(min>a[i]){
                min = a[i];
            }
        }
        System.out.println("Min no in an array: "+min);
    }

    public static int[] returningArray(){
        return new int[]{1,2};
    }

    public static void main(String args[]){

        //declaration, instantiation and initialization  
        int arr[] = {10,20,30,40};
        //traversing array   
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        //declaration and instantiation of an array
        String arr2[] = new String[3];
        //initialization
        arr2[0]="ashish";
        arr2[1] ="aman";
        arr2[2]="ankit";
        //traversing array   
        for(int i=0;i<arr2.length;i++){
            System.out.println("arr2 at index: "+ i +"->" + arr2[i]);
        }

        //traverse using for each loop
        for(String a : arr2){
            System.out.println("for each loop traversing: "+a);
        }

        //calling function contains array as argument
        System.out.println("calling function contains array as argument");
        traverseArray(arr);

        //calculate minNo from array
        minArray(arr);

        //passing an anonymous array
        traverseArray(new int[]{1,2,3,4,5});

        //returning array from method
        int newArr[] = returningArray();
        for(int i=0;i<newArr.length;i++){
            System.out.println("new array: "+newArr[i]);
        }
        
    }
}