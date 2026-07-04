public class datatype {
    public static void main(String[] args){
        //Integers --> byte, short, int, long
        byte b = 5; //decimal
        
        short s = 10;
        int i = 4000;
        long l = 3432___68_858;

        //Binary(2), Octal(8), Hexadecimal(16) number system
        //byte b = 0b101;   // binary(0-1) --> 0b keyword
        //byte b = 07;  // octal(0-7) --. use 0 before
        //byte b= 0XA;  // hexadecimal(0-15) --> 0-9, A,B,C,D,E,F

        //Real numbers
        float f = 10.5_4f;  // single precision
        //double d= 23.09878; // double precision --> standard way
        double d = 6.02__2e23; // scintific way  6.022 * 10^23

        //Charcters
        char c = 'a';   // 'a' -->integer --> binary --> store

        //Boolean
        boolean bool = false;
        
        System.out.println("Integer values --> " + b +  " , " + s + " , " + i + " , " + l);
        System.out.println("Floating values --> " + f +  " , " + d);
        System.out.println("Character values --> " + c);
        System.out.println("Boolean values --> " + bool);

    }
}
