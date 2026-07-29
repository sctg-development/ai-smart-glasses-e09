package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v45 {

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

    @dza
    public static final <T> o8g<T> ThreadLocal() {
        return new o8g<>(a.a);
    }

    public static final int postIncrement(@dza ib0 ib0Var) {
        return ib0Var.add(1) - 1;
    }
}
