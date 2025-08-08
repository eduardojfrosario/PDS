package Ex02;

import java.text.Normalizer;

public class NormalizationFilter extends Filter {
    private String normalized;

    public NormalizationFilter(Reader reader) {
        this.readerToFilter = reader;
    }

    @Override
    public boolean hasNext() {
        return readerToFilter.hasNext();
    }

    @Override
    public String next() {
        if (hasNext()) {
            this.normalized = readerToFilter.next();
            return Normalizer.normalize(this.normalized, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
        }
        System.out.println("Reached the end of the file");
        return null;
    }
}
