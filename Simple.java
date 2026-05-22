

class Document{
    private StringBuffer textBuffer;

    Document(String s){
        this.textBuffer = new StringBuffer(s);
    }

    void addText(String s){
        textBuffer.append(s);
    }

    void clearText(){
        textBuffer.setLength(0);
    }

    void reverseText(){
        textBuffer.reverse();
    }

    void deleteText(int start, int end){
        textBuffer.delete(1, 3);
    }

    void displayText(){
        System.out.println(textBuffer.toString());
    }


}

public class Simple {
    public static void main(String[] args){
        

        Document doc = new Document("Java is fun");

        doc.addText("!!!!");
        doc.displayText();
        
        doc.reverseText();
        doc.displayText();
        
        doc.clearText();
        doc.displayText();
    }
}
