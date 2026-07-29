package defpackage;

import androidx.mediarouter.media.j;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,566:1\n1223#2,6:567\n1223#2,6:573\n1223#2,6:579\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n*L\n73#1:567,6\n98#1:573,6\n100#1:579,6\n*E\n"})
public final class gm8 {

    @dza
    public static final ml8 a;

    public static final class a implements jy9 {
        public final int a;
        public final int b;

        @dza
        public final Map<pm, Integer> c = pg9.emptyMap();

        public static /* synthetic */ void getAlignmentLines$annotations() {
        }

        @Override // defpackage.jy9
        @dza
        public Map<pm, Integer> getAlignmentLines() {
            return this.c;
        }

        @Override // defpackage.jy9
        public int getHeight() {
            return this.b;
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.a;
        }

        @Override // defpackage.jy9
        public void placeChildren() {
        }
    }

    public static final class b extends ah8 implements gm6<Integer, List<? extends zvb<? extends Integer, ? extends ku2>>> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ List<? extends zvb<? extends Integer, ? extends ku2>> invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final List<zvb<Integer, ku2>> invoke(int i) {
            return t82.emptyList();
        }
    }

    public static final class c extends ah8 implements dm6<fm8> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(0);
            this.a = i;
            this.b = i2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final fm8 invoke() {
            return new fm8(this.a, this.b);
        }
    }

    public static final class d extends ah8 implements dm6<fm8> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ tl8 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2, tl8 tl8Var) {
            super(0);
            this.a = i;
            this.b = i2;
            this.c = tl8Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final fm8 invoke() {
            return new fm8(this.a, this.b, this.c);
        }
    }

    static {
        a aVar = new a();
        List listEmptyList = t82.emptyList();
        xqb xqbVar = xqb.Vertical;
        a = new ml8(null, 0, false, 0.0f, aVar, false, s13.CoroutineScope(tr4.a), ez3.Density$default(1.0f, 0.0f, 2, null), 0, b.a, listEmptyList, 0, 0, 0, false, xqbVar, 0, 0);
    }

    @dza
    @rk2
    public static final fm8 rememberLazyGridState(int i, int i2, @k1b jm2 jm2Var, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(29186956, i3, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:71)");
        }
        Object[] objArr = new Object[0];
        o3e<fm8, ?> saver = fm8.v.getSaver();
        boolean z = ((((i3 & 14) ^ 6) > 4 && jm2Var.changed(i)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) > 32 && jm2Var.changed(i2)) || (i3 & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new c(i, i2);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        fm8 fm8Var = (fm8) egd.rememberSaveable(objArr, (o3e) saver, (String) null, (dm6) objRememberedValue, jm2Var, 0, 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return fm8Var;
    }

    @dza
    @rk2
    @u55
    public static final fm8 rememberLazyGridState(int i, int i2, @k1b tl8 tl8Var, @k1b jm2 jm2Var, int i3, int i4) {
        tl8 tl8Var2;
        int i5 = (i4 & 1) != 0 ? 0 : i;
        int i6 = (i4 & 2) != 0 ? 0 : i2;
        if ((i4 & 4) != 0) {
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = ul8.LazyGridPrefetchStrategy$default(0, 1, null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            tl8Var2 = (tl8) objRememberedValue;
        } else {
            tl8Var2 = tl8Var;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-20335728, i3, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:98)");
        }
        Object[] objArr = {tl8Var2};
        o3e<fm8, ?> o3eVarSaver$foundation_release = fm8.v.saver$foundation_release(tl8Var2);
        boolean z = ((((i3 & 14) ^ 6) > 4 && jm2Var.changed(i5)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) > 32 && jm2Var.changed(i6)) || (i3 & 48) == 32) | ((((i3 & j.b) ^ 384) > 256 && jm2Var.changedInstance(tl8Var2)) || (i3 & 384) == 256);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (z || objRememberedValue2 == jm2.a.getEmpty()) {
            objRememberedValue2 = new d(i5, i6, tl8Var2);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        fm8 fm8Var = (fm8) egd.rememberSaveable(objArr, (o3e) o3eVarSaver$foundation_release, (String) null, (dm6) objRememberedValue2, jm2Var, 0, 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return fm8Var;
    }
}
