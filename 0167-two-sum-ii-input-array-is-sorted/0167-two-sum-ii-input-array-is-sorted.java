class Solution {
    public int[] twoSum(int[] numbers, int target) {
        // int i=0;
        // int j = numbers.length-1;

        // while(i<j){
        //     int sum = numbers[i]+numbers[j];

        //     if(sum == target){
        //         return new int[]{i+1,j+1};
        //     }else if(sum < target){
        //         i++;
        //     }else{
        //         j--;
        //     }
        // }
        // return new int[]{1,1};

        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0; i < numbers.length; i++){
            int val = target - numbers[i];
            if(map.containsKey(val)){
                return new int [] {map.get(val)+1 , i+1};
            }else{
                map.put(numbers[i] , i);
            }
        }
        return new int [0];
    }
}