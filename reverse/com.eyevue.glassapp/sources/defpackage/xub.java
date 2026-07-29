package defpackage;

import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@u55
public final class xub implements an8 {
    public static final int e = 0;

    @dza
    public final kvb a;

    @dza
    public final vm8<rub> b;

    @dza
    public final androidx.compose.foundation.lazy.layout.b c;

    @dza
    public final cvb d = cvb.a;

    @p9f({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider$Item$1\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,397:1\n60#2,3:398\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider$Item$1\n*L\n209#1:398,3\n*E\n"})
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
                qm2.traceEventStart(1142237095, i, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item.<anonymous> (LazyLayoutPager.kt:208)");
            }
            vm8 vm8Var = xub.this.b;
            int i2 = this.b;
            xub xubVar = xub.this;
            d08.a aVar = vm8Var.getIntervals().get(i2);
            ((rub) aVar.getValue()).getItem().invoke(xubVar.d, Integer.valueOf(i2 - aVar.getStartIndex()), jm2Var, 0);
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
            xub.this.Item(this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public xub(@dza kvb kvbVar, @dza vm8<rub> vm8Var, @dza androidx.compose.foundation.lazy.layout.b bVar) {
        this.a = kvbVar;
        this.b = vm8Var;
        this.c = bVar;
    }

    @Override // defpackage.an8
    @rk2
    public void Item(int i, @dza Object obj, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1201380429);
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
                qm2.traceEventStart(-1201380429, i3, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item (LazyLayoutPager.kt:206)");
            }
            ln8.LazyLayoutPinnableItem(obj, i, this.a.getPinnedPages$foundation_release(), wk2.rememberComposableLambda(1142237095, true, new a(i), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, ((i3 >> 3) & 14) | gu1.l | ((i3 << 3) & 112));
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
        if (obj instanceof xub) {
            return t08.areEqual(this.b, ((xub) obj).b);
        }
        return false;
    }

    @Override // defpackage.an8
    public int getIndex(@dza Object obj) {
        return this.c.getIndex(obj);
    }

    @Override // defpackage.an8
    public int getItemCount() {
        return this.b.getItemCount();
    }

    @Override // defpackage.an8
    @dza
    public Object getKey(int i) {
        Object key = this.c.getKey(i);
        return key == null ? this.b.getKey(i) : key;
    }

    public int hashCode() {
        return this.b.hashCode();
    }
}
