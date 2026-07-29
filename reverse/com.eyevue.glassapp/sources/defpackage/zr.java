package defpackage;

import android.view.View;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.mediarouter.media.j;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,478:1\n77#2:479\n77#2:480\n77#2:481\n1223#3,6:482\n1223#3,6:488\n1223#3,6:494\n78#4,6:500\n85#4,4:515\n89#4,2:525\n93#4:530\n368#5,9:506\n377#5,3:527\n4032#6,6:519\n81#7:531\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n*L\n168#1:479\n169#1:480\n170#1:481\n174#1:482,6\n195#1:488,6\n204#1:494,6\n466#1:500,6\n466#1:515,4\n466#1:525,2\n466#1:530\n466#1:506,9\n466#1:527,3\n466#1:519,6\n172#1:531\n*E\n"})
public final class zr {

    @p9f({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,478:1\n64#2,5:479\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$1$1\n*L\n198#1:479,5\n*E\n"})
    public static final class a extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ r54 a;

        /* JADX INFO: renamed from: zr$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$1$1\n*L\n1#1,497:1\n199#2,3:498\n*E\n"})
        public static final class C0822a implements y84 {
            public final /* synthetic */ r54 a;

            public C0822a(r54 r54Var) {
                this.a = r54Var;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.dismiss();
                this.a.disposeComposition();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r54 r54Var) {
            super(1);
            this.a = r54Var;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.show();
            return new C0822a(this.a);
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ r54 a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ r44 c;
        public final /* synthetic */ ti8 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(r54 r54Var, dm6<u1h> dm6Var, r44 r44Var, ti8 ti8Var) {
            super(0);
            this.a = r54Var;
            this.b = dm6Var;
            this.c = r44Var;
            this.d = ti8Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.updateParameters(this.b, this.c, this.d);
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ dm6<u1h> a;
        public final /* synthetic */ r44 b;
        public final /* synthetic */ wm6<jm2, Integer, u1h> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(dm6<u1h> dm6Var, r44 r44Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = dm6Var;
            this.b = r44Var;
            this.c = wm6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            zr.Dialog(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ bff<wm6<jm2, Integer, u1h>> a;

        public static final class a extends ah8 implements gm6<dfe, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
                invoke2(dfeVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza dfe dfeVar) {
                afe.dialog(dfeVar);
            }
        }

        public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ bff<wm6<jm2, Integer, u1h>> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(bff<? extends wm6<? super jm2, ? super Integer, u1h>> bffVar) {
                super(2);
                this.a = bffVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                invoke(jm2Var, num.intValue());
                return u1h.a;
            }

            @ll2(applier = "androidx.compose.ui.UiComposable")
            @rk2
            public final void invoke(@k1b jm2 jm2Var, int i) {
                if ((i & 3) == 2 && jm2Var.getSkipping()) {
                    jm2Var.skipToGroupEnd();
                    return;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-533674951, i, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:188)");
                }
                zr.Dialog$lambda$0(this.a).invoke(jm2Var, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(bff<? extends wm6<? super jm2, ? super Integer, u1h>> bffVar) {
            super(2);
            this.a = bffVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(488261145, i, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:185)");
            }
            zr.DialogLayout(pee.semantics$default(androidx.compose.ui.e.m0, false, a.a, 1, null), wk2.rememberComposableLambda(-533674951, true, new b(this.a), jm2Var, 54), jm2Var, 48, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class e extends ah8 implements dm6<UUID> {
        public static final e a = new e();

        public e() {
            super(0);
        }

        @Override // defpackage.dm6
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    @p9f({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,478:1\n151#2,3:479\n33#2,4:482\n154#2,2:486\n38#2:488\n156#2:489\n171#2,13:490\n171#2,13:503\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1\n*L\n470#1:479,3\n470#1:482,4\n470#1:486,2\n470#1:488\n470#1:489\n471#1:490,13\n472#1:503,13\n*E\n"})
    public static final class f implements iy9 {
        public static final f a = new f();

        @p9f({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,478:1\n33#2,6:479\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n*L\n474#1:479,6\n*E\n"})
        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ List<t> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends t> list) {
                super(1);
                this.a = list;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                List<t> list = this.a;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    t.a.placeRelative$default(aVar, list.get(i), 0, 0, 0.0f, 4, null);
                }
            }
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            Object obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).mo1911measureBRTryo0(j));
            }
            Object obj2 = null;
            int i2 = 1;
            if (!arrayList.isEmpty()) {
                obj = arrayList.get(0);
                int width = ((t) obj).getWidth();
                int lastIndex = t82.getLastIndex(arrayList);
                if (1 <= lastIndex) {
                    int i3 = 1;
                    while (true) {
                        Object obj3 = arrayList.get(i3);
                        int width2 = ((t) obj3).getWidth();
                        if (width < width2) {
                            obj = obj3;
                            width = width2;
                        }
                        if (i3 == lastIndex) {
                            break;
                        }
                        i3++;
                    }
                }
            } else {
                obj = null;
            }
            t tVar = (t) obj;
            int width3 = tVar != null ? tVar.getWidth() : ku2.m2964getMinWidthimpl(j);
            if (!arrayList.isEmpty()) {
                Object obj4 = arrayList.get(0);
                int height = ((t) obj4).getHeight();
                int lastIndex2 = t82.getLastIndex(arrayList);
                if (1 <= lastIndex2) {
                    while (true) {
                        Object obj5 = arrayList.get(i2);
                        int height2 = ((t) obj5).getHeight();
                        if (height < height2) {
                            obj4 = obj5;
                            height = height2;
                        }
                        if (i2 == lastIndex2) {
                            break;
                        }
                        i2++;
                    }
                }
                obj2 = obj4;
            }
            t tVar2 = (t) obj2;
            return n.layout$default(nVar, width3, tVar2 != null ? tVar2.getHeight() : ku2.m2963getMinHeightimpl(j), null, new a(arrayList), 4, null);
        }
    }

    public static final class g extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(androidx.compose.ui.e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = wm6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            zr.DialogLayout(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x0171  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186  */
    /* JADX WARN: Code duplicated, block: B:78:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void Dialog(@dza dm6<u1h> dm6Var, @k1b r44 r44Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        r44 r44Var2;
        int i4;
        View view;
        cz3 cz3Var;
        ti8 ti8Var;
        jn2 jn2VarRememberCompositionContext;
        bff bffVarRememberUpdatedState;
        UUID uuid;
        boolean zChanged;
        Object obj;
        jm2 jm2Var2;
        r54 r54Var;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean z;
        boolean zChanged2;
        Object objRememberedValue2;
        r44 r44Var3;
        r44 r44Var4;
        jm2 jm2Var3;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-2032877254);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(dm6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                r44Var2 = r44Var;
                i3 |= jm2VarStartRestartGroup.changed(r44Var2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 || !jm2VarStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    r44Var2 = new r44(false, false, false, 7, (oo3) null);
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-2032877254, i3, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
                }
                view = (View) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                jn2VarRememberCompositionContext = nl2.rememberCompositionContext(jm2VarStartRestartGroup, 0);
                bffVarRememberUpdatedState = j7f.rememberUpdatedState(wm6Var, jm2VarStartRestartGroup, (i3 >> 6) & 14);
                uuid = (UUID) egd.rememberSaveable(new Object[0], (o3e) null, (String) null, (dm6) e.a, jm2VarStartRestartGroup, gu1.l, 6);
                zChanged = jm2VarStartRestartGroup.changed(view) | jm2VarStartRestartGroup.changed(cz3Var);
                Object objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue3 == jm2.a.getEmpty()) {
                    jm2 jm2Var4 = jm2VarStartRestartGroup;
                    r54 r54Var2 = new r54(dm6Var, r44Var2, view, ti8Var, cz3Var, uuid);
                    r54Var2.setContent(jn2VarRememberCompositionContext, wk2.composableLambdaInstance(488261145, true, new d(bffVarRememberUpdatedState)));
                    jm2Var4.updateRememberedValue(r54Var2);
                    jm2Var2 = jm2Var4;
                    obj = r54Var2;
                } else {
                    jm2Var2 = jm2VarStartRestartGroup;
                    obj = objRememberedValue3;
                }
                r54Var = (r54) obj;
                zChangedInstance = jm2Var2.changedInstance(r54Var);
                objRememberedValue = jm2Var2.rememberedValue();
                if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = new a(r54Var);
                    jm2Var2.updateRememberedValue(objRememberedValue);
                }
                dp4.DisposableEffect(r54Var, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2Var2, 0);
                boolean zChangedInstance2 = jm2Var2.changedInstance(r54Var);
                if ((i3 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                zChanged2 = zChangedInstance2 | z | ((i3 & 112) == 32) | jm2Var2.changed(ti8Var);
                objRememberedValue2 = jm2Var2.rememberedValue();
                if (!zChanged2 || objRememberedValue2 == jm2.a.getEmpty()) {
                    r44Var3 = r44Var2;
                    objRememberedValue2 = new b(r54Var, dm6Var, r44Var3, ti8Var);
                    jm2Var2.updateRememberedValue(objRememberedValue2);
                } else {
                    r44Var3 = r44Var2;
                }
                dp4.SideEffect((dm6) objRememberedValue2, jm2Var2, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                r44Var4 = r44Var3;
                jm2Var3 = jm2Var2;
            } else {
                jm2VarStartRestartGroup.skipToGroupEnd();
                r44Var4 = r44Var2;
                jm2Var3 = jm2VarStartRestartGroup;
            }
            i8eVarEndRestartGroup = jm2Var3.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(dm6Var, r44Var4, wm6Var, i, i2));
            }
        }
        i3 |= 48;
        r44Var2 = r44Var;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(wm6Var)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146) {
            if (i5 != 0) {
                r44Var2 = new r44(false, false, false, 7, (oo3) null);
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2032877254, i3, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
            }
            view = (View) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
            cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
            ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
            jn2VarRememberCompositionContext = nl2.rememberCompositionContext(jm2VarStartRestartGroup, 0);
            bffVarRememberUpdatedState = j7f.rememberUpdatedState(wm6Var, jm2VarStartRestartGroup, (i3 >> 6) & 14);
            uuid = (UUID) egd.rememberSaveable(new Object[0], (o3e) null, (String) null, (dm6) e.a, jm2VarStartRestartGroup, gu1.l, 6);
            zChanged = jm2VarStartRestartGroup.changed(view) | jm2VarStartRestartGroup.changed(cz3Var);
            Object objRememberedValue4 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                jm2 jm2Var5 = jm2VarStartRestartGroup;
                r54 r54Var3 = new r54(dm6Var, r44Var2, view, ti8Var, cz3Var, uuid);
                r54Var3.setContent(jn2VarRememberCompositionContext, wk2.composableLambdaInstance(488261145, true, new d(bffVarRememberUpdatedState)));
                jm2Var5.updateRememberedValue(r54Var3);
                jm2Var2 = jm2Var5;
                obj = r54Var3;
            } else {
                jm2 jm2Var6 = jm2VarStartRestartGroup;
                r54 r54Var4 = new r54(dm6Var, r44Var2, view, ti8Var, cz3Var, uuid);
                r54Var4.setContent(jn2VarRememberCompositionContext, wk2.composableLambdaInstance(488261145, true, new d(bffVarRememberUpdatedState)));
                jm2Var6.updateRememberedValue(r54Var4);
                jm2Var2 = jm2Var6;
                obj = r54Var4;
            }
            r54Var = (r54) obj;
            zChangedInstance = jm2Var2.changedInstance(r54Var);
            objRememberedValue = jm2Var2.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new a(r54Var);
                jm2Var2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new a(r54Var);
                jm2Var2.updateRememberedValue(objRememberedValue);
            }
            dp4.DisposableEffect(r54Var, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2Var2, 0);
            boolean zChangedInstance3 = jm2Var2.changedInstance(r54Var);
            if ((i3 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            zChanged2 = zChangedInstance3 | z | ((i3 & 112) == 32) | jm2Var2.changed(ti8Var);
            objRememberedValue2 = jm2Var2.rememberedValue();
            if (zChanged2) {
                r44Var3 = r44Var2;
                objRememberedValue2 = new b(r54Var, dm6Var, r44Var3, ti8Var);
                jm2Var2.updateRememberedValue(objRememberedValue2);
            } else {
                r44Var3 = r44Var2;
                objRememberedValue2 = new b(r54Var, dm6Var, r44Var3, ti8Var);
                jm2Var2.updateRememberedValue(objRememberedValue2);
            }
            dp4.SideEffect((dm6) objRememberedValue2, jm2Var2, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            r44Var4 = r44Var3;
            jm2Var3 = jm2Var2;
        } else {
            if (i5 != 0) {
                r44Var2 = new r44(false, false, false, 7, (oo3) null);
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2032877254, i3, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
            }
            view = (View) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
            cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
            ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
            jn2VarRememberCompositionContext = nl2.rememberCompositionContext(jm2VarStartRestartGroup, 0);
            bffVarRememberUpdatedState = j7f.rememberUpdatedState(wm6Var, jm2VarStartRestartGroup, (i3 >> 6) & 14);
            uuid = (UUID) egd.rememberSaveable(new Object[0], (o3e) null, (String) null, (dm6) e.a, jm2VarStartRestartGroup, gu1.l, 6);
            zChanged = jm2VarStartRestartGroup.changed(view) | jm2VarStartRestartGroup.changed(cz3Var);
            Object objRememberedValue5 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                jm2 jm2Var7 = jm2VarStartRestartGroup;
                r54 r54Var5 = new r54(dm6Var, r44Var2, view, ti8Var, cz3Var, uuid);
                r54Var5.setContent(jn2VarRememberCompositionContext, wk2.composableLambdaInstance(488261145, true, new d(bffVarRememberUpdatedState)));
                jm2Var7.updateRememberedValue(r54Var5);
                jm2Var2 = jm2Var7;
                obj = r54Var5;
            } else {
                jm2 jm2Var8 = jm2VarStartRestartGroup;
                r54 r54Var6 = new r54(dm6Var, r44Var2, view, ti8Var, cz3Var, uuid);
                r54Var6.setContent(jn2VarRememberCompositionContext, wk2.composableLambdaInstance(488261145, true, new d(bffVarRememberUpdatedState)));
                jm2Var8.updateRememberedValue(r54Var6);
                jm2Var2 = jm2Var8;
                obj = r54Var6;
            }
            r54Var = (r54) obj;
            zChangedInstance = jm2Var2.changedInstance(r54Var);
            objRememberedValue = jm2Var2.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new a(r54Var);
                jm2Var2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new a(r54Var);
                jm2Var2.updateRememberedValue(objRememberedValue);
            }
            dp4.DisposableEffect(r54Var, (gm6<? super z84, ? extends y84>) objRememberedValue, jm2Var2, 0);
            boolean zChangedInstance4 = jm2Var2.changedInstance(r54Var);
            if ((i3 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            zChanged2 = zChangedInstance4 | z | ((i3 & 112) == 32) | jm2Var2.changed(ti8Var);
            objRememberedValue2 = jm2Var2.rememberedValue();
            if (zChanged2) {
                r44Var3 = r44Var2;
                objRememberedValue2 = new b(r54Var, dm6Var, r44Var3, ti8Var);
                jm2Var2.updateRememberedValue(objRememberedValue2);
            } else {
                r44Var3 = r44Var2;
                objRememberedValue2 = new b(r54Var, dm6Var, r44Var3, ti8Var);
                jm2Var2.updateRememberedValue(objRememberedValue2);
            }
            dp4.SideEffect((dm6) objRememberedValue2, jm2Var2, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            r44Var4 = r44Var3;
            jm2Var3 = jm2Var2;
        }
        i8eVarEndRestartGroup = jm2Var3.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(dm6Var, r44Var4, wm6Var, i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wm6<jm2, Integer, u1h> Dialog$lambda$0(bff<? extends wm6<? super jm2, ? super Integer, u1h>> bffVar) {
        return (wm6) bffVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void DialogLayout(androidx.compose.ui.e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1177876616);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1177876616, i3, -1, "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:464)");
            }
            f fVar = f.a;
            int i5 = ((i3 >> 3) & 14) | 384 | ((i3 << 3) & 112);
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar);
            hm2.a aVar = hm2.p;
            dm6<hm2> constructor = aVar.getConstructor();
            int i6 = ((i5 << 6) & j.b) | 6;
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, fVar, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i6 >> 6) & 14));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new g(eVar, wm6Var, i, i2));
        }
    }
}
