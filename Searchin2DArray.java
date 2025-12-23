public class Searchin2DArray{

    static int[] searchin2DArray(int[][] arr,int target){
        for(int i=0; i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                int ele=arr[i][j];

                if(ele==target){
                    return new int[]{i+1,j+1};
                }
            }
        }
        return new int[] {};

    }
    public static void main(String[] args) {
        int[][] arr={
            {22,4,2,5},
            {17,1},
            {22,5,43},
            {22,56}
        };
        int target=56;
        int[] result=searchin2DArray(arr, target);
        if(result.length!=0){
            System.out.printf("Element (%d) Found at row (%d) column (%d)",target,result[0],result[1]);
        }else{
            System.out.printf("Element (%d) not Found in Array",target);
        }
    }
}