package defpackage;

import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
public final class jp8 implements ip8 {

    @dza
    public final fq8 a;

    @dza
    public final gp8 b;

    @dza
    public final androidx.compose.foundation.lazy.layout.b c;

    @p9f({"SMAP\nLazyStaggeredGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderImpl$Item$1\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,100:1\n60#2,3:101\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderImpl$Item$1\n*L\n79#1:101,3\n*E\n"})
    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(2);
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(608834466, i, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item.<anonymous> (LazyStaggeredGridItemProvider.kt:78)");
            }
            gp8 gp8Var = jp8.this.b;
            int i2 = this.b;
            d08.a<fp8> aVar = gp8Var.getIntervals().get(i2);
            aVar.getValue().getItem().invoke(mp8.a, Integer.valueOf(i2 - aVar.getStartIndex()), jm2Var, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, Object obj, int i2) {
            super(2);
            this.b = i;
            this.c = obj;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            jp8.this.Item(this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public jp8(@dza fq8 fq8Var, @dza gp8 gp8Var, @dza androidx.compose.foundation.lazy.layout.b bVar) {
        this.a = fq8Var;
        this.b = gp8Var;
        this.c = bVar;
    }

    @Override // defpackage.an8
    @rk2
    public void Item(int i, @dza Object obj, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(89098518);
        if ((i2 & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(this) ? 256 : 128;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(89098518, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item (LazyStaggeredGridItemProvider.kt:76)");
            }
            ln8.LazyLayoutPinnableItem(obj, i, this.a.getPinnedItems$foundation_release(), wk2.rememberComposableLambda(608834466, true, new a(i), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, ((i3 >> 3) & 14) | gu1.l | ((i3 << 3) & 112));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(i, obj, i2));
        }
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jp8) {
            return t08.areEqual(this.b, ((jp8) obj).b);
        }
        return false;
    }

    @Override // defpackage.an8
    @k1b
    public Object getContentType(int i) {
        return this.b.getContentType(i);
    }

    @Override // defpackage.an8
    public int getIndex(@dza Object obj) {
        return getKeyIndexMap().getIndex(obj);
    }

    @Override // defpackage.an8
    public int getItemCount() {
        return this.b.getItemCount();
    }

    @Override // defpackage.an8
    @dza
    public Object getKey(int i) {
        Object key = getKeyIndexMap().getKey(i);
        return key == null ? this.b.getKey(i) : key;
    }

    @Override // defpackage.ip8
    @dza
    public androidx.compose.foundation.lazy.layout.b getKeyIndexMap() {
        return this.c;
    }

    @Override // defpackage.ip8
    @dza
    public eq8 getSpanProvider() {
        return this.b.getSpanProvider();
    }

    public int hashCode() {
        return this.b.hashCode();
    }
}
