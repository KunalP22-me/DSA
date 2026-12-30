class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        int n = arr.length;

        for(int i = 0; i < n; i++) {
            if(map.containsKey(arr[i])) {
                map.put(arr[i], -1);
            }
            else {
                map.put(arr[i], i);
            }
        }

        int c = 0;

        for(int i = 0; i < n; i++) {
            if(map.get(arr[i]) != -1) {
                c++;

                if(c == k) return arr[i];
            }
        }

        return "";
    }
}
