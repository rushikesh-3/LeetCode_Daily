class Solution:
    def compress(self, chars: List[str]) -> int:
        n=len(chars)
        cnt=1
        res=[]
        for i in range(n-1):
            if chars[i]==chars[i+1]:
                cnt=cnt+1
            else:
                res.append(chars[i])
                if cnt>1:
                    res.extend(str(cnt))
                cnt=1
        
        res.append(chars[n-1])
        if(cnt>1):
            res.extend(str(cnt))

        for i in range(len(res)):
            chars[i]=res[i]
        return len(res)