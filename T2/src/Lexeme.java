/** Лексема: слово или знак препинания. Запоминает, был ли перед ней пробел. */
public abstract class Lexeme {
    private final boolean spaceBefore;

    protected Lexeme(boolean spaceBefore) { this.spaceBefore = spaceBefore; }

    public boolean hasSpaceBefore() { return spaceBefore; }
}
