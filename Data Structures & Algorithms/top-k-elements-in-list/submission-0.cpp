class Solution {
public:
    vector<int> topKFrequent(vector<int>& nums, int k) {
        unordered_map<int, int> map;

        for(int num : nums) 
            map[num]++;

        vector<int>res;
        priority_queue<pair<int, int>, vector<pair<int,int>>, greater<pair<int, int>>> heap; 

        for(const auto &[num, freq] : map) {
            heap.push({freq, num});
            if(heap.size() > k)
                heap.pop();
        }

        while(heap.size() > 0) {
            res.push_back(heap.top().second);
            heap.pop();
        }

        return res;
    }
};
