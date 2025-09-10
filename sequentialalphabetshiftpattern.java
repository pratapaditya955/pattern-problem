public class sequentialalphabetshiftpattern {
 public static void main(String[]ar){
    int i,j,k=1,o=1;
    char c,f=65,d=69;
    for(i=0;i<5;i++){
    for(c=d;c>=65+i;c--){
        System.out.print(c);
    }
    d+=1;
    System.out.print("\n");
}
 }
}
