package argparse;

import java.util.ArrayList;
import java.util.List;

public class ArgumentParser {

    public ParseResult parse(Options options, String[] args) throws ParseException {
        PositionalArgs positionalArgs = new PositionalArgs();
        int index = 0;
        boolean skipNext = false;
        while (index < args.length) {
            if (args[index].startsWith("-")) {
                String name = args[index].startsWith("--") ? args[index].substring(2) : args[index].substring(1);
                Option option = options.get(name);
                if (option.hasArg()) {
                    if (index + 1 < args.length) {
                        option.setValue(args[index + 1]);
                        skipNext = true;
                    }
                }
                else {
                    option.setValue("true");
                }
            }
            else {
                positionalArgs.add(args[index]);
            }
            index++;
            if (skipNext) {
                index++;
                skipNext = false;
            }
        }
        options.checkRequired();
        return new ParseResult(positionalArgs, options);
    }

    public ParseResult parse(ArgSpec argSpec, String[] args) throws ParseException {
        PositionalArgs positionalArgs = argSpec.getPositionalArgs();
        Options options = argSpec.getOptions();
        Groups groups = argSpec.getGroups();
        int index = 0;
        int posArgIndex = 0;
        boolean skipNext = false;
        while (index < args.length) {
            if (args[index].startsWith("-")) {
                String name = args[index].startsWith("--") ? args[index].substring(2) : args[index].substring(1);
                Option option = options.get(name);
                if (option.hasArg()) {
                    if (index + 1 < args.length) {
                        option.setValue(args[index + 1]);
                        skipNext = true;
                    }
                }
                else {
                    option.setValue("true");
                }
            }
            else {
                if (posArgIndex < positionalArgs.size()) {
                    positionalArgs.get(posArgIndex).setValue(args[index]);
                    posArgIndex++;
                }
                else {
                    positionalArgs.add(args[index]);
                }
            }
            index++;
            if (skipNext) {
                index++;
                skipNext = false;
            }
        }
        positionalArgs.checkRequired();
        options.checkRequired();
        groups.checkPolicies();
        return new ParseResult(positionalArgs, options);
    }
}
