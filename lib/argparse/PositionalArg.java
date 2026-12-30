package argparse;

public class PositionalArg extends Argument {

    public static class Builder {

        private String name;
        private String delimiter;
        private Class type;
        private Class subType;
        private String description;
        private boolean required;
        private String value;

        private Builder() {
            this.type = String.class;
            this.subType = String.class;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder delimiter(String delimiter) {
            this.delimiter = delimiter;
            return this;
        }

        public Builder type(Class type) {
            this.type = type;
            return this;
        }

        public Builder subType(Class subType) {
            this.subType = subType;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder required(boolean required) {
            this.required = required;
            return this;
        }

        public Builder value(String value) {
            this.value = value;
            return this;
        }

        public PositionalArg build() {
            return new PositionalArg(this);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private String delimiter;
    private Class type;
    private Class subType;

    private PositionalArg(Builder builder) {
        this.name = builder.name;
        this.delimiter = builder.delimiter;
        this.type = builder.type;
        this.subType = builder.subType;
        this.description = builder.description;
        this.required = required;
        this.value = builder.value;
    }

    public PositionalArg(String name, String delimiter, Class type, Class subType, String description, Boolean required, String value) {
        this.name = name;
        this.delimiter = delimiter;
        this.type = type;
        this.subType = subType;
        this.description = description;
        this.required = required;
        this.value = value;
    }

    public void setDelimiter(String delimiter) {
        this.delimiter = delimiter;
    }

    public String getDelimiter() {
        return delimiter;
    }

    public void setType(Class type) {
        this.type = type;
    }

    public Class getType() {
        return type;
    }

    public void setSubType(Class subType) {
        this.subType = subType;
    }

    public Class getSubType() {
        return subType;
    }
}
