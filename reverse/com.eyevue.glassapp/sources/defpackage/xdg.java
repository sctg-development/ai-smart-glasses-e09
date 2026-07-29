package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xdg extends g02 {
    public boolean B1;

    @dza
    public gm6<? super Boolean, u1h> C1;

    @dza
    public final dm6<u1h> D1;

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gm6<Boolean, u1h> a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super Boolean, u1h> gm6Var, boolean z) {
            super(0);
            this.a = gm6Var;
            this.b = z;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.invoke(Boolean.valueOf(!this.b));
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            xdg.this.C1.invoke(Boolean.valueOf(!xdg.this.B1));
        }
    }

    public /* synthetic */ xdg(boolean z, voa voaVar, ho7 ho7Var, boolean z2, asd asdVar, gm6 gm6Var, oo3 oo3Var) {
        this(z, voaVar, ho7Var, z2, asdVar, gm6Var);
    }

    @Override // defpackage.p0
    public void applyAdditionalSemantics(@dza dfe dfeVar) {
        afe.setToggleableState(dfeVar, zdg.ToggleableState(this.B1));
    }

    @dza
    public final dm6<u1h> get_onClick() {
        return this.D1;
    }

    /* JADX INFO: renamed from: update-QzZPfjk, reason: not valid java name */
    public final void m5193updateQzZPfjk(boolean z, @k1b voa voaVar, @k1b ho7 ho7Var, boolean z2, @k1b asd asdVar, @dza gm6<? super Boolean, u1h> gm6Var) {
        if (this.B1 != z) {
            this.B1 = z;
            ree.invalidateSemantics(this);
        }
        this.C1 = gm6Var;
        super.m1914updateQzZPfjk(voaVar, ho7Var, z2, (String) null, asdVar, this.D1);
    }

    private xdg(boolean z, voa voaVar, ho7 ho7Var, boolean z2, asd asdVar, gm6<? super Boolean, u1h> gm6Var) {
        super(voaVar, ho7Var, z2, null, asdVar, new a(gm6Var, z), null);
        this.B1 = z;
        this.C1 = gm6Var;
        this.D1 = new b();
    }
}
