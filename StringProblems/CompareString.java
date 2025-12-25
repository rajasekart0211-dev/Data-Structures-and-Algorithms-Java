class ComapareString{
    public static void main(String[] args) {
        String str1 = "This is string one";
        String str2 = "This is string one";

        System.out.println(isSame(str1, str2));
    }
    private static boolean isSame(String s1, String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        for(int i=0; i<s1.length(); i++) {
            if(s1.charAt(i) != s2.charAt(i)){
                return false;
            }
        }return true;
    }
}