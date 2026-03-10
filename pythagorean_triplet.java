public class pythagorean_triplet {
    public static void main(String[] args) {
        for(int i=0; i<=20; i++){
            for(int j=i+1; j<=20; j++){
                for(int k=j+1; k<=20; k++){
                    if( (i*i + j*j ==k*k ) && (i!= j) && (j!= k) && (i!= j)){
                        System.out.println(i+" "+j+" "+k);
                    }
                }
            }
        }
    }  
}
