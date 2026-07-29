package defpackage;

import androidx.compose.ui.e;
import androidx.mediarouter.media.j;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,415:1\n33#2,6:416\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope\n*L\n235#1:416,6\n*E\n"})
public final class qx2 {
    public static final int b = 0;

    @dza
    public final p7f<an6<lx2, jm2, Integer, u1h>> a = j7f.mutableStateListOf();

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ lx2 b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(lx2 lx2Var, int i) {
            super(2);
            this.b = lx2Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            qx2.this.Content$foundation_release(this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    @p9f({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuScope$item$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n1#2:416\n*E\n"})
    public static final class b extends ah8 implements an6<lx2, jm2, Integer, u1h> {
        public final /* synthetic */ wm6<jm2, Integer, String> a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ e c;
        public final /* synthetic */ an6<e92, jm2, Integer, u1h> d;
        public final /* synthetic */ dm6<u1h> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(wm6<? super jm2, ? super Integer, String> wm6Var, boolean z, e eVar, an6<? super e92, ? super jm2, ? super Integer, u1h> an6Var, dm6<u1h> dm6Var) {
            super(3);
            this.a = wm6Var;
            this.b = z;
            this.c = eVar;
            this.d = an6Var;
            this.e = dm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(lx2 lx2Var, jm2 jm2Var, Integer num) {
            invoke(lx2Var, jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@dza lx2 lx2Var, @k1b jm2 jm2Var, int i) {
            if ((i & 6) == 0) {
                i |= jm2Var.changed(lx2Var) ? 4 : 2;
            }
            if ((i & 19) == 18 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(262103052, i, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.android.kt:275)");
            }
            String strInvoke = this.a.invoke(jm2Var, 0);
            if (zlf.isBlank(strInvoke)) {
                throw new IllegalStateException("Label must not be blank");
            }
            ux2.ContextMenuItem(strInvoke, this.b, lx2Var, this.c, this.d, this.e, jm2Var, (i << 6) & j.b, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void item$default(qx2 qx2Var, wm6 wm6Var, e eVar, boolean z, an6 an6Var, dm6 dm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            eVar = e.m0;
        }
        e eVar2 = eVar;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            an6Var = null;
        }
        qx2Var.item(wm6Var, eVar2, z2, an6Var, dm6Var);
    }

    @rk2
    public final void Content$foundation_release(@dza lx2 lx2Var, @k1b jm2 jm2Var, int i) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1320309496);
        int i2 = (i & 6) == 0 ? (jm2VarStartRestartGroup.changed(lx2Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changed(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1320309496, i2, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.android.kt:233)");
            }
            p7f<an6<lx2, jm2, Integer, u1h>> p7fVar = this.a;
            int size = p7fVar.size();
            for (int i3 = 0; i3 < size; i3++) {
                p7fVar.get(i3).invoke(lx2Var, jm2VarStartRestartGroup, Integer.valueOf(i2 & 14));
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(lx2Var, i));
        }
    }

    public final void clear$foundation_release() {
        this.a.clear();
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public final void item(@dza wm6<? super jm2, ? super Integer, String> wm6Var, @dza e eVar, boolean z, @k1b an6<? super e92, ? super jm2, ? super Integer, u1h> an6Var, @dza dm6<u1h> dm6Var) {
        this.a.add(wk2.composableLambdaInstance(262103052, true, new b(wm6Var, z, eVar, an6Var, dm6Var)));
    }
}
