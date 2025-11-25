public class for_each {
    public static void main(String[] args) {
        int[] intarr=new int[]{1,2,4,5,6};
        int totalitem=intarr.length;
        int sum=0;
        for(int i: intarr) {
            sum+=i;
            System.out.println(i);
        }
        System.out.println(sum); //sum
        System.out.println(sum/totalitem); //average
        System.out.println(intarr.length); //length of array
    }
}
