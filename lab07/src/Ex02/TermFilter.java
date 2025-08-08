package Ex02;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TermFilter extends Filter {
    private List<String> partslist;

    public TermFilter(Reader reader) {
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
        String next;
        if (!partslist.isEmpty()) {
            next = partslist.get(0);
            partslist.remove(0);
            return next;
        } else if (readerToFilter.hasNext()) {
            this.partslist = Arrays.stream(readerToFilter.next().split(""))
                    .collect(Collectors.toList());
            next = partslist.get(0);
            partslist.remove(0);
            return next;
        }
        System.out.println("Reached the end of the file");
        return null;
    }

}
