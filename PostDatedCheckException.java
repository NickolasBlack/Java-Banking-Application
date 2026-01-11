public class PostDatedCheckException extends Exception{
        /*
            Post Dated Check Exception
            extends exception. returns an exception if
            a check is post dated
        */
       public PostDatedCheckException(String message){
            // Post dated check exception constructor
            super(message); // 
       }
}
