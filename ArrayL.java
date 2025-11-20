
/**
 * Write a description of class ArrayList here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.List;
import java.util.ArrayList;
public class ArrayL
{
    public static void main(String[] args){
        //int[] n = GoldbachConjecture(120);
        //System.out.println(n[0]);  
        //System.out.println(n[1]);
        
        List<Integer> l1 = new ArrayList<>();
        l1.add(9);
        l1.add(8);
        l1.add(0);
        l1.add(1);
        
        List<Integer> l2 = new ArrayList<>();
        l2.add(1);
        l2.add(2);
        l2.add(3);
        l2.add(4);
        l2.add(5);
        
        System.out.println(addInts(l1, l2));
        
    }
    
    static List<Integer> addInts(List<Integer> l1, List<Integer> l2){
        List<Integer> lst = new ArrayList<>();
        int size1 = l1.size()-1; 
        int size2 = l2.size()-1;
        int bring = 0;
        while(size1 >= 0 && size2 >= 0){
            lst.add(0, (l1.get(size1) + l2.get(size2) + bring)%10);
            if(l1.get(size1) + l2.get(size2) + bring > 9){
                bring = 1;
            }else{
                bring = 0;
            }
            
            l1.remove(size1);
            l2.remove(size2);
            size1--;
            size2--;
        }
        
        while(size1 >= 0){
            lst.add(0, ((l1.get(size1) + bring )%10));
            if(l1.get(size1) + bring > 9){
                bring = 1;
            }else{
                bring = 0;
            }
            
            l1.remove(size1);
            size1--;
        }
        
         while(size2 >= 0){
            lst.add(0, ((l2.get(size2) + bring )%10));
            if(l2.get(size2) + bring > 9){
                bring = 1;
            }else{
                bring = 0;
            }
            
            l2.remove(size2);
            size2--;
        }
        
        if(bring == 1){
            lst.add(0,1);
        }
        
        
        return lst;
    }
    
    static int[] GoldbachConjecture(int num){
        ArrayList<Integer> lst = sieve(num);
        int a = 0;
        int b = 0;
        for(int i = 0; i<lst.size(); i++){
            if(lst.contains(num - lst.get(i))){
                a = lst.get(i);
                b = num - lst.get(i);
                break;
            }
        }
        
        return new int[]{a, b};
    }
    
    static ArrayList sieve(int n){
        ArrayList<Integer> lst = new ArrayList<>();
        
        for(int i = 2; i<=n; i++){
            lst.add(i);
        }
        
        int size = lst.size();
        int p = 2;
        int index = 1;
        while(index<=size){
            for(int i = index; i<size; i++){
                if(lst.get(i)%p == 0){
                    lst.remove(i);
                    size = lst.size();
                    i--;
                }
            }
            
            if(index >= size){
                break;
            }
            p = lst.get(index);
            index++;
            
            size = lst.size();
        }
        
        return lst;
    }
}