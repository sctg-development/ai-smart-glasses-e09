package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@o1d
public interface hm2 {

    @dza
    public static final a p = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final dm6<hm2> b = qj8.A1.getConstructor$ui_release();

        @dza
        public static final dm6<hm2> c = h.a;

        @dza
        public static final wm6<hm2, androidx.compose.ui.e, u1h> d = e.a;

        @dza
        public static final wm6<hm2, cz3, u1h> e = b.a;

        @dza
        public static final wm6<hm2, wn2, u1h> f = f.a;

        @dza
        public static final wm6<hm2, iy9, u1h> g = d.a;

        @dza
        public static final wm6<hm2, ti8, u1h> h = c.a;

        @dza
        public static final wm6<hm2, bgh, u1h> i = g.a;

        @dza
        public static final wm6<hm2, Integer, u1h> j = C0400a.a;

        /* JADX INFO: renamed from: hm2$a$a, reason: collision with other inner class name */
        public static final class C0400a extends ah8 implements wm6<hm2, Integer, u1h> {
            public static final C0400a a = new C0400a();

            public C0400a() {
                super(2);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(hm2 hm2Var, Integer num) {
                invoke(hm2Var, num.intValue());
                return u1h.a;
            }

            public final void invoke(@dza hm2 hm2Var, int i) {
                hm2Var.setCompositeKeyHash(i);
            }
        }

        public static final class b extends ah8 implements wm6<hm2, cz3, u1h> {
            public static final b a = new b();

            public b() {
                super(2);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(hm2 hm2Var, cz3 cz3Var) {
                invoke2(hm2Var, cz3Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza hm2 hm2Var, @dza cz3 cz3Var) {
                hm2Var.setDensity(cz3Var);
            }
        }

        public static final class c extends ah8 implements wm6<hm2, ti8, u1h> {
            public static final c a = new c();

            public c() {
                super(2);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(hm2 hm2Var, ti8 ti8Var) {
                invoke2(hm2Var, ti8Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza hm2 hm2Var, @dza ti8 ti8Var) {
                hm2Var.setLayoutDirection(ti8Var);
            }
        }

        public static final class d extends ah8 implements wm6<hm2, iy9, u1h> {
            public static final d a = new d();

            public d() {
                super(2);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(hm2 hm2Var, iy9 iy9Var) {
                invoke2(hm2Var, iy9Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza hm2 hm2Var, @dza iy9 iy9Var) {
                hm2Var.setMeasurePolicy(iy9Var);
            }
        }

        public static final class e extends ah8 implements wm6<hm2, androidx.compose.ui.e, u1h> {
            public static final e a = new e();

            public e() {
                super(2);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(hm2 hm2Var, androidx.compose.ui.e eVar) {
                invoke2(hm2Var, eVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza hm2 hm2Var, @dza androidx.compose.ui.e eVar) {
                hm2Var.setModifier(eVar);
            }
        }

        public static final class f extends ah8 implements wm6<hm2, wn2, u1h> {
            public static final f a = new f();

            public f() {
                super(2);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(hm2 hm2Var, wn2 wn2Var) {
                invoke2(hm2Var, wn2Var);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza hm2 hm2Var, @dza wn2 wn2Var) {
                hm2Var.setCompositionLocalMap(wn2Var);
            }
        }

        public static final class g extends ah8 implements wm6<hm2, bgh, u1h> {
            public static final g a = new g();

            public g() {
                super(2);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(hm2 hm2Var, bgh bghVar) {
                invoke2(hm2Var, bghVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza hm2 hm2Var, @dza bgh bghVar) {
                hm2Var.setViewConfiguration(bghVar);
            }
        }

        public static final class h extends ah8 implements dm6<qj8> {
            public static final h a = new h();

            public h() {
                super(0);
            }

            @Override // defpackage.dm6
            @dza
            public final qj8 invoke() {
                return new qj8(true, 0, 2, null);
            }
        }

        private a() {
        }

        @o55
        public static /* synthetic */ void getSetCompositeKeyHash$annotations() {
        }

        @dza
        public final dm6<hm2> getConstructor() {
            return b;
        }

        @dza
        @o55
        public final wm6<hm2, Integer, u1h> getSetCompositeKeyHash() {
            return j;
        }

        @dza
        public final wm6<hm2, cz3, u1h> getSetDensity() {
            return e;
        }

        @dza
        public final wm6<hm2, ti8, u1h> getSetLayoutDirection() {
            return h;
        }

        @dza
        public final wm6<hm2, iy9, u1h> getSetMeasurePolicy() {
            return g;
        }

        @dza
        public final wm6<hm2, androidx.compose.ui.e, u1h> getSetModifier() {
            return d;
        }

        @dza
        public final wm6<hm2, wn2, u1h> getSetResolvedCompositionLocals() {
            return f;
        }

        @dza
        public final wm6<hm2, bgh, u1h> getSetViewConfiguration() {
            return i;
        }

        @dza
        public final dm6<hm2> getVirtualConstructor() {
            return c;
        }
    }

    @o55
    static /* synthetic */ void getCompositeKeyHash$annotations() {
    }

    int getCompositeKeyHash();

    @dza
    wn2 getCompositionLocalMap();

    @dza
    cz3 getDensity();

    @dza
    ti8 getLayoutDirection();

    @dza
    iy9 getMeasurePolicy();

    @dza
    e getModifier();

    @dza
    bgh getViewConfiguration();

    void setCompositeKeyHash(int i);

    void setCompositionLocalMap(@dza wn2 wn2Var);

    void setDensity(@dza cz3 cz3Var);

    void setLayoutDirection(@dza ti8 ti8Var);

    void setMeasurePolicy(@dza iy9 iy9Var);

    void setModifier(@dza e eVar);

    void setViewConfiguration(@dza bgh bghVar);
}
