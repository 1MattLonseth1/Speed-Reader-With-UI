//Test your Warmup and SRT implementations here!
public class Lab10Client {
 

     public static void main(String[] args){

          //testRemoveFromBottom();
          //testSendToBack();
          testSRT();
     }
     

     public static void testRemoveFromBottom(){
         //*****  2.1 Tests  *****
       
         System.out.println("*** Remove from Bottom Tests ***");

         
         System.out.println("\nTest #1:");
         Integer[] s1Vals = {7, 8, 1, 3, 19, 4, 12};
         LabStack<Integer> s1 = new LabStack<Integer>(s1Vals);
         int count1 = 4;
         System.out.println("\tStack before:" + s1);
         System.out.println("\tremoving bottom " + count1 + "..." );
         Lab10Warmup.removeFromBottom(s1, count1);
         System.out.println("\tStack after: " + s1 + "\n");

         System.out.println("\nTest #2: Remove 0 elements");
         Integer[] s2Vals = {7, 8, 1, 3, 19, 4, 12};
         LabStack<Integer> s2 = new LabStack<Integer>(s2Vals);
         int count2 = 0;
         System.out.println("\tStack before:" + s2);
         System.out.println("\tremoving bottom " + count2 + "..." );
         Lab10Warmup.removeFromBottom(s2, count2);
         System.out.println("\tStack after: " + s2 + "\n");

         System.out.println("\nTest #3: Remove All elements");
         Integer[] s3Vals = {7, 8, 1, 3, 19, 4, 12};
         LabStack<Integer> s3 = new LabStack<Integer>(s3Vals);
         int count3 = 7;
         System.out.println("\tStack before:" + s3);
         System.out.println("\tremoving bottom " + count3 + "..." );
         Lab10Warmup.removeFromBottom(s3, count3);
         System.out.println("\tStack after: " + s3 + "\n");

         System.out.println("\nTest #4: count is more than size of elements");
         Integer[] s4Vals = {7, 8, 1, 3, 19, 4, 12};
         LabStack<Integer> s4 = new LabStack<Integer>(s4Vals);
         int count4 = 8;
         System.out.println("\tStack before:" + s4);
         System.out.println("\tremoving bottom " + count4 + "..." );
         Lab10Warmup.removeFromBottom(s4, count4);
         System.out.println("\tStack after: " + s4 + "\n");
     }
     

     
     public static void testSendToBack(){
         //*****  2.2 Tests  *****
         
         System.out.println("\n\n*** Send to Back Tests ***");
         
         
         
         System.out.println("\nTest #1:");
         String[] q1Vals = {"a", "b", "c", "d", "e"};
         int idx1 = 1;
         LabQueue<String> q1 = new LabQueue<String>(q1Vals);
         System.out.println("\tQueue before:" + q1);
         System.out.println("\tsending index: " + idx1 + " to back..." );
         Lab10Warmup.sendToBack(q1, idx1);
         System.out.println("\tQueue after: " + q1 + "\n");

         System.out.println("\nTest #2: First Index");
         String[] q2Vals = {"a", "b", "c", "d", "e"};
         int idx2 = 0;
         LabQueue<String> q2 = new LabQueue<String>(q2Vals);
         System.out.println("\tQueue before:" + q2);
         System.out.println("\tsending index: " + idx2 + " to back..." );
         Lab10Warmup.sendToBack(q2, idx2);
         System.out.println("\tQueue after: " + q2 + "\n");

         System.out.println("\nTest #3: Invalid Index");
         String[] q3Vals = {"a", "b", "c", "d", "e"};
         int idx3 = 17;
         LabQueue<String> q3 = new LabQueue<String>(q3Vals);
         System.out.println("\tQueue before:" + q3);
         System.out.println("\tsending index: " + idx3 + " to back..." );
         Lab10Warmup.sendToBack(q3, idx3);
         System.out.println("\tQueue after: " + q3 + "\n");

         System.out.println("\nTest #4: Last index");
         String[] q4Vals = {"a", "b", "c", "d", "e"};
         int idx4 = 4;
         LabQueue<String> q4 = new LabQueue<String>(q4Vals);
         System.out.println("\tQueue before:" + q4);
         System.out.println("\tsending index: " + idx4 + " to back..." );
         Lab10Warmup.sendToBack(q4, idx4);
         System.out.println("\tQueue after: " + q4 + "\n");
          
     }



     public static void testSRT(){          
          //Arguments are source text file to read, and how many
          //"words per minute" to display when in "autorun" mode (press spacebar)     
          SRT srt = new SRT("text_files/feste.txt", 120);
          srt.launchSRT();
     }
     
}

