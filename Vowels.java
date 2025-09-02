class Vowels{
    public static void main(String[] args){
        String str ="Rajkumar is good";
        String str1=" ";
        String conso ="";
        int vowels =0;
        int consonants1=0;
        str=str.toLowerCase();
       for(int i=0;i<=str.length()-1;i++){
        char ch = str.charAt(i);
        if(ch >='a' && ch<='z'){
        if (ch=='a'|| ch =='A'||ch=='e'|| ch =='E'|| ch=='i'|| ch =='I'|| ch=='o'|| ch=='O'|| ch=='u'|| ch =='U'){
            str1=str1+ch;
            vowels++;
        }
        else{
            conso =conso+ch;
            consonants1++;
        }
    }
    
    }
        System.out.println(str1);
        System.out.println(conso);
        System.out.println(vowels);
        System.out.println(consonants1);



        }
        
                
    }