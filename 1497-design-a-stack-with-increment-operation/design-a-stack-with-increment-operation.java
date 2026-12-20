class CustomStack {
    int st[];
    int values[];
    int idx;
    int maxSize;

    public CustomStack(int maxSize) {
        this.maxSize = maxSize;
        st = new int[maxSize];
        values = new int[maxSize];
        idx = -1;
        
    }
    
    public void push(int x) {
        if(idx == maxSize-1) {
            return;
        }
        idx++;
        st[idx] = x;
        
    }
    
    public int pop() {
        if(idx == -1) {
            return -1;
        }
        int res = st[idx] + values[idx];
        if(idx > 0) {
            values[idx-1] += values[idx];
        }
        values[idx] = 0;
        idx--;
        return res;
        
    }
    
    public void increment(int k, int val) {
        //This takes The 0(1) For Incrementing The Values In The Stack
        int newIdx = Math.min(k-1,idx);
        if(newIdx >= 0) {
            values[newIdx] += val;
        }
        
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */
//  class CustomStack {
//     int st[];
//     int idx;
//     int maxSize;
//     public CustomStack(int maxSize) {
//         this.maxSize = maxSize;
//         st = new int[maxSize];
//         idx = -1;
        
//     }
    
//     public void push(int x) {
//         if(idx == maxSize-1) {
//             return;
//         }
//         idx++;
//         st[idx] = x;
        
//     }
    
//     public int pop() {
//         if(idx == -1) {
//             return -1;
//         }
//         int val = st[idx];
//         idx--;
//         return val;
//     }
    
//     public void increment(int k, int val) {
//         int limit = Math.min(k,idx +1);
//         for(int i = 0; i< limit; i++) {
//             st[i] += val;
//         }
        
//     }
// }

