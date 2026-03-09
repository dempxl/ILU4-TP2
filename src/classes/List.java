package classes;

import java.util.function.BiFunction;
import interfaces.HasLength;
import interfaces.HasAppend;

public abstract class List<E> implements HasLength<E, List<E>>, HasAppend<E, List<E>> {

    // Classe interne
    private static class Empty<E> extends List<E> {
        @Override
        public <T> T cases(T z, BiFunction<E, List<E>, T> f) {
            return z;
        }
    }

    // classe interne
    private static class NotEmpty<E> extends List<E> {
        private final E hd;
        private final List<E> tl;

        private NotEmpty(E hd, List<E> tl) {
            this.hd = hd;
            this.tl = tl;
        }

        @Override
        public <T> T cases(T z, BiFunction<E, List<E>, T> f) {
            return f.apply(hd, tl);
        }
    }

    // Ajoute un élément en tête
    public List<E> add(E x) {
        return new NotEmpty<>(x, this);
    }

    // Créer une liste vide
    public static <E> List<E> emptyList() {
        return new Empty<>();
    }
}