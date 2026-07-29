package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lkd implements dm6<u1h> {

    @dza
    public final wl6 a;

    @dza
    public final dm6<Boolean> b;

    @dza
    public final t7f c;

    @dza
    public final gm6<dm6<Boolean>, u1h> d;

    public /* synthetic */ class a extends eo6 implements gm6<dm6<? extends Boolean>, u1h> {
        public a(Object obj) {
            super(1, obj, lkd.class, "observeReporter", "observeReporter(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dm6<? extends Boolean> dm6Var) {
            invoke2((dm6<Boolean>) dm6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dm6<Boolean> dm6Var) {
            ((lkd) this.receiver).observeReporter(dm6Var);
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.a a;
        public final /* synthetic */ dm6<Boolean> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gdd.a aVar, dm6<Boolean> dm6Var) {
            super(0);
            this.a = aVar;
            this.b = dm6Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.a = this.b.invoke().booleanValue();
        }
    }

    public static final class c extends ah8 implements gm6<dm6<? extends u1h>, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dm6<u1h> dm6Var) {
            dm6Var.invoke();
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dm6<? extends u1h> dm6Var) {
            invoke2((dm6<u1h>) dm6Var);
            return u1h.a;
        }
    }

    public lkd(@dza wl6 wl6Var, @dza dm6<Boolean> dm6Var) {
        this.a = wl6Var;
        this.b = dm6Var;
        t7f t7fVar = new t7f(c.a);
        t7fVar.start();
        this.c = t7fVar;
        this.d = new a(this);
        wl6Var.addOnReportDrawnListener(this);
        if (wl6Var.isFullyDrawnReported()) {
            return;
        }
        wl6Var.addReporter();
        observeReporter(dm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeReporter(dm6<Boolean> dm6Var) {
        gdd.a aVar = new gdd.a();
        this.c.observeReads(dm6Var, this.d, new b(aVar, dm6Var));
        if (aVar.a) {
            removeReporter();
        }
    }

    @Override // defpackage.dm6
    public /* bridge */ /* synthetic */ u1h invoke() {
        invoke2();
        return u1h.a;
    }

    public final void removeReporter() {
        this.c.clear(this.b);
        if (!this.a.isFullyDrawnReported()) {
            this.a.removeReporter();
        }
        invoke2();
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public void invoke2() {
        this.c.clear();
        this.c.stop();
    }
}
