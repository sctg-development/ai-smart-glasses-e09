package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lb2 extends p0 implements kb2 {

    @k1b
    public String A1;

    @k1b
    public dm6<u1h> B1;

    @k1b
    public dm6<u1h> C1;

    public static final class a extends ah8 implements dm6<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            dm6 dm6Var = lb2.this.B1;
            if (dm6Var != null) {
                dm6Var.invoke();
            }
            return Boolean.TRUE;
        }
    }

    public static final class b extends ah8 implements gm6<kib, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m3050invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m3050invokek4lQ0M(long j) {
            dm6 dm6Var = lb2.this.C1;
            if (dm6Var != null) {
                dm6Var.invoke();
            }
        }
    }

    public static final class c extends ah8 implements gm6<kib, u1h> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m3051invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m3051invokek4lQ0M(long j) {
            dm6 dm6Var = lb2.this.B1;
            if (dm6Var != null) {
                dm6Var.invoke();
            }
        }
    }

    @si3(c = "androidx.compose.foundation.CombinedClickableNodeImpl$clickPointerInput$4", f = "Clickable.kt", i = {}, l = {787}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements an6<vsc, kib, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ long c;

        public d(uy2<? super d> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(vsc vscVar, kib kibVar, uy2<? super u1h> uy2Var) {
            return m3052invoked4ec7I(vscVar, kibVar.m2909unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m3052invoked4ec7I(@dza vsc vscVar, long j, @k1b uy2<? super u1h> uy2Var) {
            d dVar = lb2.this.new d(uy2Var);
            dVar.b = vscVar;
            dVar.c = j;
            return dVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                vsc vscVar = (vsc) this.b;
                long j = this.c;
                if (lb2.this.getEnabled()) {
                    lb2 lb2Var = lb2.this;
                    this.a = 1;
                    if (lb2Var.e(vscVar, j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public static final class e extends ah8 implements gm6<kib, u1h> {
        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m3053invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m3053invokek4lQ0M(long j) {
            if (lb2.this.getEnabled()) {
                lb2.this.d().invoke();
            }
        }
    }

    public /* synthetic */ lb2(dm6 dm6Var, String str, dm6 dm6Var2, dm6 dm6Var3, voa voaVar, ho7 ho7Var, boolean z, String str2, asd asdVar, oo3 oo3Var) {
        this(dm6Var, str, dm6Var2, dm6Var3, voaVar, ho7Var, z, str2, asdVar);
    }

    @Override // defpackage.p0
    public void applyAdditionalSemantics(@dza dfe dfeVar) {
        if (this.B1 != null) {
            afe.onLongClick(dfeVar, this.A1, new a());
        }
    }

    @Override // defpackage.p0
    @k1b
    public Object clickPointerInput(@dza zkc zkcVar, @dza uy2<? super u1h> uy2Var) {
        Object objDetectTapGestures = exf.detectTapGestures(zkcVar, (!getEnabled() || this.C1 == null) ? null : new b(), (!getEnabled() || this.B1 == null) ? null : new c(), new d(null), new e(), uy2Var);
        return objDetectTapGestures == w08.getCOROUTINE_SUSPENDED() ? objDetectTapGestures : u1h.a;
    }

    @Override // defpackage.kb2
    /* JADX INFO: renamed from: update-nSzSaCc */
    public void mo2569updatenSzSaCc(@dza dm6<u1h> dm6Var, @k1b String str, @k1b dm6<u1h> dm6Var2, @k1b dm6<u1h> dm6Var3, @k1b voa voaVar, @k1b ho7 ho7Var, boolean z, @k1b String str2, @k1b asd asdVar) {
        boolean z2;
        if (!t08.areEqual(this.A1, str)) {
            this.A1 = str;
            ree.invalidateSemantics(this);
        }
        if ((this.B1 == null) != (dm6Var2 == null)) {
            c();
            ree.invalidateSemantics(this);
            z2 = true;
        } else {
            z2 = false;
        }
        this.B1 = dm6Var2;
        if ((this.C1 == null) != (dm6Var3 == null)) {
            z2 = true;
        }
        this.C1 = dm6Var3;
        boolean z3 = getEnabled() != z ? true : z2;
        g(voaVar, ho7Var, z, str2, asdVar, dm6Var);
        if (z3) {
            f();
        }
    }

    private lb2(dm6<u1h> dm6Var, String str, dm6<u1h> dm6Var2, dm6<u1h> dm6Var3, voa voaVar, ho7 ho7Var, boolean z, String str2, asd asdVar) {
        super(voaVar, ho7Var, z, str2, asdVar, dm6Var, null);
        this.A1 = str;
        this.B1 = dm6Var2;
        this.C1 = dm6Var3;
    }
}
