package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class twc {

    public static final class a extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ l32<Float> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, l32<Float> l32Var, int i) {
            super(1);
            this.a = f;
            this.b = l32Var;
            this.c = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.setProgressBarRangeInfo(dfeVar, new nwc(((Number) y6d.coerceIn(Float.valueOf(this.a), this.b)).floatValue(), this.b, this.c));
        }
    }

    public static final class b extends ah8 implements gm6<dfe, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.setProgressBarRangeInfo(dfeVar, nwc.d.getIndeterminate());
        }
    }

    @dza
    @edf
    public static final e progressSemantics(@dza e eVar, float f, @dza l32<Float> l32Var, @nu7(from = 0) int i) {
        return pee.semantics(eVar, true, new a(f, l32Var, i));
    }

    public static /* synthetic */ e progressSemantics$default(e eVar, float f, l32 l32Var, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            l32Var = x6d.rangeTo(0.0f, 1.0f);
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return progressSemantics(eVar, f, l32Var, i);
    }

    @dza
    @edf
    public static final e progressSemantics(@dza e eVar) {
        return pee.semantics(eVar, true, b.a);
    }
}
