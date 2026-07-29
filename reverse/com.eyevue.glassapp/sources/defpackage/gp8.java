package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridIntervalContent.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridIntervalContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
public final class gp8 extends vm8<fp8> implements xp8 {
    public static final int d = 8;

    @dza
    public final xoa<fp8> b = new xoa<>();

    @dza
    public final eq8 c = new eq8(getIntervals());

    public static final class a extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj) {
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

    public static final class b extends ah8 implements gm6<Integer, Object> {
        public final /* synthetic */ Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj) {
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

    public static final class c extends ah8 implements gm6<Integer, pdf> {
        public final /* synthetic */ pdf a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(pdf pdfVar) {
            super(1);
            this.a = pdfVar;
        }

        @dza
        public final pdf invoke(int i) {
            return this.a;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ pdf invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static final class d extends ah8 implements en6<lp8, Integer, jm2, Integer, u1h> {
        public final /* synthetic */ an6<lp8, jm2, Integer, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(an6<? super lp8, ? super jm2, ? super Integer, u1h> an6Var) {
            super(4);
            this.a = an6Var;
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(lp8 lp8Var, Integer num, jm2 jm2Var, Integer num2) {
            invoke(lp8Var, num.intValue(), jm2Var, num2.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@dza lp8 lp8Var, int i, @k1b jm2 jm2Var, int i2) {
            if ((i2 & 6) == 0) {
                i2 |= jm2Var.changed(lp8Var) ? 4 : 2;
            }
            if ((i2 & 131) == 130 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(657818596, i2, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent.item.<anonymous> (LazyStaggeredGridIntervalContent.kt:47)");
            }
            this.a.invoke(lp8Var, jm2Var, Integer.valueOf(i2 & 14));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public gp8(@dza gm6<? super xp8, u1h> gm6Var) {
        gm6Var.invoke(this);
    }

    @dza
    public final eq8 getSpanProvider() {
        return this.c;
    }

    @Override // defpackage.xp8
    public void item(@k1b Object obj, @k1b Object obj2, @k1b pdf pdfVar, @dza an6<? super lp8, ? super jm2, ? super Integer, u1h> an6Var) {
        items(1, obj != null ? new a(obj) : null, new b(obj2), pdfVar != null ? new c(pdfVar) : null, wk2.composableLambdaInstance(657818596, true, new d(an6Var)));
    }

    @Override // defpackage.xp8
    public void items(int i, @k1b gm6<? super Integer, ? extends Object> gm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @k1b gm6<? super Integer, pdf> gm6Var3, @dza en6<? super lp8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        getIntervals().addInterval(i, new fp8(gm6Var, gm6Var2, gm6Var3, en6Var));
    }

    @Override // defpackage.vm8
    @dza
    public xoa<fp8> getIntervals() {
        return this.b;
    }
}
