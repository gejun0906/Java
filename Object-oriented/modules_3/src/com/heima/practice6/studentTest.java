package com.heima.practice6;

public class studentTest {
    public static void main(String[] args) {
        students[] arr = new students[3];

        students st1 = new students(1, "zc", 20);
        students st2 = new students(2, "zzw", 19);
        students st3 = new students(3, "gqy", 20);

        arr[0] = st1;
        arr[1] = st2;
        arr[2] = st3;
        students st4 = new students(4, "lm", 21);

        //添加新成员
        if(contians(arr, st4.getId())){
            System.out.println("重复");
        }else{
            int count = getCount(arr);
            if(count == arr.length){
                students[] newArr = creatArr(arr);
                newArr[count] = st4;
                printArr(newArr);
            }else{
                arr[count] = st4;
                printArr(arr);
            }
        }

        //删除对象
        int i = getIndex(arr, 4);
        if(i >= 0){
            arr[i] = null;
            printArr(arr);
        }else{
            System.out.println("id不存在，删除失败");
        }

        //年龄加1
        int j = getIndex(arr, 2);
        if(j >= 0){
            students stu = arr[j];
            int newAge = stu.getAge();
            stu.setAge(newAge);
            printArr(arr);
        }else{
            System.out.println("不存在");
        }
    }

    public static boolean contians(students[] arr, int id){
        for (int i = 0; i < arr.length; i++) {
            students stu = arr[i];
            int sid = stu.getId();
            if(stu != null){
                if(sid == id){
                    return true;
                }
            }
        }
        return false;
    }

    public static int getCount(students[] arr){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] != null){
                count++;
            }
        }
        return count;
    }

    public static students[] creatArr(students[] arr){
        students[] newArr = new students[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }

    public static void printArr(students[] arr){
        for (int i = 0; i < arr.length; i++) {
            students stu = arr[i];
            if(stu != null){
                System.out.println(stu.getId() + stu.getName() + stu.getAge());
            }
        }
    }

    public static int getIndex(students[] arr, int id){
        for (int i = 0; i < arr.length; i++) {
            students stu = arr[i];
            if(stu != null){
                int sid = stu.getId();
                if(sid == id){
                    return i;
                }
            }
        }
        return -1;
    }
}

