package defpackage;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class auf {

    @dza
    public static final a e = new a(null);
    public final int a;
    public final int b;
    public final int c;

    @dza
    public final gm6<Resources, Boolean> d;

    public static final class a {

        /* JADX INFO: renamed from: auf$a$a, reason: collision with other inner class name */
        public static final class C0193a extends ah8 implements gm6<Resources, Boolean> {
            public static final C0193a a = new C0193a();

            public C0193a() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza Resources resources) {
                t08.checkNotNullParameter(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }
        }

        public static final class b extends ah8 implements gm6<Resources, Boolean> {
            public static final b a = new b();

            public b() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza Resources resources) {
                t08.checkNotNullParameter(resources, "<anonymous parameter 0>");
                return Boolean.TRUE;
            }
        }

        public static final class c extends ah8 implements gm6<Resources, Boolean> {
            public static final c a = new c();

            public c() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza Resources resources) {
                t08.checkNotNullParameter(resources, "<anonymous parameter 0>");
                return Boolean.FALSE;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ auf auto$default(a aVar, int i, int i2, gm6 gm6Var, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                gm6Var = C0193a.a;
            }
            return aVar.auto(i, i2, gm6Var);
        }

        @lb8
        @gb8
        @dza
        public final auf auto(@m92 int i, @m92 int i2) {
            return auto$default(this, i, i2, null, 4, null);
        }

        @lb8
        @dza
        public final auf dark(@m92 int i) {
            return new auf(i, i, 2, b.a, null);
        }

        @lb8
        @dza
        public final auf light(@m92 int i, @m92 int i2) {
            return new auf(i, i2, 1, c.a, null);
        }

        private a() {
        }

        @lb8
        @gb8
        @dza
        public final auf auto(@m92 int i, @m92 int i2, @dza gm6<? super Resources, Boolean> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "detectDarkMode");
            return new auf(i, i2, 0, gm6Var, null);
        }
    }

    public /* synthetic */ auf(int i, int i2, int i3, gm6 gm6Var, oo3 oo3Var) {
        this(i, i2, i3, gm6Var);
    }

    @lb8
    @gb8
    @dza
    public static final auf auto(@m92 int i, @m92 int i2) {
        return e.auto(i, i2);
    }

    @lb8
    @dza
    public static final auf dark(@m92 int i) {
        return e.dark(i);
    }

    @lb8
    @dza
    public static final auf light(@m92 int i, @m92 int i2) {
        return e.light(i, i2);
    }

    public final int getDarkScrim$activity_release() {
        return this.b;
    }

    @dza
    public final gm6<Resources, Boolean> getDetectDarkMode$activity_release() {
        return this.d;
    }

    public final int getNightMode$activity_release() {
        return this.c;
    }

    public final int getScrim$activity_release(boolean z) {
        return z ? this.b : this.a;
    }

    public final int getScrimWithEnforcedContrast$activity_release(boolean z) {
        if (this.c == 0) {
            return 0;
        }
        return z ? this.b : this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private auf(int i, int i2, int i3, gm6<? super Resources, Boolean> gm6Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = gm6Var;
    }

    @lb8
    @gb8
    @dza
    public static final auf auto(@m92 int i, @m92 int i2, @dza gm6<? super Resources, Boolean> gm6Var) {
        return e.auto(i, i2, gm6Var);
    }
}
