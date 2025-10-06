import java.util.ArrayList;
import java.util.Scanner;
class XmlObject {
    public String Key;
    public ArrayList<Object> Value = new ArrayList<>();
    
}
class StringScanner {
    private String input;
    private Integer index;

    StringScanner(String inp) {
        input = inp;
        index = -1;
    }
    public char charAt() {
        return input.charAt(index);
    }
    public char showNextChar(){
        return input.charAt((index)+ 1);
    }
    public char showNextChar2(){
        return input.charAt((index)+ 2);
    }
    
    public char nextChar() {
        return input.charAt(++index);
    }

    public void moveBack() {
        index--;
    }

    public void moveForward() {
        index++;
    }

    public void resetIndex() {
        index = -1;
    }

    public Boolean hasNext() {
        return (index < (input.length() - 1));
    }

}
public class ParseXml {
    public static String keyReader (StringScanner key){
        StringBuilder sb = new StringBuilder();
        char ch = key.nextChar();
        while(ch != '>'){
            sb.append(ch);
            ch = key.nextChar();
        }
        sb.append(ch);
        String key1 = sb.toString();
        String theKey = (key1).substring(1,key1.length()-1);
        return theKey;
    }
    public static String endKeyReader (StringScanner endkey ){
        StringBuilder sb = new StringBuilder();
        char ch = endkey.nextChar();
        while(ch != '>'){
            sb.append(ch);
            ch = endkey.nextChar();
        }
        sb.append(ch);
        String endKey1 = sb.toString();
        String theendKey = (endKey1).substring(2,endKey1.length()-1);
         /* if(endKey1.charAt(1)!= '/'){
            return "0";
        }
        if(theendKey != startKey){
            return "0";
        }  */
        return theendKey;
    }
    public static boolean doublecheck(String s){
        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    public static boolean checkvalue (String s){
        if(s.equals("true")||s.equals("false")){
            return true;
        }else if (s.isEmpty()){
            return true;
        }else if(doublecheck(s)) {
            return true;
        }else if(s.startsWith("\"") && s.endsWith("\"") ){
            return true;
        }else{
            return false;
        }
    }
    public static char getprevchar (StringScanner myString){
        myString.moveBack();
        char c = myString.charAt();
        myString.moveForward();
        return c;
    } 
    public static char getprevchar2 (StringScanner myString){
        myString.moveBack();
        myString.moveBack();
        char c = myString.charAt();
        myString.moveForward();
        myString.moveForward();
        return c;
    } 

    public static String StringReader(StringScanner myString){
        StringBuilder sb = new StringBuilder();
        char ch = myString.nextChar();
        sb.append(ch);
        char t = ' ';
        char t1 = ' ';
        ch = myString.nextChar();
        while((ch != '\"') || (t) == ('\\')){
            if ((ch == '<' || ch == '>') && (t != '\\')) {
                throw new Error("Invaliddd");
            }
            
            sb.append(ch);
            t1 = t;
            t = ch;
            ch = myString.nextChar();
            //t =getprevchar(myString);
            //char t1 = getprevchar2(myString);
            if(t == '\\' && t1 =='\\'){
                t = ' ';
            }
        }
        sb.append(ch);
        return sb.toString();
    }
    
    public static String otherValueReader(StringScanner myString){
        StringBuilder sb = new StringBuilder();
        char ch = ' ';
        while(myString.showNextChar() != '<'){
            ch = myString.nextChar();
            sb.append(ch);
        }
        String s = sb.toString();
        return s;
    }
    public static String ValueReader(StringScanner myString){
        char c = myString.showNextChar();
        String s;
        switch (c) {
            case '\"':
                s = StringReader( myString);
                break;
            default:
                s = otherValueReader(myString);
            break;
        }
/*         if(s.equals(false)||s.equals(true)){
            
        }else{

        }*/
        if(checkvalue(s)){
            return s;
        }else{
            //alan bekham inja exception bede chika konm khob
            throw new Error("invaliddd");
        }
    }

    public static XmlObject xmlReader(StringScanner myString) {
        XmlObject myXml = new XmlObject();
        String s = "";
        myXml.Key = keyReader(myString);

        //char c = myString.showNextChar();
        while (myString.hasNext()){
            char c = myString.showNextChar();
            if(c == '<'){
                char c1 = myString.showNextChar2();
                if(c1 == '/' ){
                    String  sEnd = endKeyReader(myString);
                    if(myXml.Key.equals(sEnd)){
                        if (myXml.Value.size() == 0) {
                            myXml.Value.add(null);
                        }

                        return myXml;
                    }else{
                        throw new Error ("invaliddd");
                    }
                } else {
                    XmlObject o = xmlReader(myString); 
     
                    int k = myXml.Value.size();
                    for (int i = 0; i < k; i++) {
                        XmlObject obj = (XmlObject)myXml.Value.get(i);
                        if (obj.Key.equals(o.Key)) {
                            obj.Value.addAll(o.Value);
                            o = null;
                        }
                    }

                    if (o != null)
                        myXml.Value.add(o);
                }
                //continue;
            }else{
                s = ValueReader(myString);
                myXml.Value.add(s);
                /*String sEnd = endKeyReader(myString);
                return myXml;*/
            }
        }

        if (myXml.Value.size() == 0) {
            myXml.Value.add(null);
        }

        return myXml;
    }

    public static int counter(XmlObject myxml){
        int kounter = 1;
        //int kounter2 = 0;
        if (myxml.Value.size() == 0){
            kounter++;
            return kounter;
        }

        int n = myxml.Value.size();
        for (int i = 0; i < n; i++) {
            if (myxml.Value.get(i) instanceof XmlObject) {
                XmlObject x = (XmlObject)myxml.Value.get(i);
                
                kounter = kounter + counter(x);
            } else {
                kounter++;
            }
        }

        return kounter;
    }

    /*public static int counter2(XmlObject myxml){
        int n = 0;
        if(!(myxml.Value.isEmpty())){
            if(myxml.Value.get(0) instanceof XmlObject){
                String s = ((XmlObject)myxml.Value.get(0)).Key;
                int k = myxml.Value.size();
                for (int i = 1; i < k; i++) {
                    if(s.equals(((XmlObject)myxml.Value.get(i)).Key)){
                        n++;
                    }
                    
                }
            }
        }
        return n;
    }*/

    public static void main(String[] args) throws Exception {
        //StringBuilder sb0 = new StringBuilder();
        Scanner sc = new  Scanner(System.in);
        //String mainXml = sc.nextLine();
        String string = "";
         while(sc.hasNextLine())
        {
            String s = sc.nextLine().trim();
            string += s;
        }
        String mainXml = string;  
        sc.close(); 
        try{
        StringScanner xml = new StringScanner(mainXml);
        XmlObject myXml = (XmlObject)xmlReader(xml);
        if(xml.hasNext()){
            throw new Error();
        }
        System.out.println(counter(myXml));
        }
         catch(Throwable t){
            System.out.println("0");
        } 
        // inja cath mishe
    }
}

