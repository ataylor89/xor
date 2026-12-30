package argparse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParseResult {

    private PositionalArgs positionalArgs;
    private Options options;

    public ParseResult(PositionalArgs positionalArgs, Options options) {
        this.positionalArgs = positionalArgs;
        this.options = options;
    }

    public String getPositionalArg(int index, String defaultValue) {
        if (index < 0 || index >= positionalArgs.size()) {
            return defaultValue;
        }
        PositionalArg positionalArg = positionalArgs.get(index);
        String value = positionalArg.getValue();
        return value == null ? defaultValue : value;
    }

    public String getPositionalArg(int index) {
        return getPositionalArg(index, null);
    }

    @SuppressWarnings("unchecked")
    public <T> T getParsedPositionalArg(int index, T defaultValue) throws ParseException {
        if (index < 0 || index >= positionalArgs.size()) {
            return defaultValue;
        }
        PositionalArg positionalArg = positionalArgs.get(index);
        String value = positionalArg.getValue();
        Class type = positionalArg.getType();
        if (value == null) {
            return defaultValue;
        }
        else if (type.equals(List.class)) {
            String delimiter = positionalArg.getDelimiter();
            Class subType = positionalArg.getSubType();
            return (T) TypeConverter.convertToList(value, delimiter, subType);
        }
        else {
            return (T) TypeConverter.convert(value, type);
        }
    }

    public <T> T getParsedPositionalArg(int index) throws ParseException {
        return getParsedPositionalArg(index, null);
    }

    public String getOptionValue(String name, String defaultValue) throws ParseException {
        Option option = options.get(name);
        String value = option.getValue();
        return value == null ? defaultValue : value;
    }

    public String getOptionValue(String name) throws ParseException {
        return getOptionValue(name, null);
    }

    /*
     * This is a generic method, which I learned about by reading the Java tutorials on generics.
     *
     * As far as I know, there are two use cases for generics:
     *
     * (1) Generic types (generic classes and generic interfaces, which have one or more type parameters)
     * (2) Generic methods (which have one or more type parameters)
     *
     * The rule of thumb is that, to use a generic type or generic method, you pass it one or more type arguments.
     *
     * When you use a generic class or a generic interface, you pass it a type argument as soon as you declare
     * a variable of that type. For example, in the statement "List<Integer> primes", you pass the generic List class
     * a type argument as soon as you declare a variable of that type.
     *
     * When you use a generic method, you often pass it a type argument when you invoke the method.
     * For example, when the generic method TypeConverter.converter is called, we pass it a type argument.
     * Same with TypeConverter.convertToList.
     *
     * But sometimes, the type argument gets passed further on downstream.
     * For example, the method ParseResult#getParsedOptionValue(String) does not accept a type argument.
     * Instead, it passes a type argument to TypeConverter.convert or TypeConverter.convertToList.
     *
     * It took me a long time to wrap my head around the subject :)
     * I think I was able to finally understand it - to a degree - by reading the Java tutorials on generics,
     * and by writing my own generic types or generic methods to practice what I learned.
     */
    @SuppressWarnings("unchecked")
    public <T> T getParsedOptionValue(String name, T defaultValue) throws ParseException {
        Option option = options.get(name);
        String value = option.getValue();
        Class type = option.getType();
        if (value == null) {
            return defaultValue;
        }
        else if (type.equals(List.class)) {
            String delimiter = option.getDelimiter();
            Class subType = option.getSubType();
            return (T) TypeConverter.convertToList(value, delimiter, subType);
        }
        else {
            return (T) TypeConverter.convert(value, type);
        }
    }

    public <T> T getParsedOptionValue(String name) throws ParseException {
        return getParsedOptionValue(name, null);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Positional args\n");
        if (positionalArgs.isEmpty()) {
            builder.append("None\n");
        }
        else {
            for (int i = 0; i < positionalArgs.size(); i++) {
                PositionalArg positionalArg = positionalArgs.get(i);
                String value = positionalArg.getValue();
                builder.append("Arg " + i + ": " + value + "\n");
            }
        }
        builder.append("\nOptions\n");
        if (options.isEmpty()) {
            builder.append("None");
        }
        else {
            List<Option> optionList = options.toList();
            int size = optionList.size();
            for (int i = 0; i < size; i++) {
                String name = optionList.get(i).getLongName();
                String value = optionList.get(i).getValue();
                builder.append(name).append(": ").append(value);
                if (i + 1 < size) {
                    builder.append("\n");
                }
            };
        }
        return builder.toString();
    }
}
