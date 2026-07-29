package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface q41 {
    void addLine(CharSequence charSequence);

    boolean canContain(f41 f41Var);

    boolean canHaveLazyContinuationLines();

    void closeBlock();

    f41 getBlock();

    boolean isContainer();

    void parseInlines(cq7 cq7Var);

    h41 tryContinue(c1c c1cVar);
}
