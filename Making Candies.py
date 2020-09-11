# Problem Link
# https://www.hackerrank.com/challenges/making-candies/problem?h_l=interview&playlist_slugs%5B%5D=interview-preparation-kit&playlist_slugs%5B%5D=search

#!/bin/python3

import math
import os
import random
import re
import sys

# Complete the minimumPasses function below.
def minimumPasses(m, w, p, n):
    candy = 0
    answer = math.ceil(n/(m*w));
    days = 0

    while(days < answer):
        if p > candy:
            daysNeeded = math.ceil((p-candy)/(m*w));
            candy += daysNeeded*m*w;
            days += daysNeeded

        available = candy//p;
        diff = abs(m-w);
        purchase = min(diff, available)

        if(m > w):
            w += purchase
        else:
            m += purchase
        
        rest = available-purchase;
        
        m += rest//2;
        w += rest-rest//2;

        candy -= (available*p)
        candy += m*w;
        days += 1

        requiredCandy = max(n-candy, 0);
        requiredDays = math.ceil(requiredCandy/(m*w));
        answer = min(answer, days+requiredDays)
    
    return answer

if __name__ == '__main__':
    # fptr = open(os.environ['OUTPUT_PATH'], 'w')
    mwpn = input("Enter four space separated positive integers\n").split()

    m = int(mwpn[0])

    w = int(mwpn[1])

    p = int(mwpn[2])

    n = int(mwpn[3])

    result = minimumPasses(m, w, p, n)
    print(result)
    # fptr.write(str(result) + '\n')

    # fptr.close()
