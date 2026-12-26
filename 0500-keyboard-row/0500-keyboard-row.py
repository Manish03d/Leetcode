class Solution(object):
    def findWords(self, words):
        l1="qwertyuiop"
        l2="asdfghjkl"
        l3="zxcvbnm"
        res=[]
        for word in words:
            i=word.lower()
            if len(set(l1+i))==len(l1) or len(set(l2+i))==len(l2) or len(set(l3+i))==len(l3):
                res.append(word)
        return res