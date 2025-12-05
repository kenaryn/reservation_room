package models;

public abstract class ArticleDeBureau {
    protected final String colour;
    protected final int yearManufacturing;
    protected final String brand;

    protected ArticleDeBureau(Builder<?> builder) {
        this.colour = builder.colour;
        this.yearManufacturing = builder.yearManufacturing;
        this.brand = builder.brand;
    }

    public String getColour() {
        return colour;
    }

    public int getYearManufacturing() {
        return yearManufacturing;
    }

    public String getBrand() {
        return brand;
    }

    public static abstract class Builder<T extends Builder<T>> {
        protected String colour;
        protected int yearManufacturing;
        protected String brand;

        public T colour(String colour) {
            this.colour = colour;
            return self();
        }

        public T yearManufacturing(int yearManufacturing) {
            this.yearManufacturing = yearManufacturing;
            return self();
        }

        public T brand(String brand) {
            this.brand = brand;
            return self();
        }

        protected abstract T self();  // pour le chaînage fluide typé (CRTP)

        public abstract ArticleDeBureau build();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Article de Bureau{");
        sb.append("brand: '").append(brand).append('\'');
        sb.append("colour: '").append(colour).append('\'');
        sb.append("yearManufacturing: '").append(yearManufacturing).append('\'');
        sb.append("}");

        return sb.toString();
    }
}
