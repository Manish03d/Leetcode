class Solution(object):
    def countPrefixes(self, words, s):
        c=0
        for word in words:
            if s.startswith(word):
                c+=1
        return c
        