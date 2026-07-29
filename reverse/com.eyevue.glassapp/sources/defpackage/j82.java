package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class j82<T> implements htc<T> {
    public static final int b = 8;

    @dza
    public final Collection<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public j82(@dza Collection<? extends T> collection) {
        this.a = collection;
    }

    @Override // defpackage.htc
    @dza
    public yfe<T> getValues() {
        return d92.asSequence(this.a);
    }
}
