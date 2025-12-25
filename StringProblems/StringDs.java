class StringDs{
    public static void main(String[] args) {
        String str = "Hello";
        for(int i=0; i<str.length();i++){
            System.out.println("Character at the position "+i+"is: "+str.charAt(i));
        }

        char[] chr = str.toCharArray();
        for(char ch:chr){
            System.out.println(ch);
        }

        System.out.println(new String(chr));
    }
}