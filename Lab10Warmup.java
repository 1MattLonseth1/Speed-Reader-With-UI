


public class Lab10Warmup {
 
     //Removes the bottommost count elements from the argument Stack
     //If an invalid count is provided, this function does nothing
     //Ex: if myStack contains (bottom to top):  {7, 8, 1, 3, 19, 4, 12}
     //    after calling removeFromBottom(myStack, 4),
     //    myStack now contains (bottom to top): {19, 4, 12}
     public static void removeFromBottom(LabStack<Integer> s, int count){
          //push,pull,pop,peek
          if (s == null || count < 0 || count > s.size())
               return;
          LabStack<Integer> tempStack = new LabStack<Integer>();
          int i = s.size();
          while (i > count){
               tempStack.push(s.pop());
               i--;
          }
          while (!s.isEmpty()){
               s.pop();
          }
          int ct = tempStack.size();
          for (i = 0; i < ct; i++)
               s.push(tempStack.pop());
     }
     
     
     
     //Moves the String at index idx to the back of q
     //Q2 must be in its original state after the function is ran.
     //If idx is invalid, this function does nothing. 
     //Ex: if q1 contains (from front to back): {a -> b -> c -> d -> e} 
     //    after sendToBack(q1, 1)
     //    q1 is now: {a -> c -> d -> e -> b}
     //    
     public static void sendToBack(LabQueue<String> q, int idx){

          if (idx < 0 || q == null || idx >= q.size()-1)
               return;
          String target = null;
          for (int i = 0; i < q.size(); i++){
               if (i == idx){
                    target = q.remove();
               }
               q.add(q.remove());
          }
          q.add(target);
     }
     
     
     
}

