class Solution(object):
    def reverseWords(self, s):
        res=""
        for i in s.split(" "):
            res += i[::-1]+" "
        return res.rstrip()