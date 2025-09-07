//A bank of words to be cycled through by a SRT
public class WordStream {

     private LabStack<String> unreadWords = new LabStack<String>();

     private String currentWord;

     private LabStack<String> readWords = new LabStack<String>();     

     //At instantiation, a LAbQueue of all the words to be displayed is passed
     public WordStream(LabQueue<String> words){
          LabStack<String> tempStack = new LabStack<String>();

          while (!words.isEmpty()){
               tempStack.push(words.remove());
          }

          while (!tempStack.isEmpty()){
               unreadWords.push(tempStack.pop());
          }
          currentWord = unreadWords.peek();
     }



     //Returns the next word the SRT should display (i.e., moving forward)
     //Returns null if there is no next word (i.e. at the end of the file)
     public String getNextWord(){
          if (this.unreadWords.size() == 0)
               return null;
            if (currentWord != null)
                  readWords.push(currentWord);
            currentWord = unreadWords.pop();
            return currentWord;
     }


     //Returns the next word the SRT should display (i.e., moving backward)
     //Returns null if there is no next word (i.e. at the start of the file)
     public String getPrevWord(){
           if (this.readWords.size() == 0)
                return null;
            if (currentWord != null)
                  unreadWords.push(currentWord);
            currentWord = readWords.pop();
            return currentWord;
     }

     
     //Resets the word bank back to the beginning of the file
     //After resetStreamting, the a call to getNextWord() would return the first word in the file
     public void resetStream(){
            unreadWords.push(currentWord);
            while (!readWords.isEmpty()){
                  unreadWords.push(readWords.pop());
            }
            currentWord = unreadWords.peek();
     }

     
     
}
