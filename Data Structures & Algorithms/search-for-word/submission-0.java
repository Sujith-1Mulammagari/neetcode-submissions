// class node {

//     int a;
//     int b;

//     public node(int a,int b) {

//         this.a=a;
//         this.b=b;

//     }
// }
class Solution {

    // HashSet<node> set=new HashSet<>();

    public boolean search(int i, int a, int b, char[][] board,String word,boolean[][] check) {

        // if()

        if(i==word.length()) {
            return true;
        }

        if(a+1<board.length) {
            // node n=new node(a+1,b);
            // if(!set.contains(node(a+1,b))) {
            if(!check[a+1][b]) {
                // set.add(node(a+1,b));
                // node n=new node(a+1,b);
                // set.add(n);
                if(board[a+1][b]==word.charAt(i)) {
                    // return search(i+1,a+1,b,board,word);
                    check[a+1][b]=true;
                    if(search(i+1,a+1,b,board,word,check)) {
                        return true;
                    }
                    check[a+1][b]=false;
                    // search(i+1,a+1,b,board,word,check);
                }
                // set.remove(n);
            }
        }
        if(b+1<board[0].length) {
            // if(board[a][b+1]==word.charAt(i)) {
            //     return search(i+1,a,b+1,board,word,check);
            //     // search(i+1,a,b+1,board,word,check);
            // }
            // if(!set.contains(node(a,b+1))) {
            if(!check[a][b+1]) {
                // set.add(node(a+1,b));
                // node n=new node(a,b+1);
                // set.add(n);
                if(board[a][b+1]==word.charAt(i)) {
                    check[a][b+1]=true;
                    // return search(i+1,a+1,b,board,word,check);
                    if(search(i+1,a,b+1,board,word,check)) {
                        return true;
                    }
                    check[a][b+1]=false;
                    // search(i+1,a+1,b,board,word,check);
                }
                // set.remove(n);
            }
        }
        if(b>0) {
            // if(board[a][b-1]==word.charAt(i)) {
            //     return search(i+1,a,b-1,board,word,check);
            //     // search(i+1,a,b-1,board,word,check);
            // }
            // if(!set.contains(node(a,b-1))) {
            if(!check[a][b-1]) {
                // set.add(node(a+1,b));
                // node n=new node(a,b-1);
                // set.add(n);
                if(board[a][b-1]==word.charAt(i)) {
                    // return search(i+1,a+1,b,board,word,check);
                    check[a][b-1]=true;
                    if(search(i+1,a,b-1,board,word,check)) {
                        return true;
                    }
                    check[a][b-1]=false;
                    // search(i+1,a+1,b,board,word,check);
                }
                // set.remove(n);
            }
        }
        if(a>0) {
            // if(board[a-1][b]==word.charAt(i)) {
            //     return search(i+1,a-1,b,board,word,check);
            //     // search(i+1,a-1,b,board,word,check);
            
            // if(!set.contains(node(a-1,b))) {
            if(!check[a-1][b]) {
                // set.add(node(a+1,b));
                // node n=new node(a-1,b);
                // set.add(n);
                if(board[a-1][b]==word.charAt(i)) {
                    // return search(i+1,a+1,b,board,word,check);
                    check[a-1][b]=true;
                    if(search(i+1,a-1,b,board,word,check)) {
                        return true;
                    }
                    check[a-1][b]=false;
                    // search(i+1,a+1,b,board,word,check);
                }
                // set.remove(n);
            }
        }
        
        return false;

    }

    public boolean exist(char[][] board, String word) {

        boolean[][] check=new boolean[board.length][board[0].length];
        
        for(int a=0;a<board.length;a++) {
            
            for(int b=0;b<board[0].length;b++) {

                if(board[a][b]==word.charAt(0)) {

                    // node k=new node(a,b);
                    // set.add(k);
                    // set.add(node(a,b));
                    check[a][b]=true;
                    if(search(1,a,b,board,word,check)) {
                        return true;
                    }
                    check[a][b]=false;
                    // set.remove(node(a,b));
                    // set.remove(k);
                }
            }
        }

        return false;
    }
}
