package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@cf7
public final class hz1 extends a93 {

    @dza
    public static final hz1 a = new hz1();

    @dza
    public static final a b = new a();

    public static final class a extends ClassValue<gm6<? super Throwable, ? extends Throwable>> {
        @Override // java.lang.ClassValue
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public gm6<Throwable, Throwable> computeValue(Class<?> cls) {
            t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out kotlin.Throwable>");
            return nz4.createConstructor(cls);
        }
    }

    private hz1() {
    }

    @Override // defpackage.a93
    @dza
    public gm6<Throwable, Throwable> get(@dza Class<? extends Throwable> cls) {
        return (gm6) b.get(cls);
    }
}
