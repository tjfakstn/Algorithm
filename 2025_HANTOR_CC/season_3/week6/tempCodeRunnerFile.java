
                    for(int j=i; j<n; j++) {
                        if(adjArr[j] == i+1) {
                            for(int k=i; k<j; k++) {
                                hasCircle[k] = 1;
                            }
                            circleCnt++;
                            break;
                        }