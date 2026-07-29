package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class itb {
    public static final int i = t7f.k;

    @dza
    public final t7f a;

    @dza
    public final gm6<qj8, u1h> b = f.a;

    @dza
    public final gm6<qj8, u1h> c = g.a;

    @dza
    public final gm6<qj8, u1h> d = h.a;

    @dza
    public final gm6<qj8, u1h> e = b.a;

    @dza
    public final gm6<qj8, u1h> f = c.a;

    @dza
    public final gm6<qj8, u1h> g = d.a;

    @dza
    public final gm6<qj8, u1h> h = e.a;

    public static final class a extends ah8 implements gm6<Object, Boolean> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza Object obj) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
            return Boolean.valueOf(!((htb) obj).isValidOwnerScope());
        }
    }

    public static final class b extends ah8 implements gm6<qj8, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            if (qj8Var.isValidOwnerScope()) {
                qj8.requestRelayout$ui_release$default(qj8Var, false, 1, null);
            }
        }
    }

    public static final class c extends ah8 implements gm6<qj8, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            if (qj8Var.isValidOwnerScope()) {
                qj8.requestRelayout$ui_release$default(qj8Var, false, 1, null);
            }
        }
    }

    public static final class d extends ah8 implements gm6<qj8, u1h> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            if (qj8Var.isValidOwnerScope()) {
                qj8.requestLookaheadRelayout$ui_release$default(qj8Var, false, 1, null);
            }
        }
    }

    public static final class e extends ah8 implements gm6<qj8, u1h> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            if (qj8Var.isValidOwnerScope()) {
                qj8.requestLookaheadRelayout$ui_release$default(qj8Var, false, 1, null);
            }
        }
    }

    public static final class f extends ah8 implements gm6<qj8, u1h> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            if (qj8Var.isValidOwnerScope()) {
                qj8.requestLookaheadRemeasure$ui_release$default(qj8Var, false, false, false, 7, null);
            }
        }
    }

    public static final class g extends ah8 implements gm6<qj8, u1h> {
        public static final g a = new g();

        public g() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            if (qj8Var.isValidOwnerScope()) {
                qj8.requestRemeasure$ui_release$default(qj8Var, false, false, false, 7, null);
            }
        }
    }

    public static final class h extends ah8 implements gm6<qj8, u1h> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            if (qj8Var.isValidOwnerScope()) {
                qj8Var.invalidateSemantics$ui_release();
            }
        }
    }

    public itb(@dza gm6<? super dm6<u1h>, u1h> gm6Var) {
        this.a = new t7f(gm6Var);
    }

    public static /* synthetic */ void observeLayoutModifierSnapshotReads$ui_release$default(itb itbVar, qj8 qj8Var, boolean z, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        itbVar.observeLayoutModifierSnapshotReads$ui_release(qj8Var, z, dm6Var);
    }

    public static /* synthetic */ void observeLayoutSnapshotReads$ui_release$default(itb itbVar, qj8 qj8Var, boolean z, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        itbVar.observeLayoutSnapshotReads$ui_release(qj8Var, z, dm6Var);
    }

    public static /* synthetic */ void observeMeasureSnapshotReads$ui_release$default(itb itbVar, qj8 qj8Var, boolean z, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        itbVar.observeMeasureSnapshotReads$ui_release(qj8Var, z, dm6Var);
    }

    public final void clear$ui_release(@dza Object obj) {
        this.a.clear(obj);
    }

    public final void clearInvalidObservations$ui_release() {
        this.a.clearIf(a.a);
    }

    public final void observeLayoutModifierSnapshotReads$ui_release(@dza qj8 qj8Var, boolean z, @dza dm6<u1h> dm6Var) {
        if (!z || qj8Var.getLookaheadRoot$ui_release() == null) {
            observeReads$ui_release(qj8Var, this.f, dm6Var);
        } else {
            observeReads$ui_release(qj8Var, this.g, dm6Var);
        }
    }

    public final void observeLayoutSnapshotReads$ui_release(@dza qj8 qj8Var, boolean z, @dza dm6<u1h> dm6Var) {
        if (!z || qj8Var.getLookaheadRoot$ui_release() == null) {
            observeReads$ui_release(qj8Var, this.e, dm6Var);
        } else {
            observeReads$ui_release(qj8Var, this.h, dm6Var);
        }
    }

    public final void observeMeasureSnapshotReads$ui_release(@dza qj8 qj8Var, boolean z, @dza dm6<u1h> dm6Var) {
        if (!z || qj8Var.getLookaheadRoot$ui_release() == null) {
            observeReads$ui_release(qj8Var, this.c, dm6Var);
        } else {
            observeReads$ui_release(qj8Var, this.b, dm6Var);
        }
    }

    public final <T extends htb> void observeReads$ui_release(@dza T t, @dza gm6<? super T, u1h> gm6Var, @dza dm6<u1h> dm6Var) {
        this.a.observeReads(t, gm6Var, dm6Var);
    }

    public final void observeSemanticsReads$ui_release(@dza qj8 qj8Var, @dza dm6<u1h> dm6Var) {
        observeReads$ui_release(qj8Var, this.d, dm6Var);
    }

    public final void startObserving$ui_release() {
        this.a.start();
    }

    public final void stopObserving$ui_release() {
        this.a.stop();
        this.a.clear();
    }
}
