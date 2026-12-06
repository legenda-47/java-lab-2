public class Name {
    private final String lastName;
    private final String firstName;
    private final String patronymic;

    public Name(String lastName, String firstName, String patronymic) {
        this.lastName = normalize(lastName);
        this.firstName = normalize(firstName);
        this.patronymic = normalize(patronymic);
    }

    public Name(String lastName, String firstName) {
        this(lastName, firstName, null);
    }

    public Name(String firstName) {
        this(null, firstName, null);
    }

    private static String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        appendPart(result, lastName);
        appendPart(result, firstName);
        appendPart(result, patronymic);
        return result.toString();
    }

    private static void appendPart(StringBuilder builder, String part) {
        if (part == null) {
            return;
        }
        if (builder.length() > 0) {
            builder.append(' ');
        }
        builder.append(part);
    }
}