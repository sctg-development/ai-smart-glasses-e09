package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nee {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> extends ah8 implements dm6<T> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final T invoke() {
            return null;
        }
    }

    @k1b
    public static final <T> T getOrNull(@dza mee meeVar, @dza cfe<T> cfeVar) {
        return (T) meeVar.getOrElseNullable(cfeVar, a.a);
    }
}
