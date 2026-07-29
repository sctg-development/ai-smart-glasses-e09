package defpackage;

import androidx.mediarouter.media.j;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,673:1\n1223#2,6:674\n1223#2,6:680\n1223#2,6:686\n148#3:692\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListStateKt\n*L\n82#1:674,6\n107#1:680,6\n109#1:686,6\n642#1:692\n*E\n"})
public final class so8 {
    public static final float a = yf4.m5426constructorimpl(1);

    @dza
    public static final fo8 b = new fo8(null, 0, false, 0.0f, new a(), 0.0f, false, s13.CoroutineScope(tr4.a), ez3.Density$default(1.0f, 0.0f, 2, null), nu2.Constraints$default(0, 0, 0, 0, 15, null), t82.emptyList(), 0, 0, 0, false, xqb.Vertical, 0, 0, null);
    public static final int c = 100;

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

    public static final class b extends ah8 implements dm6<ro8> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.a = i;
            this.b = i2;
        }

        @Override // defpackage.dm6
        @dza
        public final ro8 invoke() {
            return new ro8(this.a, this.b);
        }
    }

    public static final class c extends ah8 implements dm6<ro8> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ ko8 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, ko8 ko8Var) {
            super(0);
            this.a = i;
            this.b = i2;
            this.c = ko8Var;
        }

        @Override // defpackage.dm6
        @dza
        public final ro8 invoke() {
            return new ro8(this.a, this.b, this.c);
        }
    }

    @dza
    @rk2
    public static final ro8 rememberLazyListState(int i, int i2, @k1b jm2 jm2Var, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1470655220, i3, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:80)");
        }
        Object[] objArr = new Object[0];
        o3e<ro8, ?> saver = ro8.y.getSaver();
        boolean z = ((((i3 & 14) ^ 6) > 4 && jm2Var.changed(i)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) > 32 && jm2Var.changed(i2)) || (i3 & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new b(i, i2);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        ro8 ro8Var = (ro8) egd.rememberSaveable(objArr, (o3e) saver, (String) null, (dm6) objRememberedValue, jm2Var, 0, 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return ro8Var;
    }

    @dza
    @rk2
    @u55
    public static final ro8 rememberLazyListState(int i, int i2, @k1b ko8 ko8Var, @k1b jm2 jm2Var, int i3, int i4) {
        ko8 ko8Var2;
        int i5 = (i4 & 1) != 0 ? 0 : i;
        int i6 = (i4 & 2) != 0 ? 0 : i2;
        if ((i4 & 4) != 0) {
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = lo8.LazyListPrefetchStrategy$default(0, 1, null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            ko8Var2 = (ko8) objRememberedValue;
        } else {
            ko8Var2 = ko8Var;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1287535208, i3, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:107)");
        }
        Object[] objArr = {ko8Var2};
        o3e<ro8, ?> o3eVarSaver$foundation_release = ro8.y.saver$foundation_release(ko8Var2);
        boolean z = ((((i3 & 14) ^ 6) > 4 && jm2Var.changed(i5)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) > 32 && jm2Var.changed(i6)) || (i3 & 48) == 32) | ((((i3 & j.b) ^ 384) > 256 && jm2Var.changedInstance(ko8Var2)) || (i3 & 384) == 256);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (z || objRememberedValue2 == jm2.a.getEmpty()) {
            objRememberedValue2 = new c(i5, i6, ko8Var2);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        ro8 ro8Var = (ro8) egd.rememberSaveable(objArr, (o3e) o3eVarSaver$foundation_release, (String) null, (dm6) objRememberedValue2, jm2Var, 0, 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return ro8Var;
    }
}
