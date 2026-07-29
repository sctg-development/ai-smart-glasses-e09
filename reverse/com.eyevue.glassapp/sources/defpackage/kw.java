package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.compose.ui.viewinterop.ViewFactoryHolder;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,407:1\n77#2:408\n77#2:409\n77#2:410\n77#2:411\n77#2:434\n77#2:435\n77#2:436\n289#3,11:412\n254#3,11:423\n1223#4,6:437\n4032#5,6:443\n81#6,9:449\n*S KotlinDebug\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/AndroidView_androidKt\n*L\n215#1:408\n216#1:409\n223#1:410\n224#1:411\n269#1:434\n271#1:435\n272#1:436\n227#1:412,11\n245#1:423,11\n274#1:437,6\n309#1:443,6\n315#1:449,9\n*E\n"})
public final class kw {

    @dza
    public static final gm6<View, u1h> a = h.a;

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<Context, T> a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ gm6<T, u1h> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super Context, ? extends T> gm6Var, androidx.compose.ui.e eVar, gm6<? super T, u1h> gm6Var2, int i, int i2) {
            super(2);
            this.a = gm6Var;
            this.b = eVar;
            this.c = gm6Var2;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            kw.AndroidView(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> extends ah8 implements wm6<qj8, gm6<? super T, ? extends u1h>, u1h> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, Object obj) {
            invoke(qj8Var, (gm6) obj);
            return u1h.a;
        }

        public final void invoke(@dza qj8 qj8Var, @dza gm6<? super T, u1h> gm6Var) {
            kw.requireViewFactoryHolder(qj8Var).setResetBlock(gm6Var);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class c<T> extends ah8 implements wm6<qj8, gm6<? super T, ? extends u1h>, u1h> {
        public static final c a = new c();

        public c() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, Object obj) {
            invoke(qj8Var, (gm6) obj);
            return u1h.a;
        }

        public final void invoke(@dza qj8 qj8Var, @dza gm6<? super T, u1h> gm6Var) {
            kw.requireViewFactoryHolder(qj8Var).setUpdateBlock(gm6Var);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class d<T> extends ah8 implements wm6<qj8, gm6<? super T, ? extends u1h>, u1h> {
        public static final d a = new d();

        public d() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, Object obj) {
            invoke(qj8Var, (gm6) obj);
            return u1h.a;
        }

        public final void invoke(@dza qj8 qj8Var, @dza gm6<? super T, u1h> gm6Var) {
            kw.requireViewFactoryHolder(qj8Var).setReleaseBlock(gm6Var);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class e<T> extends ah8 implements wm6<qj8, gm6<? super T, ? extends u1h>, u1h> {
        public static final e a = new e();

        public e() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, Object obj) {
            invoke(qj8Var, (gm6) obj);
            return u1h.a;
        }

        public final void invoke(@dza qj8 qj8Var, @dza gm6<? super T, u1h> gm6Var) {
            kw.requireViewFactoryHolder(qj8Var).setUpdateBlock(gm6Var);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class f<T> extends ah8 implements wm6<qj8, gm6<? super T, ? extends u1h>, u1h> {
        public static final f a = new f();

        public f() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, Object obj) {
            invoke(qj8Var, (gm6) obj);
            return u1h.a;
        }

        public final void invoke(@dza qj8 qj8Var, @dza gm6<? super T, u1h> gm6Var) {
            kw.requireViewFactoryHolder(qj8Var).setReleaseBlock(gm6Var);
        }
    }

    public static final class g extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<Context, T> a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ gm6<T, u1h> c;
        public final /* synthetic */ gm6<T, u1h> d;
        public final /* synthetic */ gm6<T, u1h> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(gm6<? super Context, ? extends T> gm6Var, androidx.compose.ui.e eVar, gm6<? super T, u1h> gm6Var2, gm6<? super T, u1h> gm6Var3, gm6<? super T, u1h> gm6Var4, int i, int i2) {
            super(2);
            this.a = gm6Var;
            this.b = eVar;
            this.c = gm6Var2;
            this.d = gm6Var3;
            this.e = gm6Var4;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            kw.AndroidView(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    public static final class h extends ah8 implements gm6<View, u1h> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(View view) {
            invoke2(view);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza View view) {
        }
    }

    public static final class i extends ah8 implements dm6<qj8> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ gm6<Context, T> b;
        public final /* synthetic */ jn2 c;
        public final /* synthetic */ d3e d;
        public final /* synthetic */ int e;
        public final /* synthetic */ View f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Context context, gm6<? super Context, ? extends T> gm6Var, jn2 jn2Var, d3e d3eVar, int i, View view) {
            super(0);
            this.a = context;
            this.b = gm6Var;
            this.c = jn2Var;
            this.d = d3eVar;
            this.e = i;
            this.f = view;
        }

        @Override // defpackage.dm6
        @dza
        public final qj8 invoke() {
            Context context = this.a;
            gm6<Context, T> gm6Var = this.b;
            jn2 jn2Var = this.c;
            d3e d3eVar = this.d;
            int i = this.e;
            KeyEvent.Callback callback = this.f;
            t08.checkNotNull(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
            return new ViewFactoryHolder(context, gm6Var, jn2Var, d3eVar, i, (gtb) callback).getLayoutNode();
        }
    }

    public static final class j extends ah8 implements wm6<qj8, androidx.compose.ui.e, u1h> {
        public static final j a = new j();

        public j() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, androidx.compose.ui.e eVar) {
            invoke2(qj8Var, eVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza androidx.compose.ui.e eVar) {
            kw.requireViewFactoryHolder(qj8Var).setModifier(eVar);
        }
    }

    public static final class k extends ah8 implements wm6<qj8, cz3, u1h> {
        public static final k a = new k();

        public k() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, cz3 cz3Var) {
            invoke2(qj8Var, cz3Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza cz3 cz3Var) {
            kw.requireViewFactoryHolder(qj8Var).setDensity(cz3Var);
        }
    }

    public static final class l extends ah8 implements wm6<qj8, js8, u1h> {
        public static final l a = new l();

        public l() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, js8 js8Var) {
            invoke2(qj8Var, js8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza js8 js8Var) {
            kw.requireViewFactoryHolder(qj8Var).setLifecycleOwner(js8Var);
        }
    }

    public static final class m extends ah8 implements wm6<qj8, m3e, u1h> {
        public static final m a = new m();

        public m() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, m3e m3eVar) {
            invoke2(qj8Var, m3eVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza m3e m3eVar) {
            kw.requireViewFactoryHolder(qj8Var).setSavedStateRegistryOwner(m3eVar);
        }
    }

    public static final class n extends ah8 implements wm6<qj8, ti8, u1h> {
        public static final n a = new n();

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ti8.values().length];
                try {
                    iArr[ti8.Ltr.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ti8.Rtl.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public n() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, ti8 ti8Var) {
            invoke2(qj8Var, ti8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza ti8 ti8Var) {
            ViewFactoryHolder viewFactoryHolderRequireViewFactoryHolder = kw.requireViewFactoryHolder(qj8Var);
            int i = a.a[ti8Var.ordinal()];
            int i2 = 1;
            if (i == 1) {
                i2 = 0;
            } else if (i != 2) {
                throw new ixa();
            }
            viewFactoryHolderRequireViewFactoryHolder.setLayoutDirection(i2);
        }
    }

    @rzg
    @rk2
    public static final <T extends View> void AndroidView(@dza gm6<? super Context, ? extends T> gm6Var, @k1b androidx.compose.ui.e eVar, @k1b gm6<? super T, u1h> gm6Var2, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1783766393);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(gm6Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= jm2VarStartRestartGroup.changedInstance(gm6Var2) ? 256 : 128;
        }
        if ((i4 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (i6 != 0) {
                gm6Var2 = a;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1783766393, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:107)");
            }
            AndroidView(gm6Var, eVar, null, a, gm6Var2, jm2VarStartRestartGroup, (i4 & 14) | gu1.l | (i4 & 112) | ((i4 << 6) & 57344), 4);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        androidx.compose.ui.e eVar2 = eVar;
        gm6<? super T, u1h> gm6Var3 = gm6Var2;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(gm6Var, eVar2, gm6Var3, i2, i3));
        }
    }

    @rk2
    private static final <T extends View> dm6<qj8> createAndroidViewNodeFactory(gm6<? super Context, ? extends T> gm6Var, jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(2030558801, i2, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:266)");
        }
        int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
        Context context = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        jn2 jn2VarRememberCompositionContext = nl2.rememberCompositionContext(jm2Var, 0);
        d3e d3eVar = (d3e) jm2Var.consume(f3e.getLocalSaveableStateRegistry());
        View view = (View) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalView());
        boolean zChangedInstance = jm2Var.changedInstance(context) | ((((i2 & 14) ^ 6) > 4 && jm2Var.changed(gm6Var)) || (i2 & 6) == 4) | jm2Var.changedInstance(jn2VarRememberCompositionContext) | jm2Var.changedInstance(d3eVar) | jm2Var.changed(currentCompositeKeyHash) | jm2Var.changedInstance(view);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new i(context, gm6Var, jn2VarRememberCompositionContext, d3eVar, currentCompositeKeyHash, view);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        dm6<qj8> dm6Var = (dm6) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return dm6Var;
    }

    @dza
    public static final gm6<View, u1h> getNoOpUpdate() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends View> ViewFactoryHolder<T> requireViewFactoryHolder(qj8 qj8Var) {
        AndroidViewHolder interopViewFactoryHolder$ui_release = qj8Var.getInteropViewFactoryHolder$ui_release();
        if (interopViewFactoryHolder$ui_release != null) {
            return (ViewFactoryHolder) interopViewFactoryHolder$ui_release;
        }
        op7.throwIllegalStateExceptionForNullCheck("Required value was null.");
        throw new bg8();
    }

    /* JADX INFO: renamed from: updateViewHolderParams-6NefGtU, reason: not valid java name */
    private static final <T extends View> void m3005updateViewHolderParams6NefGtU(jm2 jm2Var, androidx.compose.ui.e eVar, int i2, cz3 cz3Var, js8 js8Var, m3e m3eVar, ti8 ti8Var, wn2 wn2Var) {
        hm2.a aVar = hm2.p;
        j5h.m2427setimpl(jm2Var, wn2Var, aVar.getSetResolvedCompositionLocals());
        j5h.m2427setimpl(jm2Var, eVar, j.a);
        j5h.m2427setimpl(jm2Var, cz3Var, k.a);
        j5h.m2427setimpl(jm2Var, js8Var, l.a);
        j5h.m2427setimpl(jm2Var, m3eVar, m.a);
        j5h.m2427setimpl(jm2Var, ti8Var, n.a);
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2Var.getInserting() || !t08.areEqual(jm2Var.rememberedValue(), Integer.valueOf(i2))) {
            jm2Var.updateRememberedValue(Integer.valueOf(i2));
            jm2Var.apply(Integer.valueOf(i2), setCompositeKeyHash);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x0108  */
    /* JADX WARN: Code duplicated, block: B:80:0x011c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0128  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c  */
    /* JADX WARN: Code duplicated, block: B:86:0x014d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0161  */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x0192  */
    /* JADX WARN: Code duplicated, block: B:99:0x019d  */
    @rzg
    @rk2
    public static final <T extends View> void AndroidView(@dza gm6<? super Context, ? extends T> gm6Var, @k1b androidx.compose.ui.e eVar, @k1b gm6<? super T, u1h> gm6Var2, @k1b gm6<? super T, u1h> gm6Var3, @k1b gm6<? super T, u1h> gm6Var4, @k1b jm2 jm2Var, int i2, int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int i5;
        gm6<? super T, u1h> gm6Var5;
        int i6;
        int i7;
        gm6<? super T, u1h> gm6Var6;
        int i8;
        int i9;
        gm6<? super T, u1h> gm6Var7;
        int i10;
        androidx.compose.ui.e eVar3;
        int currentCompositeKeyHash;
        androidx.compose.ui.e eVarMaterializeModifier;
        cz3 cz3Var;
        ti8 ti8Var;
        wn2 currentCompositionLocalMap;
        js8 js8Var;
        m3e m3eVar;
        dm6<qj8> dm6VarCreateAndroidViewNodeFactory;
        dm6<qj8> dm6VarCreateAndroidViewNodeFactory2;
        gm6<? super T, u1h> gm6Var8;
        gm6<? super T, u1h> gm6Var9;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-180024211);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (jm2VarStartRestartGroup.changedInstance(gm6Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                eVar2 = eVar;
                i4 |= jm2VarStartRestartGroup.changed(eVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    gm6Var5 = gm6Var2;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var5)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & gu1.l) == 0) {
                        gm6Var6 = gm6Var3;
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var6)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 16;
                    if (i9 != 0) {
                        if ((i2 & CpioConstants.C_ISBLK) == 0) {
                            gm6Var7 = gm6Var4;
                            if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                                i10 = 16384;
                            } else {
                                i10 = 8192;
                            }
                            i4 |= i10;
                        }
                        if ((i4 & 9363) != 9362 && jm2VarStartRestartGroup.getSkipping()) {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar3 = eVar2;
                        } else {
                            if (i11 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i5 != 0) {
                                gm6Var5 = null;
                            }
                            if (i7 != 0) {
                                gm6Var6 = a;
                            }
                            if (i9 != 0) {
                                gm6Var7 = a;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                            }
                            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                            eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                            cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                            ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                            currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                            js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                            m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                            if (gm6Var5 != null) {
                                jm2VarStartRestartGroup.startReplaceGroup(607871394);
                                dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startReusableNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, gm6Var5, b.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, gm6Var7, c.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl, gm6Var6, d.a);
                                jm2VarStartRestartGroup.endNode();
                                jm2VarStartRestartGroup.endReplaceGroup();
                            } else {
                                jm2VarStartRestartGroup.startReplaceGroup(608726777);
                                dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                                if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                    nl2.invalidApplier();
                                }
                                jm2VarStartRestartGroup.startNode();
                                if (jm2VarStartRestartGroup.getInserting()) {
                                    jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                                } else {
                                    jm2VarStartRestartGroup.useNode();
                                }
                                jm2 jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                                m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl2, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, gm6Var7, e.a);
                                j5h.m2427setimpl(jm2VarM2420constructorimpl2, gm6Var6, f.a);
                                jm2VarStartRestartGroup.endNode();
                                jm2VarStartRestartGroup.endReplaceGroup();
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                        }
                        gm6Var8 = gm6Var5;
                        gm6Var9 = gm6Var7;
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                        }
                    }
                    i4 |= CpioConstants.C_ISBLK;
                    gm6Var7 = gm6Var4;
                    if ((i4 & 9363) != 9362) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl3 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl3, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl3, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl3, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl3, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl4 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl4, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl4, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl4, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl5 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl5, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl5, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl5, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl5, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl6 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl6, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl6, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    }
                    gm6Var8 = gm6Var5;
                    gm6Var9 = gm6Var7;
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                    }
                }
                i4 |= gu1.l;
                gm6Var6 = gm6Var3;
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        gm6Var7 = gm6Var4;
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 9363) != 9362) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl7 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl7, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl7, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl8 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl8, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl8, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl8, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl9 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl9, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl9, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl9, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl9, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl10 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl10, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl10, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    }
                    gm6Var8 = gm6Var5;
                    gm6Var9 = gm6Var7;
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                gm6Var7 = gm6Var4;
                if ((i4 & 9363) != 9362) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl12 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl12, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl12, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl12, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl13 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl13, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl13, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl13, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl13, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl14 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl14, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl14, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
                gm6Var8 = gm6Var5;
                gm6Var9 = gm6Var7;
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                }
            }
            i4 |= 384;
            gm6Var5 = gm6Var2;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gm6Var6 = gm6Var3;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var6)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        gm6Var7 = gm6Var4;
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 9363) != 9362) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl15 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl15, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl15, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl15, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl15, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl16 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl16, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl16, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl16, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl17 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl17, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl17, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl17, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl17, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl18 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl18, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl18, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    }
                    gm6Var8 = gm6Var5;
                    gm6Var9 = gm6Var7;
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                gm6Var7 = gm6Var4;
                if ((i4 & 9363) != 9362) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl19 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl19, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl19, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl19, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl19, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl110, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl110, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl110, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl112, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl112, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
                gm6Var8 = gm6Var5;
                gm6Var9 = gm6Var7;
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                }
            }
            i4 |= gu1.l;
            gm6Var6 = gm6Var3;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    gm6Var7 = gm6Var4;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i4 & 9363) != 9362) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl113, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl113, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl114, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl114, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl114, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl115, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl115, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl115, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl115, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl116, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl116, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
                gm6Var8 = gm6Var5;
                gm6Var9 = gm6Var7;
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            gm6Var7 = gm6Var4;
            if ((i4 & 9363) != 9362) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl117, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl117, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl117, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl117, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl118, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl118, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl118, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl119, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl119, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl119, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl119, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl1110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1110, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl1110, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
            gm6Var8 = gm6Var5;
            gm6Var9 = gm6Var7;
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
            }
        }
        i4 |= 48;
        eVar2 = eVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                gm6Var5 = gm6Var2;
                if (jm2VarStartRestartGroup.changedInstance(gm6Var5)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & gu1.l) == 0) {
                    gm6Var6 = gm6Var3;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var6)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 16;
                if (i9 != 0) {
                    if ((i2 & CpioConstants.C_ISBLK) == 0) {
                        gm6Var7 = gm6Var4;
                        if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i4 |= i10;
                    }
                    if ((i4 & 9363) != 9362) {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1111, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1111, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1112, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1112, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    } else {
                        if (i11 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i5 != 0) {
                            gm6Var5 = null;
                        }
                        if (i7 != 0) {
                            gm6Var6 = a;
                        }
                        if (i9 != 0) {
                            gm6Var7 = a;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                        }
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                        cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                        ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                        currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                        m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                        if (gm6Var5 != null) {
                            jm2VarStartRestartGroup.startReplaceGroup(607871394);
                            dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1113, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1113, gm6Var5, b.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1113, gm6Var7, c.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1113, gm6Var6, d.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        } else {
                            jm2VarStartRestartGroup.startReplaceGroup(608726777);
                            dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                            if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2 jm2VarM2420constructorimpl1114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1114, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, gm6Var7, e.a);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl1114, gm6Var6, f.a);
                            jm2VarStartRestartGroup.endNode();
                            jm2VarStartRestartGroup.endReplaceGroup();
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                    }
                    gm6Var8 = gm6Var5;
                    gm6Var9 = gm6Var7;
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                    }
                }
                i4 |= CpioConstants.C_ISBLK;
                gm6Var7 = gm6Var4;
                if ((i4 & 9363) != 9362) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1115, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1115, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1115, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1115, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1116, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1116, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1116, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1117, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1117, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1117, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1117, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1118, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1118, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
                gm6Var8 = gm6Var5;
                gm6Var9 = gm6Var7;
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                }
            }
            i4 |= gu1.l;
            gm6Var6 = gm6Var3;
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    gm6Var7 = gm6Var4;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i4 & 9363) != 9362) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl1119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1119, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl1119, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11110, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11110, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11110, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11111, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11111, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11112, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11112, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
                gm6Var8 = gm6Var5;
                gm6Var9 = gm6Var7;
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            gm6Var7 = gm6Var4;
            if ((i4 & 9363) != 9362) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11113, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11113, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11113, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11113, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11114, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11114, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11114, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11115, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11115, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11115, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11115, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl11116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11116, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl11116, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
            gm6Var8 = gm6Var5;
            gm6Var9 = gm6Var7;
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
            }
        }
        i4 |= 384;
        gm6Var5 = gm6Var2;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & gu1.l) == 0) {
                gm6Var6 = gm6Var3;
                if (jm2VarStartRestartGroup.changedInstance(gm6Var6)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            i9 = i3 & 16;
            if (i9 != 0) {
                if ((i2 & CpioConstants.C_ISBLK) == 0) {
                    gm6Var7 = gm6Var4;
                    if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i4 |= i10;
                }
                if ((i4 & 9363) != 9362) {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11117, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11117, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11117, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11117, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11118, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11118, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11118, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                } else {
                    if (i11 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i5 != 0) {
                        gm6Var5 = null;
                    }
                    if (i7 != 0) {
                        gm6Var6 = a;
                    }
                    if (i9 != 0) {
                        gm6Var7 = a;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                    }
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                    cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                    ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                    currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                    m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                    if (gm6Var5 != null) {
                        jm2VarStartRestartGroup.startReplaceGroup(607871394);
                        dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl11119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl11119, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11119, gm6Var5, b.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11119, gm6Var7, c.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl11119, gm6Var6, d.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(608726777);
                        dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                        if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2 jm2VarM2420constructorimpl111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111110, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, gm6Var7, e.a);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl111110, gm6Var6, f.a);
                        jm2VarStartRestartGroup.endNode();
                        jm2VarStartRestartGroup.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
                gm6Var8 = gm6Var5;
                gm6Var9 = gm6Var7;
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
                }
            }
            i4 |= CpioConstants.C_ISBLK;
            gm6Var7 = gm6Var4;
            if ((i4 & 9363) != 9362) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111111, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111111, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111112, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111112, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111112, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111113 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111113, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111113, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111113, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111113, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111114 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111114, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111114, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
            gm6Var8 = gm6Var5;
            gm6Var9 = gm6Var7;
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
            }
        }
        i4 |= gu1.l;
        gm6Var6 = gm6Var3;
        i9 = i3 & 16;
        if (i9 != 0) {
            if ((i2 & CpioConstants.C_ISBLK) == 0) {
                gm6Var7 = gm6Var4;
                if (jm2VarStartRestartGroup.changedInstance(gm6Var7)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i4 |= i10;
            }
            if ((i4 & 9363) != 9362) {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111115 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111115, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111115, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111116 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111116, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111116, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111116, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            } else {
                if (i11 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    gm6Var5 = null;
                }
                if (i7 != 0) {
                    gm6Var6 = a;
                }
                if (i9 != 0) {
                    gm6Var7 = a;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
                }
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
                cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
                ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
                currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
                m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
                if (gm6Var5 != null) {
                    jm2VarStartRestartGroup.startReplaceGroup(607871394);
                    dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111117 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111117, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111117, gm6Var5, b.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111117, gm6Var7, c.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111117, gm6Var6, d.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(608726777);
                    dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                    if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2 jm2VarM2420constructorimpl111118 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111118, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, gm6Var7, e.a);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl111118, gm6Var6, f.a);
                    jm2VarStartRestartGroup.endNode();
                    jm2VarStartRestartGroup.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
            gm6Var8 = gm6Var5;
            gm6Var9 = gm6Var7;
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
            }
        }
        i4 |= CpioConstants.C_ISBLK;
        gm6Var7 = gm6Var4;
        if ((i4 & 9363) != 9362) {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gm6Var5 = null;
            }
            if (i7 != 0) {
                gm6Var6 = a;
            }
            if (i9 != 0) {
                gm6Var7 = a;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
            }
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
            cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
            ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
            currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
            m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
            if (gm6Var5 != null) {
                jm2VarStartRestartGroup.startReplaceGroup(607871394);
                dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl111119 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl111119, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111119, gm6Var5, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111119, gm6Var7, c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl111119, gm6Var6, d.a);
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(608726777);
                dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111110 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1111110, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, gm6Var7, e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111110, gm6Var6, f.a);
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        } else {
            if (i11 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                gm6Var5 = null;
            }
            if (i7 != 0) {
                gm6Var6 = a;
            }
            if (i9 != 0) {
                gm6Var7 = a;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-180024211, i4, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)");
            }
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, androidx.compose.ui.viewinterop.b.focusInteropModifier(eVar3));
            cz3Var = (cz3) jm2VarStartRestartGroup.consume(yn2.getLocalDensity());
            ti8Var = (ti8) jm2VarStartRestartGroup.consume(yn2.getLocalLayoutDirection());
            currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            js8Var = (js8) jm2VarStartRestartGroup.consume(g09.getLocalLifecycleOwner());
            m3eVar = (m3e) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner());
            if (gm6Var5 != null) {
                jm2VarStartRestartGroup.startReplaceGroup(607871394);
                dm6VarCreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory2);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111111 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1111111, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, gm6Var5, b.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, gm6Var7, c.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111111, gm6Var6, d.a);
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(608726777);
                dm6VarCreateAndroidViewNodeFactory = createAndroidViewNodeFactory(gm6Var, jm2VarStartRestartGroup, i4 & 14);
                if (!(jm2VarStartRestartGroup.getApplier() instanceof qzg)) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(dm6VarCreateAndroidViewNodeFactory);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2 jm2VarM2420constructorimpl1111112 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                m3005updateViewHolderParams6NefGtU(jm2VarM2420constructorimpl1111112, eVarMaterializeModifier, currentCompositeKeyHash, cz3Var, js8Var, m3eVar, ti8Var, currentCompositionLocalMap);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, gm6Var7, e.a);
                j5h.m2427setimpl(jm2VarM2420constructorimpl1111112, gm6Var6, f.a);
                jm2VarStartRestartGroup.endNode();
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        gm6Var8 = gm6Var5;
        gm6Var9 = gm6Var7;
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new g(gm6Var, eVar3, gm6Var8, gm6Var6, gm6Var9, i2, i3));
        }
    }
}
