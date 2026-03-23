import java.util.Scanner;
import java.util.Arrays;

public class Main{
    public static void main(String args[]){
        int[] array1 = new int[10];
        int[] array2 = {1,2,3,4,5};


        Arrays.fill(array1,100);
        Arrays.fill(array2, 2, 5,200);


        System.out.println("array1:" + Arrays.toString(array1));
        System.out.println("array2:" + Arrays.toString(array2));


        Scanner sc = new Scanner(System.in);
        System.out.println("请输入若干个整数,以-1结束：");
        int i = 0;
        boolean is_full = false;
        while(sc.hasNextInt()) {
            int num = sc.nextInt();
            if(num == -1) break;
            if(i < 10) {
                array1[i] = num;
                i++;
            }else {
                System.out.println("数组已满！");
                is_full = true;
                sc.nextLine();
                break;
            }
        }
        int[] validArray = Arrays.copyOf(array1, i);//此处可以自身复制，不需再额外定义辅助数组（自身复制前提是数组已经初始化）
        Arrays.sort(validArray);
        System.out.println("array1排序后:" + Arrays.toString(validArray));


        System.out.println("请输入要查找的元素:");
        int num_find = sc.nextInt();
        int position = Arrays.binarySearch(validArray, num_find);
        if(position >= 0){
            System.out.println("元素" + num_find + "在array1中的位置是:" + position);
        }else{
            System.out.println("元素" + num_find + "在array1中不存在");
        }


        int[] newArray1;
        int[] newArray2;
        int endIndex = Math.min(5,validArray.length);
        newArray1 = Arrays.copyOf(validArray,endIndex);
        int startIndex = Math.max(0,validArray.length - 5);
        newArray2 = Arrays.copyOfRange(validArray,startIndex,validArray.length);
        System.out.println("newArray1:" + Arrays.toString(newArray1));
        System.out.println("newArray2:" + Arrays.toString(newArray2));


        boolean is_equal = Arrays.equals(newArray1,newArray2);
        System.out.println("newArray1和newArray2是否相等:" + is_equal);
    }
}
