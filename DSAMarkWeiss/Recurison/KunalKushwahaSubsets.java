import java.util.Arrays;
import java.util.*;

class KunalKushwahaSubsets{

     public static void main(String[] args){
          //System.out.println(skipAppNotApple("appisnotapplappap"));
          //System.out.println(removeApple("appleappleapple"));
          //System.out.println(removeA("baccada", 0));
          //System.out.println(removeA ("aabaccadaaaa"));
          //System.out.println(recurCall(14));
         // System.out.println("applePieapple".substring(6));
          System.out.println(showAllSubsets("abc", ""));

     }

     public static List<String> showAllSubsets(String up, String p){
          if(up.equals("")){
             // List<String>list= new ArrayList<String>();
              //list.add(p);
              //return list;
                return List.of(p);
          }
          List<String> left=showAllSubsets(up.substring(1), p+up.charAt(0));
          List<String> right=showAllSubsets(up.substring(1), p);
          List<String> ans=/*List.of("");*/new ArrayList<>();
          ans.addAll(left);
          ans.addAll(right);
          return ans;
          //left.addAll(right);
          //return left;
     }



     public static String skipAppNotApple(String s){
          if(s.equals("")){
               return "";
          }else if(s.startsWith("app") && !s.startsWith("apple")){
               return skipAppNotApple(s.substring(3));
          }else{
               return s.charAt(0)+skipAppNotApple(s.substring(1));
          }
     }

     public static String removeApple(String s){
         // System.out.println(s);
          if(s.equals("")){
               return "";
          }else if(s.length()>=5 && s.substring(0,5).equals("apple")){
               return removeApple(s.substring(5));
          }else{
               return s.charAt(0)+removeApple(s.substring(1));
          }
     }

      public static String removeA2(String str, String subStr){
          if(str==""){
               return subStr;
          }
          if(str.charAt(0)=='a'){
               return removeA2(str.substring(1), subStr);
          }else{
               return removeA2(str.substring(1), subStr+str.charAt(0));
          }
     } 


     public static String removeA(String s){
          if(s==""){
              return ""; 
          }

          else if(s.charAt(0)=='a'){
               return removeA(s.substring(1));
          }else{
               return s.charAt(0)+removeA(s.substring(1));
          }

     }

     public static int recurCall(int i){
          if(i==0){
               return 10;
          }
          return recurCall(i-1);
     } 



}