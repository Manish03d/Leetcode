class Solution(object):
    def scoreValidator(self, events):
        score=0
        counter=0
        for string in events:
            if string=="W":
                counter+=1
                if counter>=10:
                    break
            else:
                if len(string)==2:
                    score+=1
                else:
                    score+=int(string)
        return [score,counter]  