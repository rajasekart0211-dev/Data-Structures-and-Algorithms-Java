class StringReverse{
    public static void main(String[] args) {
        String str = "Vanakkam Makkal";
        System.out.println(regReverse(str));
        System.out.println(reverse(str));    
    }

// This is the regular method but it is not preferrable as += creates the new string object in every iteration
    private static String regReverse(String str){
        String empty = "";
        for(int i=str.length()-1;i>=0;i--){
            empty += str.charAt(i);
        }
        return empty;
    }

// This is the inbuild method and creates objects only when sb and tostring() is called 
    private static String reverse(String str){
        StringBuilder sb = new StringBuilder();
        for(int i=str.length()-1;i>=0;i--){
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
}