package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g0d<T> implements c0d<lk8<T>> {
    public static final /* synthetic */ boolean b = false;
    public final c0d<T> a;

    private g0d(c0d<T> c0dVar) {
        this.a = c0dVar;
    }

    public static <T> c0d<lk8<T>> create(c0d<T> c0dVar) {
        return new g0d((c0d) ypc.checkNotNull(c0dVar));
    }

    @Override // defpackage.c0d
    public lk8<T> get() {
        return hd4.lazy(this.a);
    }
}
