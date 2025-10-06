/* public class StringScanner {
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

} */
