public class MoveHash {

    public static void main(String[] args) {

        String str = "Move#Hash#to#Front";

        int hashCount = 0;
        String result = "";

        for(char c : str.toCharArray()){

            if(c == '#')
                hashCount++;
            else
                result += c;
        }

        for(int i=0;i<hashCount;i++)
            System.out.print("#");

        System.out.println(result);
    }
}