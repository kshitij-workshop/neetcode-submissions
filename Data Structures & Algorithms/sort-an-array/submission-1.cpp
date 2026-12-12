class Solution {
public:
    vector<int> sortArray(vector<int>& nums) {
        priority_queue<int, vector<int>, greater<int>> q;

        for(int num : nums) {
            q.push(num);
        }

        int i=0;
        while(q.size() > 0) {
            nums[i] = q.top();
            q.pop();
            i++;
        }
        return nums;

    }
};