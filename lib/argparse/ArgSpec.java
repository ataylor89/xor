package argparse;

public class ArgSpec {
    
    private PositionalArgs positionalArgs;
    private Options options;
    private Groups groups;

    public ArgSpec() {
        positionalArgs = new PositionalArgs();
        options = new Options();
        groups = new Groups();
    }

    public ArgSpec(PositionalArgs positionalArgs) {
        this.positionalArgs = positionalArgs;
        options = new Options();
        groups = new Groups();
    }

    public ArgSpec(Options options) {
        positionalArgs = new PositionalArgs();
        this.options = options;
        groups = new Groups();
    }

    public ArgSpec(PositionalArgs positionalArgs, Options options) {
        this.positionalArgs = positionalArgs;
        this.options = options;
        groups = new Groups();
    }

    public ArgSpec(PositionalArgs positionalArgs, Options options, Groups groups) {
        this.positionalArgs = positionalArgs;
        this.options = options;
        this.groups = groups;
    }

    public void setPositionalArgs(PositionalArgs positionalArgs) {
        this.positionalArgs = positionalArgs;
    }

    public PositionalArgs getPositionalArgs() {
        return positionalArgs;
    }

    public void setOptions(Options options) {
        this.options = options;
    }

    public Options getOptions() {
        return options;
    }

    public void setGroups(Groups groups) {
        this.groups = groups;
    }

    public Groups getGroups() {
        return groups;
    }
}
