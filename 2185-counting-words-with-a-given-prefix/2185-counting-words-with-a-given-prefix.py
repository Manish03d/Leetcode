class Solution(object):
    def prefixCount(self, words, pref):
        c=0
        for word in words:
            if word.startswith(pref):
                c+=1
        return c