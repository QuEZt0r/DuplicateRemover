import java.util.*;

public class DuplicateRemover {

    public static List<String> removeDuplicates(List<String> list){
        Set<String> uniqlist = new LinkedHashSet<>(list);
        return new ArrayList<>(uniqlist);
    }

    public static List<String> removeAndSort(List<String> list){
        Set<String> sortedlist = new TreeSet<>(list);
        return new ArrayList<>(sortedlist);
    }

}
