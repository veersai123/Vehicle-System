//leetcode 49

class Solution {
public:
//  ["eat","tea","tan","ate","nat","bat"]
    vector<vector<string>> groupAnagrams(vector<string>& strs) {
        unordered_map<string,vector<string>>hm;
        for(string str:strs){
           int freq[26]={0};
           for(int i=0;i<str.length();i++){
               freq[str[i]-'a']++;
           }
           string key="";
           for(int i=0;i<26;i++){
                key+=to_string(freq[i])+"#";
           }
           hm[key].push_back(str);
        }
        vector<vector<string>>ans;
        for(auto &it:hm){
            ans.push_back(it.second);
        }
        return ans;
    }
};