class Solution(object):
    def maxIceCream(self, costs, coins):
        costs.sort()
        c=0
        sum=0
        for i in costs:
            if i+sum<=coins:
                sum+=i
                c+=1
        return c
        