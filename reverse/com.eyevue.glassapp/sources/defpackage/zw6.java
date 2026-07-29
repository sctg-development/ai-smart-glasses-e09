package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class zw6 implements ybe {
    public static final int c = 0;

    public abstract int next(int i);

    @Override // defpackage.ybe
    public int nextEndBoundary(int i) {
        return next(i);
    }

    @Override // defpackage.ybe
    public int nextStartBoundary(int i) {
        int next = next(i);
        if (next == -1 || next(next) == -1) {
            return -1;
        }
        return next;
    }

    public abstract int previous(int i);

    @Override // defpackage.ybe
    public int previousEndBoundary(int i) {
        int iPrevious = previous(i);
        if (iPrevious == -1 || previous(iPrevious) == -1) {
            return -1;
        }
        return iPrevious;
    }

    @Override // defpackage.ybe
    public int previousStartBoundary(int i) {
        return previous(i);
    }
}
