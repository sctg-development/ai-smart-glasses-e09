package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class te3<T> extends zef<T> {
    public final T b;
    public final int c;

    public te3(T t, int i, int i2) {
        super(i2, null);
        this.b = t;
        this.c = i;
    }

    public final void checkHashCode() {
        T t = this.b;
        if ((t != null ? t.hashCode() : 0) != this.c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final int getHashCode() {
        return this.c;
    }

    public final T getValue() {
        return this.b;
    }
}
