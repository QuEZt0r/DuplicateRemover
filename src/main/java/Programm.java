import java.util.Arrays;
import java.util.List;

public class Programm {
    public static void main(String[] args){
        List<String> words = Arrays.asList("as", "cs", "ww", "ff", "aa", "aa");

        System.out.println("Оригинал:\t" + words);
        System.out.println("Без дубликатов:\t" + DuplicateRemover.removeDuplicates(words));
        System.out.println("Отсортировано:\t" + DuplicateRemover.removeAndSort(words));
    }
}
