package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridIntervalContent.kt\nandroidx/compose/foundation/lazy/grid/LazyGridIntervalContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
@ddf(parameters = 0)
public final class bl8 extends vm8<al8> implements vl8 {

    @dza
    public static final b e = new b(null);
    public static final int f = 8;

    @dza
    public static final wm6<il8, Integer, vy6> g = a.a;

    @dza
    public final dm8 b = new dm8(this);

    @dza
    public final xoa<al8> c = new xoa<>();
    public boolean d;

    public static final class a extends ah8 implements wm6<il8, Integer, vy6> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ vy6 invoke(il8 il8Var, Integer num) {
            return vy6.m4975boximpl(m908invoke_orMbw(il8Var, num.intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m908invoke_orMbw(@dza il8 il8Var, int i) {
            return cm8.GridItemSpan(1);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final wm6<il8, Integer, vy6> getDefaultSpan() {
            return bl8.g;
        }

        private b() {
        }
    }

    public static final class c extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj) {
            super(1);
            this.a = obj;
        }

        @dza
        public final Object invoke(int i) {
            return this.a;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class d extends ah8 implements wm6<il8, Integer, vy6> {
        public final /* synthetic */ gm6<il8, vy6> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(gm6<? super il8, vy6> gm6Var) {
            super(2);
            this.a = gm6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ vy6 invoke(il8 il8Var, Integer num) {
            return vy6.m4975boximpl(m909invoke_orMbw(il8Var, num.intValue()));
        }

        /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
        public final long m909invoke_orMbw(@dza il8 il8Var, int i) {
            return this.a.invoke(il8Var).m4982unboximpl();
        }
    }

    public static final class e extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj) {
            super(1);
            this.a = obj;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        @k1b
        public final Object invoke(int i) {
            return this.a;
        }
    }

    public static final class f extends ah8 implements en6<gl8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ an6<gl8, jm2, Integer, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(an6<? super gl8, ? super jm2, ? super Integer, u1h> an6Var) {
            super(4);
            this.a = an6Var;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(gl8 gl8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(gl8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@dza gl8 gl8Var, int i, @k1b jm2 jm2Var, int i2) {
            if ((i2 & 6) == 0) {
                i2 |= jm2Var.changed(gl8Var) ? 4 : 2;
            }
            if ((i2 & 131) == 130 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-34608120, i2, -1, "androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.item.<anonymous> (LazyGridIntervalContent.kt:49)");
            }
            this.a.invoke(gl8Var, jm2Var, Integer.valueOf(i2 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public bl8(@dza gm6<? super vl8, u1h> gm6Var) {
        gm6Var.invoke(this);
    }

    public final boolean getHasCustomSpans$foundation_release() {
        return this.d;
    }

    @dza
    public final dm8 getSpanLayoutProvider$foundation_release() {
        return this.b;
    }

    @Override // defpackage.vl8
    public void item(@k1b Object obj, @k1b gm6<? super il8, vy6> gm6Var, @k1b Object obj2, @dza an6<? super gl8, ? super jm2, ? super Integer, u1h> an6Var) {
        getIntervals().addInterval(1, new al8(obj != null ? new c(obj) : null, gm6Var != null ? new d(gm6Var) : g, new e(obj2), wk2.composableLambdaInstance(-34608120, true, new f(an6Var))));
        if (gm6Var != null) {
            this.d = true;
        }
    }

    @Override // defpackage.vl8
    public void items(int i, @k1b gm6<? super Integer, ? extends Object> gm6Var, @k1b wm6<? super il8, ? super Integer, vy6> wm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @dza en6<? super gl8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        getIntervals().addInterval(i, new al8(gm6Var, wm6Var == null ? g : wm6Var, gm6Var2, en6Var));
        if (wm6Var != null) {
            this.d = true;
        }
    }

    public final void setHasCustomSpans$foundation_release(boolean z) {
        this.d = z;
    }

    @Override // defpackage.vm8
    @dza
    public xoa<al8> getIntervals() {
        return this.c;
    }
}
