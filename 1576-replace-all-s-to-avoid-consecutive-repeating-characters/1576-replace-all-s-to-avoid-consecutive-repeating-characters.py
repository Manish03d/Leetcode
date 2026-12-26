class Solution(object):
    def modifyString(self, s):
        res=""
        for i in range(0,len(s)):
            if s[i]=="?":
                if (i==0 or res[-1]!="a") and (i==len(s)-1 or s[i+1]!="a"):
                    res+="a"
                elif (i==0 or res[-1]!="b") and (i==len(s)-1 or s[i+1]!="b"):
                    res+="b"
                else:
                    res+="c"
            else:
                res+=s[i]
        return res