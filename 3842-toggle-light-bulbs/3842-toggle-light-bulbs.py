class Solution(object):
    def toggleLightBulbs(self, bulbs):
        on=set()
        for i in bulbs:
            if i in on:
                on.remove(i)
            else:
                on.add(i)
        return sorted(on)