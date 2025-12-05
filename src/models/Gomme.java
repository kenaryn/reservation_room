package models;

public class Gomme extends ArticleDeBureau {
    protected Gomme(Builder<?> builder) {
        super(builder);
    }

    @Override
    public String toString() {
        return "Je suis la classe Gomme!";
    }
}
