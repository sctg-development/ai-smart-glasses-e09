package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cfe<T> {
    public static final int d = 8;

    @dza
    public final String a;

    @dza
    public final wm6<T, T, T> b;
    public boolean c;

    public static final class a extends ah8 implements wm6<T, T, T> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final T invoke(@k1b T t, T t2) {
            return t == null ? t2 : t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cfe(@dza String str, @dza wm6<? super T, ? super T, ? extends T> wm6Var) {
        this.a = str;
        this.b = wm6Var;
    }

    @dza
    public final wm6<T, T, T> getMergePolicy$ui_release() {
        return this.b;
    }

    @dza
    public final String getName() {
        return this.a;
    }

    public final T getValue(@dza dfe dfeVar, @dza pc8<?> pc8Var) {
        return (T) afe.throwSemanticsGetNotSupported();
    }

    public final boolean isImportantForAccessibility$ui_release() {
        return this.c;
    }

    @k1b
    public final T merge(@k1b T t, T t2) {
        return this.b.invoke(t, t2);
    }

    public final void setValue(@dza dfe dfeVar, @dza pc8<?> pc8Var, T t) {
        dfeVar.set(this, t);
    }

    @dza
    public String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ cfe(String str, wm6 wm6Var, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? a.a : wm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cfe(@dza String str, boolean z) {
        this(str, null, 2, 0 == true ? 1 : 0);
        this.c = z;
    }

    public cfe(@dza String str, boolean z, @dza wm6<? super T, ? super T, ? extends T> wm6Var) {
        this(str, wm6Var);
        this.c = z;
    }
}
