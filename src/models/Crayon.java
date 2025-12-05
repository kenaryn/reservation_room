package models;

public class Crayon extends ArticleDeBureau {
    private boolean hasAstopper;

    private Crayon(Builder builder) {
        super(builder);  // Appelle ArticleDeBureau(builder)
        this.hasAstopper = builder.hasAstopper;
    }

    public Crayon build() {
        return new Crayon(this);
    }

    public boolean HasAstopper() {
        return hasAstopper;
    }

    public void setHasAstopper(boolean hasAstopper) {
        this.hasAstopper = hasAstopper;
    }

    public void write() {
        System.out.printf("I am writing with my pen %s %s manufactured in %d.\nHas it a stopper? %b\n",
                this.brand, this.colour, this.yearManufacturing, this.hasAstopper);
    }

    // Builder statique interne
    public static class Builder extends ArticleDeBureau.Builder<Builder> {
        private boolean hasAStopper;

        public Builder hasAStopper(boolean hasAStopper) {
            this.hasAStopper = hasAStopper;
            return this;
        }

        @Override
        protected Builder self() {
            return this;
        }

        @Override
        public Crayon build() {
            return new Crayon(this);
        }
    }
}
