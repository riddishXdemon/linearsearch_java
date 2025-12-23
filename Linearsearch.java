public class Linearsearch{
    public static void main (String args[]){
        int[] a={23,4,33,6,2,4};
        int target=33;

        int position=linearsearch(a,target);
        if(position!=-1){
            System.out.printf("Element (%d) Found at Index (%d)",target,position);
        }else{
            System.out.printf("Element (%d) not Found in Array",target);
        }
    }
    static int linearsearch(int[] arr, int target){
        if(arr.length==0){
            return -1;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }

}