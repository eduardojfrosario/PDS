package Ex02;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class VowelFilter extends Filter{

    private List<String> partslist;

    public VowelFilter(Reader reader) {
        this.readerToFilter = reader;
        this.partslist = Arrays.stream(reader.next().split(""))
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasNext() {
        return !partslist.isEmpty() || readerToFilter.hasNext();
    }

    @Override
    public String next() {
        StringBuilder next = new StringBuilder();
        if (!partslist.isEmpty()) {
            for (String letter : partslist) {
                String letterWithoutPonctuation = Normalizer.normalize(letter, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
                if (!letterWithoutPonctuation.matches("^(?i)[aeiou].*")) {
                    next.append(letter);
                }
            }
            partslist.clear();
            return next.toString();
        } else if (readerToFilter.hasNext()) {
            this.partslist = Arrays.stream(readerToFilter.next().split(""))
                    .collect(Collectors.toList());
            for (String letter : partslist) {
                String letterWithoutPonctuation = Normalizer.normalize(letter, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
                if (!letterWithoutPonctuation.matches("^(?i)[aeiou].*")) {
                    next.append(letter);
                }
            }
            partslist.clear();
            return next.toString();
        }
        System.out.println("Reached the end of the file");
        return null;
    }
}
