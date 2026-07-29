package defpackage;

import java.util.List;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@u55
public final class ao8 implements zn8 {

    @dza
    public final ro8 a;

    @dza
    public final xn8 b;

    @dza
    public final androidx.compose.foundation.lazy.a c;

    @dza
    public final androidx.compose.foundation.lazy.layout.b d;

    @p9f({"SMAP\nLazyListItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderImpl$Item$1\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,106:1\n60#2,3:107\n*S KotlinDebug\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderImpl$Item$1\n*L\n78#1:107,3\n*E\n"})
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
                qm2.traceEventStart(-824725566, i, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item.<anonymous> (LazyListItemProvider.kt:77)");
            }
            xn8 xn8Var = ao8.this.b;
            int i2 = this.b;
            ao8 ao8Var = ao8.this;
            d08.a<wn8> aVar = xn8Var.getIntervals().get(i2);
            aVar.getValue().getItem().invoke(ao8Var.getItemScope(), Integer.valueOf(i2 - aVar.getStartIndex()), jm2Var, 0);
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
            ao8.this.Item(this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public ao8(@dza ro8 ro8Var, @dza xn8 xn8Var, @dza androidx.compose.foundation.lazy.a aVar, @dza androidx.compose.foundation.lazy.layout.b bVar) {
        this.a = ro8Var;
        this.b = xn8Var;
        this.c = aVar;
        this.d = bVar;
    }

    @Override // defpackage.an8
    @rk2
    public void Item(int i, @dza Object obj, @k1b jm2 jm2Var, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-462424778);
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
                qm2.traceEventStart(-462424778, i3, -1, "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item (LazyListItemProvider.kt:75)");
            }
            ln8.LazyLayoutPinnableItem(obj, i, this.a.getPinnedItems$foundation_release(), wk2.rememberComposableLambda(-824725566, true, new a(i), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, ((i3 >> 3) & 14) | gu1.l | ((i3 << 3) & 112));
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
        if (obj instanceof ao8) {
            return t08.areEqual(this.b, ((ao8) obj).b);
        }
        return false;
    }

    @Override // defpackage.an8
    @k1b
    public Object getContentType(int i) {
        return this.b.getContentType(i);
    }

    @Override // defpackage.zn8
    @dza
    public List<Integer> getHeaderIndexes() {
        return this.b.getHeaderIndexes();
    }

    @Override // defpackage.an8
    public int getIndex(@dza Object obj) {
        return getKeyIndexMap().getIndex(obj);
    }

    @Override // defpackage.an8
    public int getItemCount() {
        return this.b.getItemCount();
    }

    @Override // defpackage.zn8
    @dza
    public androidx.compose.foundation.lazy.a getItemScope() {
        return this.c;
    }

    @Override // defpackage.an8
    @dza
    public Object getKey(int i) {
        Object key = getKeyIndexMap().getKey(i);
        return key == null ? this.b.getKey(i) : key;
    }

    @Override // defpackage.zn8
    @dza
    public androidx.compose.foundation.lazy.layout.b getKeyIndexMap() {
        return this.d;
    }

    public int hashCode() {
        return this.b.hashCode();
    }
}
