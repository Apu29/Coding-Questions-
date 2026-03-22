public class StringDemo {
    public static void main(String[] args) {

        //String literals
        String s1= "Hello";
        String s2 = "Hello";
        System.out.println(s1==s2);//true
        System.out.println(s1.equals(s2));//true

        //with help of new keyword
        String s3 = new String("Hello");
        String s4 = new String("Hello");
        System.out.println(s3==s4);//false - different memeory location
        System.out.println(s3.equals(s4));//true

        System.out.println(s1==s3);//false - different memory ocation
        System.out.println(s1.equals(s3));//true


        StringBuilder stringBuilder= new StringBuilder("Hello");
        stringBuilder.replace(1,2,"Java");
        System.out.println(stringBuilder);

        StringBuffer stringBuffer=new StringBuffer("Hello");
        stringBuffer.append(" ");
        stringBuffer.append("World");
        System.out.println(stringBuffer);

        String s = "Apoorva";
        String ss=s.concat(" Gajbhiye");
        System.out.println(s);
        System.out.println(ss);

    }
}

//String vs StringBuilder vs StringBuffer (Rearranged – Interview Style)
//Mutability: String is immutable (cannot change), while StringBuilder and StringBuffer are mutable (can be modified).
//Memory: String uses the String Constant Pool (heap), whereas StringBuilder and StringBuffer use heap memory for dynamic changes.
//Performance: StringBuilder is the fastest, StringBuffer is slower (due to thread safety), and String is the slowest (creates new objects).
//Thread Safety: StringBuffer is thread-safe (synchronized), while StringBuilder is not thread-safe.
//Usage: Use String for fixed data, StringBuilder for fast operations, and StringBuffer for multi-threaded environments.
