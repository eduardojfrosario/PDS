package Ex02;

public class CapitalizationFilter extends Filter{
    private String capitalized;

    public CapitalizationFilter(Reader reader) {
        this.readerToFilter = reader;
    }

    @Override
    public boolean hasNext() {
        return readerToFilter.hasNext();
    }

    @Override
    public String next() {
        if (hasNext()) {
            capitalized = readerToFilter.next();
            capitalized = capitalized.toLowerCase();
            char start = String.valueOf(capitalized.charAt(0)).toUpperCase().charAt(0);
            char end = String.valueOf(capitalized.charAt(capitalized.length() - 1)).toUpperCase().charAt(0);
            capitalized = capitalized.replace(capitalized.charAt(0), start);
            capitalized = capitalized.replace(capitalized.charAt(capitalized.length() - 1), end);
            return capitalized;
        }
        System.out.println("Reached the end of the file");
        return null;
    }
}
