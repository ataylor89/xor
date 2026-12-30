package argparse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Options {

    private Map<String, Option> options;
    private String defaultDelimiter;

    public Options() {
        options = new HashMap<>();
        defaultDelimiter = " ";
    }

    public Option add(Option option) throws ParseException {
        validate(option);
        String shortName = option.getShortName();
        String longName = option.getLongName();
        options.put(shortName, option);
        options.put(longName, option);
        return option;
    }

    public Option add(String shortName, String longName, boolean hasArg, String delimiter, Class type, Class subType, String description, boolean required, String value) throws ParseException {
        return add(new Option(shortName, longName, hasArg, delimiter, type, subType, description, required, value));
    }

    public Option add(String shortName, String longName, boolean hasArg, String delimiter, Class type, Class subType, String description, boolean required) throws ParseException {
        return add(new Option(shortName, longName, hasArg, delimiter, type, subType, description, required, null));
    }

    public Option add(String shortName, String longName, boolean hasArg, String delimiter, Class type, Class subType, String description) throws ParseException {
        return add(new Option(shortName, longName, hasArg, delimiter, type, subType, description, false, null));
    }

    public Option add(String shortName, String longName, boolean hasArg, Class type, String description, boolean required) throws ParseException {
        return add(new Option(shortName, longName, hasArg, defaultDelimiter, type, String.class, description, required, null));
    }

    public Option add(String shortName, String longName, boolean hasArg, Class type, String description) throws ParseException {
        return add(new Option(shortName, longName, hasArg, defaultDelimiter, type, String.class, description, false, null));
    }

    public Option add(String shortName, String longName, boolean hasArg, String description, boolean required) throws ParseException {
        return add(new Option(shortName, longName, hasArg, defaultDelimiter, String.class, String.class, description, required, null));
    }

    public Option add(String shortName, String longName, boolean hasArg, String description) throws ParseException {
        return add(new Option(shortName, longName, hasArg, defaultDelimiter, String.class, String.class, description, false, null));
    }

    public boolean has(String name) {
        return options.containsKey(name);
    }

    public Option get(String name) throws ParseException {
        if (!options.containsKey(name)) {
            throw new ParseException("Unknown option: " + name);
        }
        return options.get(name);
    }

    public List<Option> toList() {
        return options.values().stream().distinct().toList();
    }

    public boolean isEmpty() {
        return options.isEmpty();
    }

    private void validate(Option option) throws ParseException {
        String shortName = option.getShortName();
        String longName = option.getLongName();
        if (shortName == null || longName == null || shortName.isBlank() || longName.isBlank()) {
            throw new ParseException("Option shortName and longName are required");
        }
        Class type = option.getType();
        if (type != null && !TypeConverter.supports(type)) {
            throw new ParseException(type.getName() + " is not a supported option type");
        }
        Class subType = option.getSubType();
        if (subType != null && !TypeConverter.supports(subType)) {
            throw new ParseException(subType.getName() + " is not a supported option type");
        }
    }

    public void checkRequired() throws ParseException {
        for (Option option : options.values()) {
            String name = option.getLongName();
            String value = option.getValue();
            boolean required = option.isRequired();
            if (required && value == null) {
                throw new ParseException(name + " is required");
            }
        }
    }

    public void setDefaultDelimiter(String defaultDelimiter) {
        this.defaultDelimiter = defaultDelimiter;
    }

    public String getDefaultDelimiter() {
        return defaultDelimiter;
    }
}
