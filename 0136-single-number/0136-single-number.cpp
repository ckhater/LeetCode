class Solution {
public:
    int singleNumber(vector<int>& nums) {
        unordered_set<int> seen;
        seen.insert(nums[0]);
        for(int i = 1; i < nums.size(); i++){
            if(!seen.count(nums[i])){
                seen.insert(nums[i]);
                // res = nums[i];
            }
            else{
                seen.erase(nums[i]);
            }
        }
        return *seen.begin();
    }
};