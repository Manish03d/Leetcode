class Solution(object):
    def isPrefixOfWord(self, sentence, searchWord):
        c=0
        for word in sentence.split():
            c+=1
            if word.startswith(searchWord):
                return c
        return -1
        