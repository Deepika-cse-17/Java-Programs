// remove the spaces in the given string.
class RemoveSpaces{
  public String removeSpaces( String s){
    if(s == null){
      return null;
    }
    StringBuilder result = new StringBuilder();
    for(int i = 0; i<s.length();i++){
       if(!Character.isWhitespace(s.charAt(i))){
         result.append(s.charAt(i));
       }
    }
    return result.toString();
  }
  public static void main(String[] args){
    RemoveSpaces obj = new RemoveSpaces();
    System.out.println(obj.removeSpaces("Hello World"));
  }
}
      
