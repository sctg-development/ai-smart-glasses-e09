package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,256:1\n151#2,3:257\n33#2,4:260\n154#2,2:264\n38#2:266\n156#2:267\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/FontFamilyResolverImpl\n*L\n47#1:257,3\n47#1:260,4\n47#1:264,2\n47#1:266\n47#1:267\n*E\n"})
public final class nc6 implements lc6.b {
    public static final int g = 8;

    @dza
    public final wfc a;

    @dza
    public final ngc b;

    @dza
    public final jwg c;

    @dza
    public final uc6 d;

    @dza
    public final vfc e;

    @dza
    public final gm6<iwg, Object> f;

    public static final class a extends ah8 implements gm6<iwg, Object> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Object invoke(@dza iwg iwgVar) {
            return nc6.this.resolve(iwg.m2334copye1PVR60$default(iwgVar, null, null, 0, 0, null, 30, null)).getValue();
        }
    }

    @si3(c = "androidx.compose.ui.text.font.FontFamilyResolverImpl", f = "FontFamilyResolver.kt", i = {0, 0}, l = {45}, m = "preload", n = {"this", itg.L}, s = {"L$0", "L$1"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return nc6.this.preload(null, this);
        }
    }

    public static final class c extends ah8 implements gm6<iwg, kwg> {

        public static final class a extends ah8 implements gm6<kwg.b, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(kwg.b bVar) {
                invoke2(bVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza kwg.b bVar) {
            }
        }

        public static final class b extends ah8 implements gm6<kwg.b, u1h> {
            public static final b a = new b();

            public b() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(kwg.b bVar) {
                invoke2(bVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza kwg.b bVar) {
            }
        }

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final kwg invoke(@dza iwg iwgVar) {
            kwg kwgVarResolve = nc6.this.d.resolve(iwgVar, nc6.this.getPlatformFontLoader$ui_text_release(), a.a, nc6.this.f);
            if (kwgVarResolve == null && (kwgVarResolve = nc6.this.e.resolve(iwgVar, nc6.this.getPlatformFontLoader$ui_text_release(), b.a, nc6.this.f)) == null) {
                throw new IllegalStateException("Could not load font");
            }
            return kwgVarResolve;
        }
    }

    public static final class d extends ah8 implements gm6<gm6<? super kwg, ? extends u1h>, kwg> {
        public final /* synthetic */ iwg b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(iwg iwgVar) {
            super(1);
            this.b = iwgVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ kwg invoke(gm6<? super kwg, ? extends u1h> gm6Var) {
            return invoke2((gm6<? super kwg, u1h>) gm6Var);
        }

        @dza
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final kwg invoke2(@dza gm6<? super kwg, u1h> gm6Var) {
            kwg kwgVarResolve = nc6.this.d.resolve(this.b, nc6.this.getPlatformFontLoader$ui_text_release(), gm6Var, nc6.this.f);
            if (kwgVarResolve == null && (kwgVarResolve = nc6.this.e.resolve(this.b, nc6.this.getPlatformFontLoader$ui_text_release(), gm6Var, nc6.this.f)) == null) {
                throw new IllegalStateException("Could not load font");
            }
            return kwgVarResolve;
        }
    }

    public nc6(@dza wfc wfcVar, @dza ngc ngcVar, @dza jwg jwgVar, @dza uc6 uc6Var, @dza vfc vfcVar) {
        this.a = wfcVar;
        this.b = ngcVar;
        this.c = jwgVar;
        this.d = uc6Var;
        this.e = vfcVar;
        this.f = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bff<Object> resolve(iwg iwgVar) {
        return this.c.runCached(iwgVar, new d(iwgVar));
    }

    @dza
    public final wfc getPlatformFontLoader$ui_text_release() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // lc6.b
    @k1b
    public Object preload(@dza lc6 lc6Var, @dza uy2<? super u1h> uy2Var) {
        b bVar;
        nc6 nc6Var;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            if (!(lc6Var instanceof tc6)) {
                return u1h.a;
            }
            uc6 uc6Var = this.d;
            wfc wfcVar = this.a;
            bVar.a = this;
            bVar.b = lc6Var;
            bVar.e = 1;
            if (uc6Var.preload(lc6Var, wfcVar, bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            nc6Var = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lc6Var = (lc6) bVar.b;
            nc6Var = (nc6) bVar.a;
            opd.throwOnFailure(obj);
        }
        List<fc6> fonts = ((tc6) lc6Var).getFonts();
        ArrayList arrayList = new ArrayList(fonts.size());
        int size = fonts.size();
        for (int i3 = 0; i3 < size; i3++) {
            fc6 fc6Var = fonts.get(i3);
            arrayList.add(new iwg(nc6Var.b.interceptFontFamily(lc6Var), nc6Var.b.interceptFontWeight(fc6Var.getWeight()), nc6Var.b.m3416interceptFontStyleT2F_aPo(fc6Var.mo1790getStyle_LCdwA()), od6.b.m3579getAllGVVA2EU(), nc6Var.a.getCacheKey(), null));
        }
        nc6Var.c.preWarmCache(arrayList, nc6Var.new c());
        return u1h.a;
    }

    @Override // lc6.b
    @dza
    /* JADX INFO: renamed from: resolve-DPcqOEQ */
    public bff<Object> mo3055resolveDPcqOEQ(@k1b lc6 lc6Var, @dza rd6 rd6Var, int i, int i2) {
        return resolve(new iwg(this.b.interceptFontFamily(lc6Var), this.b.interceptFontWeight(rd6Var), this.b.m3416interceptFontStyleT2F_aPo(i), this.b.m3417interceptFontSynthesisMscr08Y(i2), this.a.getCacheKey(), null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nc6(wfc wfcVar, ngc ngcVar, jwg jwgVar, uc6 uc6Var, vfc vfcVar, int i, oo3 oo3Var) {
        this(wfcVar, (i & 2) != 0 ? ngc.a.getDefault$ui_text_release() : ngcVar, (i & 4) != 0 ? oc6.getGlobalTypefaceRequestCache() : jwgVar, (i & 8) != 0 ? new uc6(oc6.getGlobalAsyncTypefaceCache(), null, 2, 0 == true ? 1 : 0) : uc6Var, (i & 16) != 0 ? new vfc() : vfcVar);
    }
}
