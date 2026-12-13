import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EncodeandDecodeStrings {
    public static void main(String[] args) {
        EncodeandDecodeStrings solver = new EncodeandDecodeStrings();

        List<String> originalList = Arrays.asList("lint", "code", "love", "you");
        System.out.println("Original List: " + originalList);

        String encodedString = solver.encode(originalList);
        System.out.println("Encoded String: " + encodedString);

        List<String> decodedList = solver.decode(encodedString);
        System.out.println("Decoded List: " + decodedList);
    }

    public String encode(List<String> strs) {
        if (strs.isEmpty())
            return "";
        StringBuilder res = new StringBuilder();
        List<Integer> sizes = new ArrayList<>();
        for (String str : strs) {
            sizes.add(str.length());
        }
        for (int size : sizes) {
            res.append(size).append(',');
        }
        res.append('#');
        for (String str : strs) {
            res.append(str);
        }
        System.out.println(res.toString());
        return res.toString();
    }

    public List<String> decode(String str) {
        if (str.length() == 0) {
            return new ArrayList<>();
        }
        List<String> res = new ArrayList<>();
        List<Integer> sizes = new ArrayList<>();
        int i = 0;
        while (str.charAt(i) != '#') {
            StringBuilder cur = new StringBuilder();
            while (str.charAt(i) != ',') {
                cur.append(str.charAt(i));
                i++;
            }
            sizes.add(Integer.parseInt(cur.toString()));
            i++;
        }
        i++;
        for (int sz : sizes) {
            res.add(str.substring(i, i + sz));
            i += sz;
        }
        return res;
    }
}
