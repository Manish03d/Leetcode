class Solution(object):
    def countValidPrefixes(self, s):
        zeros=0
        ones=0
        count=0

        for char in s:
            if char=='0':
                zeros+=1
            else:
                ones+=1
            if abs(zeros-ones)<=1:
                count+=1

        return count