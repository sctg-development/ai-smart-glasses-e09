package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public abstract class m1<T, R> extends vw5<R> implements v47<T> {
    public final vw5<T> b;

    public m1(vw5<T> source) {
        Objects.requireNonNull(source, "source is null");
        this.b = source;
    }

    @Override // defpackage.v47
    public final p1d<T> source() {
        return this.b;
    }
}
