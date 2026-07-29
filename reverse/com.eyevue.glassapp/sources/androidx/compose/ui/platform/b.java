package androidx.compose.ui.platform;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.b;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import defpackage.ah8;
import defpackage.an6;
import defpackage.asd;
import defpackage.b9e;
import defpackage.bg8;
import defpackage.c70;
import defpackage.cfe;
import defpackage.d5g;
import defpackage.d92;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.e6;
import defpackage.e6g;
import defpackage.eu7;
import defpackage.f82;
import defpackage.ffe;
import defpackage.fu7;
import defpackage.g3b;
import defpackage.g6;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.gtb;
import defpackage.i7;
import defpackage.ixa;
import defpackage.iz;
import defpackage.js8;
import defpackage.k1b;
import defpackage.kib;
import defpackage.l32;
import defpackage.la4;
import defpackage.lb8;
import defpackage.lee;
import defpackage.lo;
import defpackage.lxa;
import defpackage.mee;
import defpackage.mkh;
import defpackage.ms1;
import defpackage.n7;
import defpackage.nee;
import defpackage.nu7;
import defpackage.nwc;
import defpackage.ocd;
import defpackage.oib;
import defpackage.oo3;
import defpackage.op7;
import defpackage.opa;
import defpackage.p8e;
import defpackage.p9f;
import defpackage.pa3;
import defpackage.poa;
import defpackage.qj8;
import defpackage.qoa;
import defpackage.qxa;
import defpackage.r77;
import defpackage.scd;
import defpackage.see;
import defpackage.si3;
import defpackage.smd;
import defpackage.soa;
import defpackage.t08;
import defpackage.t82;
import defpackage.taf;
import defpackage.tee;
import defpackage.toa;
import defpackage.u1h;
import defpackage.uee;
import defpackage.uq;
import defpackage.uy2;
import defpackage.vee;
import defpackage.wd2;
import defpackage.wm6;
import defpackage.wt7;
import defpackage.wu7;
import defpackage.ww8;
import defpackage.wy8;
import defpackage.wyg;
import defpackage.x82;
import defpackage.xw3;
import defpackage.xy2;
import defpackage.y6d;
import defpackage.ydg;
import defpackage.yee;
import defpackage.yt7;
import defpackage.zee;
import defpackage.zr1;
import defpackage.zvb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 IntList.kt\nandroidx/collection/IntListKt\n+ 8 IntList.kt\nandroidx/collection/IntList\n+ 9 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 13 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 14 IntSet.kt\nandroidx/collection/IntSet\n*L\n1#1,3340:1\n548#1,5:3418\n26#2,5:3341\n26#2,5:3346\n26#2,5:3376\n26#2,5:3381\n26#2,5:3386\n26#2,3:3391\n30#2:3403\n26#2,5:3404\n26#2,5:3409\n26#2,5:3484\n26#2,5:3489\n26#2,5:3494\n26#2,5:3499\n26#2,3:3514\n26#2,5:3517\n26#2,5:3522\n30#2:3527\n26#2,3:3528\n30#2:3532\n26#2,5:3533\n26#2,5:3538\n26#2,5:3543\n26#2,5:3686\n26#2,5:3691\n408#3,3:3351\n354#3,6:3354\n364#3,3:3361\n367#3,2:3365\n412#3,2:3367\n370#3,6:3369\n414#3:3375\n382#3,4:3575\n354#3,6:3579\n364#3,3:3586\n367#3,2:3590\n387#3,2:3592\n370#3,6:3594\n389#3:3600\n396#3,3:3601\n354#3,6:3604\n364#3,3:3611\n367#3,2:3615\n399#3:3617\n400#3:3639\n370#3,6:3640\n401#3:3646\n1810#4:3360\n1672#4:3364\n1810#4:3559\n1672#4:3563\n1810#4:3585\n1672#4:3589\n1810#4:3610\n1672#4:3614\n1810#4:3664\n1672#4:3668\n66#5,9:3394\n66#5,9:3618\n33#6,4:3414\n38#6:3423\n33#6,6:3424\n33#6,6:3430\n33#6,6:3436\n33#6,6:3449\n69#6,6:3455\n69#6,6:3461\n33#6,6:3505\n33#6,6:3627\n33#6,6:3633\n33#6,6:3647\n33#6,6:3680\n931#7:3442\n253#8,6:3443\n71#9,16:3467\n26#10:3483\n1#11:3504\n37#12,2:3511\n80#13:3513\n80#13:3531\n262#14,4:3548\n232#14,7:3552\n243#14,3:3560\n246#14,2:3564\n266#14,2:3566\n249#14,6:3568\n268#14:3574\n262#14,4:3653\n232#14,7:3657\n243#14,3:3665\n246#14,2:3669\n266#14,2:3671\n249#14,6:3673\n268#14:3679\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n*L\n627#1:3418,5\n311#1:3341,5\n315#1:3346,5\n439#1:3376,5\n446#1:3381,5\n449#1:3386,5\n453#1:3391,3\n453#1:3403\n468#1:3404,5\n472#1:3409,5\n1543#1:3484,5\n1583#1:3489,5\n1590#1:3494,5\n1591#1:3499,5\n2259#1:3514,3\n2263#1:3517,5\n2269#1:3522,5\n2259#1:3527\n2382#1:3528,3\n2382#1:3532\n2410#1:3533,5\n2419#1:3538,5\n2422#1:3543,5\n2233#1:3686,5\n2234#1:3691,5\n400#1:3351,3\n400#1:3354,6\n400#1:3361,3\n400#1:3365,2\n400#1:3367,2\n400#1:3369,6\n400#1:3375\n2446#1:3575,4\n2446#1:3579,6\n2446#1:3586,3\n2446#1:3590,2\n2446#1:3592,2\n2446#1:3594,6\n2446#1:3600\n2467#1:3601,3\n2467#1:3604,6\n2467#1:3611,3\n2467#1:3615,2\n2467#1:3617\n2467#1:3639\n2467#1:3640,6\n2467#1:3646\n400#1:3360\n400#1:3364\n2430#1:3559\n2430#1:3563\n2446#1:3585\n2446#1:3589\n2467#1:3610\n2467#1:3614\n2925#1:3664\n2925#1:3668\n457#1:3394,9\n2471#1:3618,9\n625#1:3414,4\n625#1:3423\n689#1:3424,6\n711#1:3430,6\n810#1:3436,6\n1215#1:3449,6\n1226#1:3455,6\n1233#1:3461,6\n1987#1:3505,6\n2744#1:3627,6\n2748#1:3633,6\n2914#1:3647,6\n2932#1:3680,6\n1211#1:3442\n1212#1:3443,6\n1353#1:3467,16\n1359#1:3483\n2043#1:3511,2\n2158#1:3513\n2383#1:3531\n2430#1:3548,4\n2430#1:3552,7\n2430#1:3560,3\n2430#1:3564,2\n2430#1:3566,2\n2430#1:3568,6\n2430#1:3574\n2925#1:3653,4\n2925#1:3657,7\n2925#1:3665,3\n2925#1:3669,2\n2925#1:3671,2\n2925#1:3673,6\n2925#1:3679\n*E\n"})
public final class b extends g6 {
    public static final int N = Integer.MIN_VALUE;

    @dza
    public static final String O = "android.view.View";

    @dza
    public static final String P = "android.widget.EditText";

    @dza
    public static final String Q = "android.widget.TextView";

    @dza
    public static final String R = "AccessibilityDelegate";

    @dza
    public static final String S = "androidx.compose.ui.semantics.testTag";

    @dza
    public static final String T = "androidx.compose.ui.semantics.id";
    public static final int U = 100000;
    public static final int V = -1;
    public static final int W = 20;
    public static final long X = 1000;

    @dza
    public poa A;

    @dza
    public poa B;

    @dza
    public final String C;

    @dza
    public final String D;

    @dza
    public final wyg E;

    @dza
    public soa<tee> F;

    @dza
    public tee G;
    public boolean H;

    @dza
    public final Runnable I;

    @dza
    public final List<b9e> J;

    @dza
    public final gm6<b9e, u1h> K;

    @dza
    public final AndroidComposeView a;
    public int b = Integer.MIN_VALUE;

    @dza
    public gm6<? super AccessibilityEvent, Boolean> c = new m();

    @dza
    public final AccessibilityManager d;
    public boolean e;
    public long f;

    @dza
    public final AccessibilityManager.AccessibilityStateChangeListener g;

    @dza
    public final AccessibilityManager.TouchExplorationStateChangeListener h;
    public List<AccessibilityServiceInfo> i;

    @dza
    public final Handler j;

    @dza
    public e k;
    public int l;

    @k1b
    public i7 m;
    public boolean n;

    @dza
    public final soa<p8e> o;

    @dza
    public final soa<p8e> p;

    @dza
    public taf<taf<CharSequence>> q;

    @dza
    public taf<opa<CharSequence>> r;
    public int s;

    @k1b
    public Integer t;

    @dza
    public final c70<qj8> u;

    @dza
    public final zr1<u1h> v;
    public boolean w;

    @k1b
    public g x;

    @dza
    public eu7<vee> y;

    @dza
    public toa z;

    @dza
    public static final d L = new d(null);
    public static final int M = 8;

    @dza
    public static final wt7 Y = yt7.intListOf(R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31);

    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@dza View view) {
            AccessibilityManager accessibilityManager = b.this.d;
            b bVar = b.this;
            accessibilityManager.addAccessibilityStateChangeListener(bVar.g);
            accessibilityManager.addTouchExplorationStateChangeListener(bVar.h);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@dza View view) {
            b.this.j.removeCallbacks(b.this.I);
            AccessibilityManager accessibilityManager = b.this.d;
            b bVar = b.this;
            accessibilityManager.removeAccessibilityStateChangeListener(bVar.g);
            accessibilityManager.removeTouchExplorationStateChangeListener(bVar.h);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$b, reason: collision with other inner class name */
    @smd(24)
    public static final class C0111b {

        @dza
        public static final C0111b a = new C0111b();

        private C0111b() {
        }

        @lb8
        @la4
        public static final void addSetProgressAction(@dza i7 i7Var, @dza see seeVar) {
            e6 e6Var;
            if (!uq.enabled(seeVar) || (e6Var = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), lee.a.getSetProgress())) == null) {
                return;
            }
            i7Var.addAction(new i7.a(android.R.id.accessibilityActionSetProgress, e6Var.getLabel()));
        }
    }

    @smd(29)
    public static final class c {

        @dza
        public static final c a = new c();

        private c() {
        }

        @lb8
        @la4
        public static final void addPageActions(@dza i7 i7Var, @dza see seeVar) {
            if (uq.enabled(seeVar)) {
                mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
                lee leeVar = lee.a;
                e6 e6Var = (e6) nee.getOrNull(unmergedConfig$ui_release, leeVar.getPageUp());
                if (e6Var != null) {
                    i7Var.addAction(new i7.a(android.R.id.accessibilityActionPageUp, e6Var.getLabel()));
                }
                e6 e6Var2 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getPageDown());
                if (e6Var2 != null) {
                    i7Var.addAction(new i7.a(android.R.id.accessibilityActionPageDown, e6Var2.getLabel()));
                }
                e6 e6Var3 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getPageLeft());
                if (e6Var3 != null) {
                    i7Var.addAction(new i7.a(android.R.id.accessibilityActionPageLeft, e6Var3.getLabel()));
                }
                e6 e6Var4 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getPageRight());
                if (e6Var4 != null) {
                    i7Var.addAction(new i7.a(android.R.id.accessibilityActionPageRight, e6Var4.getLabel()));
                }
            }
        }
    }

    public static final class d {
        public /* synthetic */ d(oo3 oo3Var) {
            this();
        }

        private d() {
        }
    }

    @p9f({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,3340:1\n26#2,5:3341\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider\n*L\n3175#1:3341,5\n*E\n"})
    public final class e extends n7 {
        public e() {
        }

        @Override // defpackage.n7
        public void addExtraDataToAccessibilityNodeInfo(int i, @dza i7 i7Var, @dza String str, @k1b Bundle bundle) {
            b.this.addExtraDataToAccessibilityNodeInfoHelper(i, i7Var, str, bundle);
        }

        @Override // defpackage.n7
        @k1b
        public i7 createAccessibilityNodeInfo(int i) {
            b bVar = b.this;
            Trace.beginSection("createAccessibilityNodeInfo");
            try {
                i7 i7VarCreateNodeInfo = bVar.createNodeInfo(i);
                if (bVar.n && i == bVar.l) {
                    bVar.m = i7VarCreateNodeInfo;
                }
                return i7VarCreateNodeInfo;
            } finally {
                Trace.endSection();
            }
        }

        @Override // defpackage.n7
        @k1b
        public i7 findFocus(int i) {
            return createAccessibilityNodeInfo(b.this.l);
        }

        @Override // defpackage.n7
        public boolean performAction(int i, int i2, @k1b Bundle bundle) {
            return b.this.performActionHelper(i, i2, bundle);
        }
    }

    public static final class f implements Comparator<see> {

        @dza
        public static final f a = new f();

        private f() {
        }

        @Override // java.util.Comparator
        public int compare(@dza see seeVar, @dza see seeVar2) {
            ocd boundsInWindow = seeVar.getBoundsInWindow();
            ocd boundsInWindow2 = seeVar2.getBoundsInWindow();
            int iCompare = Float.compare(boundsInWindow.getLeft(), boundsInWindow2.getLeft());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(boundsInWindow.getTop(), boundsInWindow2.getTop());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(boundsInWindow.getBottom(), boundsInWindow2.getBottom());
            return iCompare3 != 0 ? iCompare3 : Float.compare(boundsInWindow.getRight(), boundsInWindow2.getRight());
        }
    }

    public static final class g {

        @dza
        public final see a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final long f;

        public g(@dza see seeVar, int i, int i2, int i3, int i4, long j) {
            this.a = seeVar;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = j;
        }

        public final int getAction() {
            return this.b;
        }

        public final int getFromIndex() {
            return this.d;
        }

        public final int getGranularity() {
            return this.c;
        }

        @dza
        public final see getNode() {
            return this.a;
        }

        public final int getToIndex() {
            return this.e;
        }

        public final long getTraverseTime() {
            return this.f;
        }
    }

    public static final class h implements Comparator<see> {

        @dza
        public static final h a = new h();

        private h() {
        }

        @Override // java.util.Comparator
        public int compare(@dza see seeVar, @dza see seeVar2) {
            ocd boundsInWindow = seeVar.getBoundsInWindow();
            ocd boundsInWindow2 = seeVar2.getBoundsInWindow();
            int iCompare = Float.compare(boundsInWindow2.getRight(), boundsInWindow.getRight());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(boundsInWindow.getTop(), boundsInWindow2.getTop());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(boundsInWindow.getBottom(), boundsInWindow2.getBottom());
            return iCompare3 != 0 ? iCompare3 : Float.compare(boundsInWindow2.getLeft(), boundsInWindow.getLeft());
        }
    }

    public static final class i implements Comparator<zvb<? extends ocd, ? extends List<see>>> {

        @dza
        public static final i a = new i();

        private i() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(zvb<? extends ocd, ? extends List<see>> zvbVar, zvb<? extends ocd, ? extends List<see>> zvbVar2) {
            return compare2((zvb<ocd, ? extends List<see>>) zvbVar, (zvb<ocd, ? extends List<see>>) zvbVar2);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(@dza zvb<ocd, ? extends List<see>> zvbVar, @dza zvb<ocd, ? extends List<see>> zvbVar2) {
            int iCompare = Float.compare(zvbVar.getFirst().getTop(), zvbVar2.getFirst().getTop());
            return iCompare != 0 ? iCompare : Float.compare(zvbVar.getFirst().getBottom(), zvbVar2.getFirst().getBottom());
        }
    }

    public /* synthetic */ class j {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ydg.values().length];
            try {
                iArr[ydg.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ydg.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ydg.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @si3(c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", i = {0, 0, 1, 1}, l = {2258, 2296}, m = "boundsUpdatesEventLoop$ui_release", n = {"this", "subtreeChangedSemanticsNodesIds", "this", "subtreeChangedSemanticsNodesIds"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class k extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int f;

        public k(uy2<? super k> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return b.this.boundsUpdatesEventLoop$ui_release(this);
        }
    }

    public static final class l extends ah8 implements dm6<Boolean> {
        public static final l a = new l();

        public l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    public static final class m extends ah8 implements gm6<AccessibilityEvent, Boolean> {
        public m() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(b.this.getView().getParent().requestSendAccessibilityEvent(b.this.getView(), accessibilityEvent));
        }
    }

    public static final class n extends ah8 implements dm6<u1h> {
        public final /* synthetic */ b9e a;
        public final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(b9e b9eVar, b bVar) {
            super(0);
            this.a = b9eVar;
            this.b = bVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            see semanticsNode;
            qj8 layoutNode$ui_release;
            p8e horizontalScrollAxisRange = this.a.getHorizontalScrollAxisRange();
            p8e verticalScrollAxisRange = this.a.getVerticalScrollAxisRange();
            Float oldXValue = this.a.getOldXValue();
            Float oldYValue = this.a.getOldYValue();
            float fFloatValue = (horizontalScrollAxisRange == null || oldXValue == null) ? 0.0f : horizontalScrollAxisRange.getValue().invoke().floatValue() - oldXValue.floatValue();
            float fFloatValue2 = (verticalScrollAxisRange == null || oldYValue == null) ? 0.0f : verticalScrollAxisRange.getValue().invoke().floatValue() - oldYValue.floatValue();
            if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                int iSemanticsNodeIdToAccessibilityVirtualNodeId = this.b.semanticsNodeIdToAccessibilityVirtualNodeId(this.a.getSemanticsNodeId());
                vee veeVar = (vee) this.b.getCurrentSemanticsNodes().get(this.b.l);
                if (veeVar != null) {
                    b bVar = this.b;
                    try {
                        i7 i7Var = bVar.m;
                        if (i7Var != null) {
                            i7Var.setBoundsInScreen(bVar.boundsInScreen(veeVar));
                            u1h u1hVar = u1h.a;
                        }
                    } catch (IllegalStateException unused) {
                        u1h u1hVar2 = u1h.a;
                    }
                }
                this.b.getView().invalidate();
                vee veeVar2 = (vee) this.b.getCurrentSemanticsNodes().get(iSemanticsNodeIdToAccessibilityVirtualNodeId);
                if (veeVar2 != null && (semanticsNode = veeVar2.getSemanticsNode()) != null && (layoutNode$ui_release = semanticsNode.getLayoutNode$ui_release()) != null) {
                    b bVar2 = this.b;
                    if (horizontalScrollAxisRange != null) {
                        bVar2.o.set(iSemanticsNodeIdToAccessibilityVirtualNodeId, horizontalScrollAxisRange);
                    }
                    if (verticalScrollAxisRange != null) {
                        bVar2.p.set(iSemanticsNodeIdToAccessibilityVirtualNodeId, verticalScrollAxisRange);
                    }
                    bVar2.notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode$ui_release);
                }
            }
            if (horizontalScrollAxisRange != null) {
                this.a.setOldXValue(horizontalScrollAxisRange.getValue().invoke());
            }
            if (verticalScrollAxisRange != null) {
                this.a.setOldYValue(verticalScrollAxisRange.getValue().invoke());
            }
        }
    }

    public static final class o extends ah8 implements gm6<b9e, u1h> {
        public o() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(b9e b9eVar) {
            invoke2(b9eVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza b9e b9eVar) {
            b.this.scheduleScrollEventIfNeeded(b9eVar);
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2\n+ 2 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n*L\n1#1,328:1\n550#2:329\n*E\n"})
    public static final class p<T> implements Comparator {
        public final /* synthetic */ Comparator a;
        public final /* synthetic */ Comparator b;

        public p(Comparator comparator, Comparator comparator2) {
            this.a = comparator;
            this.b = comparator2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            return iCompare != 0 ? iCompare : this.b.compare(((see) t).getLayoutNode$ui_release(), ((see) t2).getLayoutNode$ui_release());
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n*L\n1#1,328:1\n552#2:329\n*E\n"})
    public static final class q<T> implements Comparator {
        public final /* synthetic */ Comparator a;

        public q(Comparator comparator) {
            this.a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            return iCompare != 0 ? iCompare : wd2.compareValues(Integer.valueOf(((see) t).getId()), Integer.valueOf(((see) t2).getId()));
        }
    }

    public static final class r extends ah8 implements gm6<qj8, Boolean> {
        public static final r a = new r();

        public r() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza qj8 qj8Var) {
            mee collapsedSemantics$ui_release = qj8Var.getCollapsedSemantics$ui_release();
            boolean z = false;
            if (collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.isMergingSemanticsOfDescendants()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    @p9f({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$id$1$semanticsNode$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,3340:1\n80#2:3341\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$id$1$semanticsNode$1\n*L\n2386#1:3341\n*E\n"})
    public static final class s extends ah8 implements gm6<qj8, Boolean> {
        public static final s a = new s();

        public s() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza qj8 qj8Var) {
            return Boolean.valueOf(qj8Var.getNodes$ui_release().m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8)));
        }
    }

    public static final class t extends ah8 implements wm6<see, see, Integer> {
        public static final t a = new t();

        public static final class a extends ah8 implements dm6<Float> {
            public static final a a = new a();

            public a() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.platform.b$t$b, reason: collision with other inner class name */
        public static final class C0112b extends ah8 implements dm6<Float> {
            public static final C0112b a = new C0112b();

            public C0112b() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        public t() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final Integer invoke(see seeVar, see seeVar2) {
            mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
            yee yeeVar = yee.a;
            return Integer.valueOf(Float.compare(((Number) unmergedConfig$ui_release.getOrElse(yeeVar.getTraversalIndex(), a.a)).floatValue(), ((Number) seeVar2.getUnmergedConfig$ui_release().getOrElse(yeeVar.getTraversalIndex(), C0112b.a)).floatValue()));
        }
    }

    public b(@dza AndroidComposeView androidComposeView) {
        this.a = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        t08.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.d = accessibilityManager;
        this.f = 100L;
        this.g = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: rq
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                b.enabledStateListener$lambda$0(this.a, z);
            }
        };
        this.h = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: sq
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                b.touchExplorationStateListener$lambda$1(this.a, z);
            }
        };
        this.i = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.j = new Handler(Looper.getMainLooper());
        this.k = new e();
        this.l = Integer.MIN_VALUE;
        this.o = new soa<>(0, 1, null);
        this.p = new soa<>(0, 1, null);
        this.q = new taf<>(0, 1, null);
        this.r = new taf<>(0, 1, null);
        this.s = -1;
        this.u = new c70<>(0, 1, null);
        this.v = ms1.Channel$default(1, null, null, 6, null);
        this.w = true;
        this.y = fu7.intObjectMapOf();
        this.z = new toa(0, 1, null);
        this.A = new poa(0, 1, null);
        this.B = new poa(0, 1, null);
        this.C = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.D = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.E = new wyg();
        this.F = fu7.mutableIntObjectMapOf();
        this.G = new tee(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), fu7.intObjectMapOf());
        androidComposeView.addOnAttachStateChangeListener(new a());
        this.I = new Runnable() { // from class: tq
            @Override // java.lang.Runnable
            public final void run() {
                b.semanticsChangeChecker$lambda$60(this.a);
            }
        };
        this.J = new ArrayList();
        this.K = new o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addExtraDataToAccessibilityNodeInfoHelper(int i2, i7 i7Var, String str, Bundle bundle) {
        see semanticsNode;
        vee veeVar = getCurrentSemanticsNodes().get(i2);
        if (veeVar == null || (semanticsNode = veeVar.getSemanticsNode()) == null) {
            return;
        }
        String iterableTextForAccessibility = getIterableTextForAccessibility(semanticsNode);
        if (t08.areEqual(str, this.C)) {
            int orDefault = this.A.getOrDefault(i2, -1);
            if (orDefault != -1) {
                i7Var.getExtras().putInt(str, orDefault);
                return;
            }
            return;
        }
        if (t08.areEqual(str, this.D)) {
            int orDefault2 = this.B.getOrDefault(i2, -1);
            if (orDefault2 != -1) {
                i7Var.getExtras().putInt(str, orDefault2);
                return;
            }
            return;
        }
        if (!semanticsNode.getUnmergedConfig$ui_release().contains(lee.a.getGetTextLayoutResult()) || bundle == null || !t08.areEqual(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            mee unmergedConfig$ui_release = semanticsNode.getUnmergedConfig$ui_release();
            yee yeeVar = yee.a;
            if (!unmergedConfig$ui_release.contains(yeeVar.getTestTag()) || bundle == null || !t08.areEqual(str, S)) {
                if (t08.areEqual(str, T)) {
                    i7Var.getExtras().putInt(str, semanticsNode.getId());
                    return;
                }
                return;
            } else {
                String str2 = (String) nee.getOrNull(semanticsNode.getUnmergedConfig$ui_release(), yeeVar.getTestTag());
                if (str2 != null) {
                    i7Var.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i4 > 0 && i3 >= 0) {
            if (i3 < (iterableTextForAccessibility != null ? iterableTextForAccessibility.length() : Integer.MAX_VALUE)) {
                d5g textLayoutResult = ffe.getTextLayoutResult(semanticsNode.getUnmergedConfig$ui_release());
                if (textLayoutResult == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = i3 + i5;
                    if (i6 >= textLayoutResult.getLayoutInput().getText().length()) {
                        arrayList.add(null);
                    } else {
                        arrayList.add(toScreenCoords(semanticsNode, textLayoutResult.getBoundingBox(i6)));
                    }
                }
                i7Var.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e(R, "Invalid arguments for accessibility character locations");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect boundsInScreen(vee veeVar) {
        Rect adjustedBounds = veeVar.getAdjustedBounds();
        long jMo716localToScreenMKHz9U = this.a.mo716localToScreenMKHz9U(oib.Offset(adjustedBounds.left, adjustedBounds.top));
        long jMo716localToScreenMKHz9U2 = this.a.mo716localToScreenMKHz9U(oib.Offset(adjustedBounds.right, adjustedBounds.bottom));
        return new Rect((int) Math.floor(kib.m2899getXimpl(jMo716localToScreenMKHz9U)), (int) Math.floor(kib.m2900getYimpl(jMo716localToScreenMKHz9U)), (int) Math.ceil(kib.m2899getXimpl(jMo716localToScreenMKHz9U2)), (int) Math.ceil(kib.m2900getYimpl(jMo716localToScreenMKHz9U2)));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX INFO: renamed from: canScroll-moWRBKg, reason: not valid java name */
    private final boolean m726canScrollmoWRBKg(eu7<vee> eu7Var, boolean z, int i2, long j2) {
        cfe<p8e> horizontalScrollAxisRange;
        boolean z2;
        p8e p8eVar;
        if (kib.m2896equalsimpl0(j2, kib.b.m2914getUnspecifiedF1C5BW0()) || !kib.m2902isValidimpl(j2)) {
            return false;
        }
        if (z) {
            horizontalScrollAxisRange = yee.a.getVerticalScrollAxisRange();
        } else {
            if (z) {
                throw new ixa();
            }
            horizontalScrollAxisRange = yee.a.getHorizontalScrollAxisRange();
        }
        Object[] objArr = eu7Var.c;
        long[] jArr = eu7Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            boolean z3 = false;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((j3 & 255) < 128) {
                            vee veeVar = (vee) objArr[(i3 << 3) + i5];
                            if (scd.toComposeRect(veeVar.getAdjustedBounds()).m3553containsk4lQ0M(j2) && (p8eVar = (p8e) nee.getOrNull(veeVar.getSemanticsNode().getUnmergedConfig$ui_release(), horizontalScrollAxisRange)) != null) {
                                int i6 = p8eVar.getReverseScrolling() ? -i2 : i2;
                                if (i2 == 0 && p8eVar.getReverseScrolling()) {
                                    i6 = -1;
                                }
                                if (i6 < 0) {
                                    if (p8eVar.getValue().invoke().floatValue() > 0.0f) {
                                        z3 = true;
                                    }
                                } else if (p8eVar.getValue().invoke().floatValue() < p8eVar.getMaxValue().invoke().floatValue()) {
                                    z3 = true;
                                }
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        return z3;
                    }
                }
                if (i3 != length) {
                    i3++;
                } else {
                    z2 = z3;
                }
            }
        } else {
            z2 = false;
        }
        return z2;
    }

    private final void checkForSemanticsChanges() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (isEnabled$ui_release()) {
                sendAccessibilitySemanticsStructureChangeEvents(this.a.getSemanticsOwner().getUnmergedRootSemanticsNode(), this.G);
            }
            u1h u1hVar = u1h.a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                sendSemanticsPropertyChangeEvents(getCurrentSemanticsNodes());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    updateSemanticsNodesCopyAndPanes();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    private final boolean clearAccessibilityFocus(int i2) {
        if (!isAccessibilityFocused(i2)) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        this.m = null;
        this.a.invalidate();
        e(this, i2, 65536, null, null, 12, null);
        return true;
    }

    @mkh
    private final AccessibilityEvent createEvent(int i2, int i3) {
        vee veeVar;
        Trace.beginSection("obtainAccessibilityEvent");
        try {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
            Trace.endSection();
            accessibilityEventObtain.setEnabled(true);
            accessibilityEventObtain.setClassName("android.view.View");
            Trace.beginSection("event.packageName");
            try {
                accessibilityEventObtain.setPackageName(this.a.getContext().getPackageName());
                u1h u1hVar = u1h.a;
                Trace.endSection();
                Trace.beginSection("event.setSource");
                try {
                    accessibilityEventObtain.setSource(this.a, i2);
                    Trace.endSection();
                    if (isEnabled$ui_release() && (veeVar = getCurrentSemanticsNodes().get(i2)) != null) {
                        accessibilityEventObtain.setPassword(veeVar.getSemanticsNode().getUnmergedConfig$ui_release().contains(yee.a.getPassword()));
                    }
                    return accessibilityEventObtain;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final i7 createNodeInfo(int i2) {
        js8 lifecycleOwner;
        androidx.lifecycle.j lifecycle;
        Trace.beginSection("checkIfDestroyed");
        try {
            AndroidComposeView.b viewTreeOwners = this.a.getViewTreeOwners();
            if (((viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getCurrentState()) == androidx.lifecycle.j.b.DESTROYED) {
                Trace.endSection();
                return null;
            }
            u1h u1hVar = u1h.a;
            Trace.endSection();
            Trace.beginSection("createAccessibilityNodeInfoObject");
            try {
                i7 i7VarObtain = i7.obtain();
                Trace.endSection();
                Trace.beginSection("calculateNodeWithAdjustedBounds");
                try {
                    vee veeVar = getCurrentSemanticsNodes().get(i2);
                    Trace.endSection();
                    if (veeVar == null) {
                        return null;
                    }
                    see semanticsNode = veeVar.getSemanticsNode();
                    Trace.beginSection("setParentForAccessibility");
                    int i3 = -1;
                    try {
                        if (i2 == -1) {
                            ViewParent parentForAccessibility = this.a.getParentForAccessibility();
                            i7VarObtain.setParent(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
                        } else {
                            see parent = semanticsNode.getParent();
                            Integer numValueOf = parent != null ? Integer.valueOf(parent.getId()) : null;
                            if (numValueOf == null) {
                                op7.throwIllegalStateExceptionForNullCheck("semanticsNode " + i2 + " has null parent");
                                throw new bg8();
                            }
                            int iIntValue = numValueOf.intValue();
                            if (iIntValue != this.a.getSemanticsOwner().getUnmergedRootSemanticsNode().getId()) {
                                i3 = iIntValue;
                            }
                            i7VarObtain.setParent(this.a, i3);
                        }
                        Trace.endSection();
                        i7VarObtain.setSource(this.a, i2);
                        Trace.beginSection("setBoundsInScreen");
                        try {
                            i7VarObtain.setBoundsInScreen(boundsInScreen(veeVar));
                            Trace.endSection();
                            Trace.beginSection("populateAccessibilityNodeInfoProperties");
                            try {
                                populateAccessibilityNodeInfoProperties(i2, i7VarObtain, semanticsNode);
                                return i7VarObtain;
                            } finally {
                                Trace.endSection();
                            }
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            } catch (Throwable th4) {
                Trace.endSection();
                throw th4;
            }
        } catch (Throwable th5) {
            Trace.endSection();
            throw th5;
        }
    }

    private final String createStateDescriptionForTextField(see seeVar) {
        Collection collection;
        CharSequence charSequence;
        mee config = seeVar.copyWithMergingEnabled$ui_release().getConfig();
        yee yeeVar = yee.a;
        Collection collection2 = (Collection) nee.getOrNull(config, yeeVar.getContentDescription());
        if ((collection2 == null || collection2.isEmpty()) && (((collection = (Collection) nee.getOrNull(config, yeeVar.getText())) == null || collection.isEmpty()) && ((charSequence = (CharSequence) nee.getOrNull(config, yeeVar.getEditableText())) == null || charSequence.length() == 0))) {
            return this.a.getContext().getResources().getString(R.string.state_empty);
        }
        return null;
    }

    private final AccessibilityEvent createTextSelectionChangedEvent(int i2, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i2, 8192);
        if (num != null) {
            accessibilityEventCreateEvent.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventCreateEvent.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventCreateEvent.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventCreateEvent.getText().add(charSequence);
        }
        return accessibilityEventCreateEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean e(b bVar, int i2, int i3, Integer num, List list, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            num = null;
        }
        if ((i4 & 8) != 0) {
            list = null;
        }
        return bVar.sendEventForVirtualView(i2, i3, num, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enabledStateListener$lambda$0(b bVar, boolean z) {
        bVar.i = z ? bVar.d.getEnabledAccessibilityServiceList(-1) : t82.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List f(b bVar, boolean z, ArrayList arrayList, soa soaVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            soaVar = fu7.mutableIntObjectMapOf();
        }
        return bVar.sortByGeometryGroupings(z, arrayList, soaVar);
    }

    private final void geometryDepthFirstSearch(see seeVar, ArrayList<see> arrayList, soa<List<see>> soaVar) {
        boolean zIsRtl = uq.isRtl(seeVar);
        boolean zBooleanValue = ((Boolean) seeVar.getUnmergedConfig$ui_release().getOrElse(yee.a.getIsTraversalGroup(), l.a)).booleanValue();
        if ((zBooleanValue || isScreenReaderFocusable(seeVar)) && getCurrentSemanticsNodes().containsKey(seeVar.getId())) {
            arrayList.add(seeVar);
        }
        if (zBooleanValue) {
            soaVar.set(seeVar.getId(), subtreeSortedByGeometryGrouping(zIsRtl, d92.toMutableList((Collection) seeVar.getChildren())));
            return;
        }
        List<see> children = seeVar.getChildren();
        int size = children.size();
        for (int i2 = 0; i2 < size; i2++) {
            geometryDepthFirstSearch(children.get(i2), arrayList, soaVar);
        }
    }

    private final int getAccessibilitySelectionEnd(see seeVar) {
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        return (unmergedConfig$ui_release.contains(yeeVar.getContentDescription()) || !seeVar.getUnmergedConfig$ui_release().contains(yeeVar.getTextSelectionRange())) ? this.s : e6g.m1548getEndimpl(((e6g) seeVar.getUnmergedConfig$ui_release().get(yeeVar.getTextSelectionRange())).m1557unboximpl());
    }

    private final int getAccessibilitySelectionStart(see seeVar) {
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        return (unmergedConfig$ui_release.contains(yeeVar.getContentDescription()) || !seeVar.getUnmergedConfig$ui_release().contains(yeeVar.getTextSelectionRange())) ? this.s : e6g.m1553getStartimpl(((e6g) seeVar.getUnmergedConfig$ui_release().get(yeeVar.getTextSelectionRange())).m1557unboximpl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final eu7<vee> getCurrentSemanticsNodes() {
        if (this.w) {
            this.w = false;
            Trace.beginSection("generateCurrentSemanticsNodes");
            try {
                eu7<vee> allUncoveredSemanticsNodesToIntObjectMap = ffe.getAllUncoveredSemanticsNodesToIntObjectMap(this.a.getSemanticsOwner());
                Trace.endSection();
                this.y = allUncoveredSemanticsNodesToIntObjectMap;
                if (isEnabled$ui_release()) {
                    Trace.beginSection("setTraversalValues");
                    try {
                        setTraversalValues();
                        u1h u1hVar = u1h.a;
                    } finally {
                        Trace.endSection();
                    }
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        return this.y;
    }

    @mkh
    public static /* synthetic */ void getHoveredVirtualViewId$ui_release$annotations() {
    }

    private final boolean getInfoIsCheckable(see seeVar) {
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        ydg ydgVar = (ydg) nee.getOrNull(unmergedConfig$ui_release, yeeVar.getToggleableState());
        asd asdVar = (asd) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getRole());
        boolean z = ydgVar != null;
        if (((Boolean) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getSelected())) != null) {
            return asdVar != null ? asd.m767equalsimpl0(asdVar.m770unboximpl(), asd.b.m777getTabo7Vup1c()) : false ? z : true;
        }
        return z;
    }

    private final String getInfoStateDescriptionOrNull(see seeVar) {
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        Object orNull = nee.getOrNull(unmergedConfig$ui_release, yeeVar.getStateDescription());
        ydg ydgVar = (ydg) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getToggleableState());
        asd asdVar = (asd) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getRole());
        int iCoerceIn = 0;
        if (ydgVar != null) {
            int i2 = j.a[ydgVar.ordinal()];
            if (i2 == 1) {
                if ((asdVar == null ? false : asd.m767equalsimpl0(asdVar.m770unboximpl(), asd.b.m776getSwitcho7Vup1c())) && orNull == null) {
                    orNull = this.a.getContext().getResources().getString(R.string.state_on);
                }
            } else if (i2 == 2) {
                if ((asdVar == null ? false : asd.m767equalsimpl0(asdVar.m770unboximpl(), asd.b.m776getSwitcho7Vup1c())) && orNull == null) {
                    orNull = this.a.getContext().getResources().getString(R.string.state_off);
                }
            } else if (i2 == 3 && orNull == null) {
                orNull = this.a.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Boolean bool = (Boolean) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getSelected());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(asdVar == null ? false : asd.m767equalsimpl0(asdVar.m770unboximpl(), asd.b.m777getTabo7Vup1c())) && orNull == null) {
                orNull = zBooleanValue ? this.a.getContext().getResources().getString(R.string.selected) : this.a.getContext().getResources().getString(R.string.not_selected);
            }
        }
        nwc nwcVar = (nwc) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getProgressBarRangeInfo());
        if (nwcVar != null) {
            if (nwcVar != nwc.d.getIndeterminate()) {
                if (orNull == null) {
                    l32<Float> range = nwcVar.getRange();
                    float current = ((range.getEndInclusive().floatValue() - range.getStart().floatValue()) > 0.0f ? 1 : ((range.getEndInclusive().floatValue() - range.getStart().floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (nwcVar.getCurrent() - range.getStart().floatValue()) / (range.getEndInclusive().floatValue() - range.getStart().floatValue());
                    if (current < 0.0f) {
                        current = 0.0f;
                    }
                    if (current > 1.0f) {
                        current = 1.0f;
                    }
                    if (!(current == 0.0f)) {
                        iCoerceIn = (current == 1.0f ? 1 : 0) != 0 ? 100 : y6d.coerceIn(Math.round(current * 100), 1, 99);
                    }
                    orNull = this.a.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iCoerceIn));
                }
            } else if (orNull == null) {
                orNull = this.a.getContext().getResources().getString(R.string.in_progress);
            }
        }
        if (seeVar.getUnmergedConfig$ui_release().contains(yeeVar.getEditableText())) {
            orNull = createStateDescriptionForTextField(seeVar);
        }
        return (String) orNull;
    }

    private final iz getInfoText(see seeVar) {
        iz textForTextField = getTextForTextField(seeVar.getUnmergedConfig$ui_release());
        List list = (List) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yee.a.getText());
        return textForTextField == null ? list != null ? (iz) d92.firstOrNull(list) : null : textForTextField;
    }

    private final String getIterableTextForAccessibility(see seeVar) {
        iz izVar;
        if (seeVar == null) {
            return null;
        }
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        if (unmergedConfig$ui_release.contains(yeeVar.getContentDescription())) {
            return ww8.fastJoinToString$default((List) seeVar.getUnmergedConfig$ui_release().get(yeeVar.getContentDescription()), ",", null, null, 0, null, null, 62, null);
        }
        if (seeVar.getUnmergedConfig$ui_release().contains(yeeVar.getEditableText())) {
            iz textForTextField = getTextForTextField(seeVar.getUnmergedConfig$ui_release());
            if (textForTextField != null) {
                return textForTextField.getText();
            }
            return null;
        }
        List list = (List) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getText());
        if (list == null || (izVar = (iz) d92.firstOrNull(list)) == null) {
            return null;
        }
        return izVar.getText();
    }

    private final androidx.compose.ui.platform.a.f getIteratorForGranularity(see seeVar, int i2) {
        String iterableTextForAccessibility;
        d5g textLayoutResult;
        if (seeVar == null || (iterableTextForAccessibility = getIterableTextForAccessibility(seeVar)) == null || iterableTextForAccessibility.length() == 0) {
            return null;
        }
        if (i2 == 1) {
            androidx.compose.ui.platform.a.b c0106a = androidx.compose.ui.platform.a.b.e.getInstance(this.a.getContext().getResources().getConfiguration().locale);
            c0106a.initialize(iterableTextForAccessibility);
            return c0106a;
        }
        if (i2 == 2) {
            androidx.compose.ui.platform.a.g c0110a = androidx.compose.ui.platform.a.g.e.getInstance(this.a.getContext().getResources().getConfiguration().locale);
            c0110a.initialize(iterableTextForAccessibility);
            return c0110a;
        }
        if (i2 != 4) {
            if (i2 == 8) {
                androidx.compose.ui.platform.a.e c0109a = androidx.compose.ui.platform.a.e.d.getInstance();
                c0109a.initialize(iterableTextForAccessibility);
                return c0109a;
            }
            if (i2 != 16) {
                return null;
            }
        }
        if (!seeVar.getUnmergedConfig$ui_release().contains(lee.a.getGetTextLayoutResult()) || (textLayoutResult = ffe.getTextLayoutResult(seeVar.getUnmergedConfig$ui_release())) == null) {
            return null;
        }
        if (i2 == 4) {
            androidx.compose.ui.platform.a.c c0107a = androidx.compose.ui.platform.a.c.e.getInstance();
            c0107a.initialize(iterableTextForAccessibility, textLayoutResult);
            return c0107a;
        }
        androidx.compose.ui.platform.a.d c0108a = androidx.compose.ui.platform.a.d.g.getInstance();
        c0108a.initialize(iterableTextForAccessibility, textLayoutResult, seeVar);
        return c0108a;
    }

    @mkh
    public static /* synthetic */ void getOnSendAccessibilityEvent$ui_release$annotations() {
    }

    private final iz getTextForTextField(mee meeVar) {
        return (iz) nee.getOrNull(meeVar, yee.a.getEditableText());
    }

    private final boolean isAccessibilityFocused(int i2) {
        return this.l == i2;
    }

    private final boolean isAccessibilitySelectionExtendable(see seeVar) {
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        return !unmergedConfig$ui_release.contains(yeeVar.getContentDescription()) && seeVar.getUnmergedConfig$ui_release().contains(yeeVar.getEditableText());
    }

    private final boolean isScreenReaderFocusable(see seeVar) {
        List list = (List) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yee.a.getContentDescription());
        boolean z = ((list != null ? (String) d92.firstOrNull(list) : null) == null && getInfoText(seeVar) == null && getInfoStateDescriptionOrNull(seeVar) == null && !getInfoIsCheckable(seeVar)) ? false : true;
        if (seeVar.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants()) {
            return true;
        }
        return seeVar.isUnmergedLeafNode$ui_release() && z;
    }

    private final boolean isTouchExplorationEnabled() {
        return this.e || (this.d.isEnabled() && this.d.isTouchExplorationEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifySubtreeAccessibilityStateChangedIfNeeded(qj8 qj8Var) {
        if (this.u.add(qj8Var)) {
            this.v.mo1088trySendJP2dKIU(u1h.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x01a7 -> B:91:0x01a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:91:0x01a8
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean performActionHelper(int r18, int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instruction units count: 1864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.b.performActionHelper(int, int, android.os.Bundle):boolean");
    }

    private static final boolean performActionHelper$canScroll(p8e p8eVar, float f2) {
        return (f2 < 0.0f && p8eVar.getValue().invoke().floatValue() > 0.0f) || (f2 > 0.0f && p8eVar.getValue().invoke().floatValue() < p8eVar.getMaxValue().invoke().floatValue());
    }

    private static final float performActionHelper$scrollDelta(float f2, float f3) {
        if (Math.signum(f2) == Math.signum(f3)) {
            return Math.abs(f2) < Math.abs(f3) ? f2 : f3;
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x034b  */
    private final void populateAccessibilityNodeInfoProperties(int i2, i7 i7Var, see seeVar) {
        View viewSemanticsIdToView;
        boolean z;
        boolean zBooleanValue;
        i7Var.setClassName("android.view.View");
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        if (unmergedConfig$ui_release.contains(yeeVar.getEditableText())) {
            i7Var.setClassName(P);
        }
        if (seeVar.getUnmergedConfig$ui_release().contains(yeeVar.getText())) {
            i7Var.setClassName(Q);
        }
        asd asdVar = (asd) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getRole());
        if (asdVar != null) {
            asdVar.m770unboximpl();
            if (seeVar.isFake$ui_release() || seeVar.getReplacedChildren$ui_release().isEmpty()) {
                asd.a aVar = asd.b;
                if (asd.m767equalsimpl0(asdVar.m770unboximpl(), aVar.m777getTabo7Vup1c())) {
                    i7Var.setRoleDescription(this.a.getContext().getResources().getString(R.string.tab));
                } else if (asd.m767equalsimpl0(asdVar.m770unboximpl(), aVar.m776getSwitcho7Vup1c())) {
                    i7Var.setRoleDescription(this.a.getContext().getResources().getString(R.string.switch_role));
                } else {
                    String strM1819toLegacyClassNameV4PA4sw = ffe.m1819toLegacyClassNameV4PA4sw(asdVar.m770unboximpl());
                    if (!asd.m767equalsimpl0(asdVar.m770unboximpl(), aVar.m774getImageo7Vup1c()) || seeVar.isUnmergedLeafNode$ui_release() || seeVar.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants()) {
                        i7Var.setClassName(strM1819toLegacyClassNameV4PA4sw);
                    }
                }
            }
            u1h u1hVar = u1h.a;
        }
        if (seeVar.getUnmergedConfig$ui_release().contains(lee.a.getSetText())) {
            i7Var.setClassName(P);
        }
        if (seeVar.getUnmergedConfig$ui_release().contains(yeeVar.getText())) {
            i7Var.setClassName(Q);
        }
        i7Var.setPackageName(this.a.getContext().getPackageName());
        i7Var.setImportantForAccessibility(ffe.isImportantForAccessibility(seeVar));
        List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
        int size = replacedChildren$ui_release.size();
        for (int i3 = 0; i3 < size; i3++) {
            see seeVar2 = replacedChildren$ui_release.get(i3);
            if (getCurrentSemanticsNodes().contains(seeVar2.getId())) {
                AndroidViewHolder androidViewHolder = this.a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(seeVar2.getLayoutNode$ui_release());
                if (seeVar2.getId() != -1) {
                    if (androidViewHolder != null) {
                        i7Var.addChild(androidViewHolder);
                    } else {
                        i7Var.addChild(this.a, seeVar2.getId());
                    }
                }
            }
        }
        if (i2 == this.l) {
            i7Var.setAccessibilityFocused(true);
            i7Var.addAction(i7.a.m);
        } else {
            i7Var.setAccessibilityFocused(false);
            i7Var.addAction(i7.a.l);
        }
        setText(seeVar, i7Var);
        setContentInvalid(seeVar, i7Var);
        setStateDescription(seeVar, i7Var);
        setIsCheckable(seeVar, i7Var);
        mee unmergedConfig$ui_release2 = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar2 = yee.a;
        ydg ydgVar = (ydg) nee.getOrNull(unmergedConfig$ui_release2, yeeVar2.getToggleableState());
        if (ydgVar != null) {
            if (ydgVar == ydg.On) {
                i7Var.setChecked(true);
            } else if (ydgVar == ydg.Off) {
                i7Var.setChecked(false);
            }
            u1h u1hVar2 = u1h.a;
        }
        Boolean bool = (Boolean) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar2.getSelected());
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            if (asdVar == null ? false : asd.m767equalsimpl0(asdVar.m770unboximpl(), asd.b.m777getTabo7Vup1c())) {
                i7Var.setSelected(zBooleanValue2);
            } else {
                i7Var.setChecked(zBooleanValue2);
            }
            u1h u1hVar3 = u1h.a;
        }
        if (!seeVar.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants() || seeVar.getReplacedChildren$ui_release().isEmpty()) {
            List list = (List) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar2.getContentDescription());
            i7Var.setContentDescription(list != null ? (String) d92.firstOrNull(list) : null);
        }
        String str = (String) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar2.getTestTag());
        if (str != null) {
            see parent = seeVar;
            while (true) {
                if (parent == null) {
                    zBooleanValue = false;
                    break;
                }
                mee unmergedConfig$ui_release3 = parent.getUnmergedConfig$ui_release();
                zee zeeVar = zee.a;
                if (unmergedConfig$ui_release3.contains(zeeVar.getTestTagsAsResourceId())) {
                    zBooleanValue = ((Boolean) parent.getUnmergedConfig$ui_release().get(zeeVar.getTestTagsAsResourceId())).booleanValue();
                    break;
                }
                parent = parent.getParent();
            }
            if (zBooleanValue) {
                i7Var.setViewIdResourceName(str);
            }
        }
        mee unmergedConfig$ui_release4 = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar3 = yee.a;
        if (((u1h) nee.getOrNull(unmergedConfig$ui_release4, yeeVar3.getHeading())) != null) {
            i7Var.setHeading(true);
            u1h u1hVar4 = u1h.a;
        }
        i7Var.setPassword(seeVar.getUnmergedConfig$ui_release().contains(yeeVar3.getPassword()));
        i7Var.setEditable(seeVar.getUnmergedConfig$ui_release().contains(yeeVar3.getIsEditable()));
        Integer num = (Integer) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getMaxTextLength());
        i7Var.setMaxTextLength(num != null ? num.intValue() : -1);
        i7Var.setEnabled(uq.enabled(seeVar));
        i7Var.setFocusable(seeVar.getUnmergedConfig$ui_release().contains(yeeVar3.getFocused()));
        if (i7Var.isFocusable()) {
            i7Var.setFocused(((Boolean) seeVar.getUnmergedConfig$ui_release().get(yeeVar3.getFocused())).booleanValue());
            if (i7Var.isFocused()) {
                i7Var.addAction(2);
            } else {
                i7Var.addAction(1);
            }
        }
        i7Var.setVisibleToUser(uq.isVisible(seeVar));
        wy8 wy8Var = (wy8) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getLiveRegion());
        if (wy8Var != null) {
            int iM5156unboximpl = wy8Var.m5156unboximpl();
            wy8.a aVar2 = wy8.b;
            i7Var.setLiveRegion((wy8.m5153equalsimpl0(iM5156unboximpl, aVar2.m5158getPolite0phEisY()) || !wy8.m5153equalsimpl0(iM5156unboximpl, aVar2.m5157getAssertive0phEisY())) ? 1 : 2);
            u1h u1hVar5 = u1h.a;
        }
        i7Var.setClickable(false);
        mee unmergedConfig$ui_release5 = seeVar.getUnmergedConfig$ui_release();
        lee leeVar = lee.a;
        e6 e6Var = (e6) nee.getOrNull(unmergedConfig$ui_release5, leeVar.getOnClick());
        if (e6Var != null) {
            boolean zAreEqual = t08.areEqual(nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getSelected()), Boolean.TRUE);
            asd.a aVar3 = asd.b;
            if (asdVar == null ? false : asd.m767equalsimpl0(asdVar.m770unboximpl(), aVar3.m777getTabo7Vup1c())) {
                z = true;
            } else if (asdVar == null ? false : asd.m767equalsimpl0(asdVar.m770unboximpl(), aVar3.m775getRadioButtono7Vup1c())) {
                z = true;
            } else {
                z = false;
            }
            i7Var.setClickable(!z || (z && !zAreEqual));
            if (uq.enabled(seeVar) && i7Var.isClickable()) {
                i7Var.addAction(new i7.a(16, e6Var.getLabel()));
            }
            u1h u1hVar6 = u1h.a;
        }
        i7Var.setLongClickable(false);
        e6 e6Var2 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getOnLongClick());
        if (e6Var2 != null) {
            i7Var.setLongClickable(true);
            if (uq.enabled(seeVar)) {
                i7Var.addAction(new i7.a(32, e6Var2.getLabel()));
            }
            u1h u1hVar7 = u1h.a;
        }
        e6 e6Var3 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getCopyText());
        if (e6Var3 != null) {
            i7Var.addAction(new i7.a(16384, e6Var3.getLabel()));
            u1h u1hVar8 = u1h.a;
        }
        if (uq.enabled(seeVar)) {
            e6 e6Var4 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getSetText());
            if (e6Var4 != null) {
                i7Var.addAction(new i7.a(2097152, e6Var4.getLabel()));
                u1h u1hVar9 = u1h.a;
            }
            e6 e6Var5 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getOnImeAction());
            if (e6Var5 != null) {
                i7Var.addAction(new i7.a(android.R.id.accessibilityActionImeEnter, e6Var5.getLabel()));
                u1h u1hVar10 = u1h.a;
            }
            e6 e6Var6 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getCutText());
            if (e6Var6 != null) {
                i7Var.addAction(new i7.a(65536, e6Var6.getLabel()));
                u1h u1hVar11 = u1h.a;
            }
            e6 e6Var7 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getPasteText());
            if (e6Var7 != null) {
                if (i7Var.isFocused() && this.a.getClipboardManager().hasText()) {
                    i7Var.addAction(new i7.a(32768, e6Var7.getLabel()));
                }
                u1h u1hVar12 = u1h.a;
            }
        }
        String iterableTextForAccessibility = getIterableTextForAccessibility(seeVar);
        if (!(iterableTextForAccessibility == null || iterableTextForAccessibility.length() == 0)) {
            i7Var.setTextSelection(getAccessibilitySelectionStart(seeVar), getAccessibilitySelectionEnd(seeVar));
            e6 e6Var8 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getSetSelection());
            i7Var.addAction(new i7.a(131072, e6Var8 != null ? e6Var8.getLabel() : null));
            i7Var.addAction(256);
            i7Var.addAction(512);
            i7Var.setMovementGranularities(11);
            List list2 = (List) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getContentDescription());
            if ((list2 == null || list2.isEmpty()) && seeVar.getUnmergedConfig$ui_release().contains(leeVar.getGetTextLayoutResult()) && !uq.excludeLineAndPageGranularities(seeVar)) {
                i7Var.setMovementGranularities(i7Var.getMovementGranularities() | 20);
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        ArrayList arrayList = new ArrayList();
        arrayList.add(T);
        CharSequence text = i7Var.getText();
        if (!(text == null || text.length() == 0) && seeVar.getUnmergedConfig$ui_release().contains(leeVar.getGetTextLayoutResult())) {
            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
        }
        if (seeVar.getUnmergedConfig$ui_release().contains(yeeVar3.getTestTag())) {
            arrayList.add(S);
        }
        i7Var.setAvailableExtraData(arrayList);
        nwc nwcVar = (nwc) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getProgressBarRangeInfo());
        if (nwcVar != null) {
            if (seeVar.getUnmergedConfig$ui_release().contains(leeVar.getSetProgress())) {
                i7Var.setClassName("android.widget.SeekBar");
            } else {
                i7Var.setClassName("android.widget.ProgressBar");
            }
            if (nwcVar != nwc.d.getIndeterminate()) {
                i7Var.setRangeInfo(i7.h.obtain(1, nwcVar.getRange().getStart().floatValue(), nwcVar.getRange().getEndInclusive().floatValue(), nwcVar.getCurrent()));
            }
            if (seeVar.getUnmergedConfig$ui_release().contains(leeVar.getSetProgress()) && uq.enabled(seeVar)) {
                if (nwcVar.getCurrent() < y6d.coerceAtLeast(nwcVar.getRange().getEndInclusive().floatValue(), nwcVar.getRange().getStart().floatValue())) {
                    i7Var.addAction(i7.a.r);
                }
                if (nwcVar.getCurrent() > y6d.coerceAtMost(nwcVar.getRange().getStart().floatValue(), nwcVar.getRange().getEndInclusive().floatValue())) {
                    i7Var.addAction(i7.a.s);
                }
            }
        }
        C0111b.addSetProgressAction(i7Var, seeVar);
        f82.setCollectionInfo(seeVar, i7Var);
        f82.setCollectionItemInfo(seeVar, i7Var);
        p8e p8eVar = (p8e) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getHorizontalScrollAxisRange());
        e6 e6Var9 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getScrollBy());
        if (p8eVar != null && e6Var9 != null) {
            if (!f82.hasCollectionInfo(seeVar)) {
                i7Var.setClassName("android.widget.HorizontalScrollView");
            }
            if (p8eVar.getMaxValue().invoke().floatValue() > 0.0f) {
                i7Var.setScrollable(true);
            }
            if (uq.enabled(seeVar)) {
                if (populateAccessibilityNodeInfoProperties$canScrollForward(p8eVar)) {
                    i7Var.addAction(i7.a.r);
                    i7Var.addAction(!uq.isRtl(seeVar) ? i7.a.G : i7.a.E);
                }
                if (populateAccessibilityNodeInfoProperties$canScrollBackward(p8eVar)) {
                    i7Var.addAction(i7.a.s);
                    i7Var.addAction(!uq.isRtl(seeVar) ? i7.a.E : i7.a.G);
                }
            }
        }
        p8e p8eVar2 = (p8e) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getVerticalScrollAxisRange());
        if (p8eVar2 != null && e6Var9 != null) {
            if (!f82.hasCollectionInfo(seeVar)) {
                i7Var.setClassName("android.widget.ScrollView");
            }
            if (p8eVar2.getMaxValue().invoke().floatValue() > 0.0f) {
                i7Var.setScrollable(true);
            }
            if (uq.enabled(seeVar)) {
                if (populateAccessibilityNodeInfoProperties$canScrollForward(p8eVar2)) {
                    i7Var.addAction(i7.a.r);
                    i7Var.addAction(i7.a.F);
                }
                if (populateAccessibilityNodeInfoProperties$canScrollBackward(p8eVar2)) {
                    i7Var.addAction(i7.a.s);
                    i7Var.addAction(i7.a.D);
                }
            }
        }
        if (i4 >= 29) {
            c.addPageActions(i7Var, seeVar);
        }
        i7Var.setPaneTitle((CharSequence) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar3.getPaneTitle()));
        if (uq.enabled(seeVar)) {
            e6 e6Var10 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getExpand());
            if (e6Var10 != null) {
                i7Var.addAction(new i7.a(262144, e6Var10.getLabel()));
                u1h u1hVar13 = u1h.a;
            }
            e6 e6Var11 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getCollapse());
            if (e6Var11 != null) {
                i7Var.addAction(new i7.a(524288, e6Var11.getLabel()));
                u1h u1hVar14 = u1h.a;
            }
            e6 e6Var12 = (e6) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), leeVar.getDismiss());
            if (e6Var12 != null) {
                i7Var.addAction(new i7.a(1048576, e6Var12.getLabel()));
                u1h u1hVar15 = u1h.a;
            }
            if (seeVar.getUnmergedConfig$ui_release().contains(leeVar.getCustomActions())) {
                List list3 = (List) seeVar.getUnmergedConfig$ui_release().get(leeVar.getCustomActions());
                int size2 = list3.size();
                wt7 wt7Var = Y;
                if (size2 >= wt7Var.getSize()) {
                    throw new IllegalStateException("Can't have more than " + wt7Var.getSize() + " custom actions for one widget");
                }
                taf<CharSequence> tafVar = new taf<>(0, 1, null);
                opa<CharSequence> opaVarMutableObjectIntMapOf = g3b.mutableObjectIntMapOf();
                if (this.r.containsKey(i2)) {
                    opa<CharSequence> opaVar = this.r.get(i2);
                    qoa qoaVar = new qoa(0, 1, null);
                    int[] iArr = wt7Var.a;
                    int i5 = wt7Var.b;
                    for (int i6 = 0; i6 < i5; i6++) {
                        qoaVar.add(iArr[i6]);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size3 = list3.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        pa3 pa3Var = (pa3) list3.get(i7);
                        t08.checkNotNull(opaVar);
                        if (opaVar.contains(pa3Var.getLabel())) {
                            int i8 = opaVar.get(pa3Var.getLabel());
                            tafVar.put(i8, pa3Var.getLabel());
                            opaVarMutableObjectIntMapOf.set(pa3Var.getLabel(), i8);
                            qoaVar.remove(i8);
                            i7Var.addAction(new i7.a(i8, pa3Var.getLabel()));
                        } else {
                            arrayList2.add(pa3Var);
                        }
                    }
                    int size4 = arrayList2.size();
                    for (int i9 = 0; i9 < size4; i9++) {
                        pa3 pa3Var2 = (pa3) arrayList2.get(i9);
                        int i10 = qoaVar.get(i9);
                        tafVar.put(i10, pa3Var2.getLabel());
                        opaVarMutableObjectIntMapOf.set(pa3Var2.getLabel(), i10);
                        i7Var.addAction(new i7.a(i10, pa3Var2.getLabel()));
                    }
                } else {
                    int size5 = list3.size();
                    for (int i11 = 0; i11 < size5; i11++) {
                        pa3 pa3Var3 = (pa3) list3.get(i11);
                        int i12 = Y.get(i11);
                        tafVar.put(i12, pa3Var3.getLabel());
                        opaVarMutableObjectIntMapOf.set(pa3Var3.getLabel(), i12);
                        i7Var.addAction(new i7.a(i12, pa3Var3.getLabel()));
                    }
                }
                this.q.put(i2, tafVar);
                this.r.put(i2, opaVarMutableObjectIntMapOf);
            }
        }
        i7Var.setScreenReaderFocusable(isScreenReaderFocusable(seeVar));
        int orDefault = this.A.getOrDefault(i2, -1);
        if (orDefault != -1) {
            View viewSemanticsIdToView2 = ffe.semanticsIdToView(this.a.getAndroidViewsHandler$ui_release(), orDefault);
            if (viewSemanticsIdToView2 != null) {
                i7Var.setTraversalBefore(viewSemanticsIdToView2);
            } else {
                i7Var.setTraversalBefore(this.a, orDefault);
            }
            addExtraDataToAccessibilityNodeInfoHelper(i2, i7Var, this.C, null);
        }
        int orDefault2 = this.B.getOrDefault(i2, -1);
        if (orDefault2 == -1 || (viewSemanticsIdToView = ffe.semanticsIdToView(this.a.getAndroidViewsHandler$ui_release(), orDefault2)) == null) {
            return;
        }
        i7Var.setTraversalAfter(viewSemanticsIdToView);
        addExtraDataToAccessibilityNodeInfoHelper(i2, i7Var, this.D, null);
    }

    private static final boolean populateAccessibilityNodeInfoProperties$canScrollBackward(p8e p8eVar) {
        return (p8eVar.getValue().invoke().floatValue() > 0.0f && !p8eVar.getReverseScrolling()) || (p8eVar.getValue().invoke().floatValue() < p8eVar.getMaxValue().invoke().floatValue() && p8eVar.getReverseScrolling());
    }

    private static final boolean populateAccessibilityNodeInfoProperties$canScrollForward(p8e p8eVar) {
        return (p8eVar.getValue().invoke().floatValue() < p8eVar.getMaxValue().invoke().floatValue() && !p8eVar.getReverseScrolling()) || (p8eVar.getValue().invoke().floatValue() > 0.0f && p8eVar.getReverseScrolling());
    }

    private final boolean registerScrollingId(int i2, List<b9e> list) {
        boolean z;
        b9e b9eVarFindById = ffe.findById(list, i2);
        if (b9eVarFindById != null) {
            z = false;
        } else {
            b9eVarFindById = new b9e(i2, this.J, null, null, null, null);
            z = true;
        }
        this.J.add(b9eVarFindById);
        return z;
    }

    private final boolean requestAccessibilityFocus(int i2) {
        if (!isTouchExplorationEnabled() || isAccessibilityFocused(i2)) {
            return false;
        }
        int i3 = this.l;
        if (i3 != Integer.MIN_VALUE) {
            e(this, i3, 65536, null, null, 12, null);
        }
        this.l = i2;
        this.a.invalidate();
        e(this, i2, 32768, null, null, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleScrollEventIfNeeded(b9e b9eVar) {
        if (b9eVar.isValidOwnerScope()) {
            this.a.getSnapshotObserver().observeReads$ui_release(b9eVar, this.K, new n(b9eVar, this));
        }
    }

    private final Comparator<see> semanticComparator(boolean z) {
        return new q(new p(z ? h.a : f.a, qj8.A1.getZComparator$ui_release()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void semanticsChangeChecker$lambda$60(b bVar) {
        Trace.beginSection("measureAndLayout");
        try {
            gtb.measureAndLayout$default(bVar.a, false, 1, null);
            u1h u1hVar = u1h.a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                bVar.checkForSemanticsChanges();
                Trace.endSection();
                bVar.H = false;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int semanticsNodeIdToAccessibilityVirtualNodeId(int i2) {
        if (i2 == this.a.getSemanticsOwner().getUnmergedRootSemanticsNode().getId()) {
            return -1;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[LOOP:1: B:15:0x0054->B:28:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0097 A[EDGE_INSN: B:42:0x0097->B:29:0x0097 BREAK  A[LOOP:1: B:15:0x0054->B:28:0x0094], SYNTHETIC] */
    private final void sendAccessibilitySemanticsStructureChangeEvents(see seeVar, tee teeVar) {
        toa toaVarMutableIntSetOf = wu7.mutableIntSetOf();
        List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
        int size = replacedChildren$ui_release.size();
        for (int i2 = 0; i2 < size; i2++) {
            see seeVar2 = replacedChildren$ui_release.get(i2);
            if (getCurrentSemanticsNodes().contains(seeVar2.getId())) {
                if (!teeVar.getChildren().contains(seeVar2.getId())) {
                    notifySubtreeAccessibilityStateChangedIfNeeded(seeVar.getLayoutNode$ui_release());
                    return;
                }
                toaVarMutableIntSetOf.add(seeVar2.getId());
            }
        }
        toa children = teeVar.getChildren();
        int[] iArr = children.b;
        long[] jArr = children.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j2 = jArr[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j2) < 128 && !toaVarMutableIntSetOf.contains(iArr[(i3 << 3) + i5])) {
                            notifySubtreeAccessibilityStateChangedIfNeeded(seeVar.getLayoutNode$ui_release());
                            return;
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List<see> replacedChildren$ui_release2 = seeVar.getReplacedChildren$ui_release();
        int size2 = replacedChildren$ui_release2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            see seeVar3 = replacedChildren$ui_release2.get(i6);
            if (getCurrentSemanticsNodes().contains(seeVar3.getId())) {
                tee teeVar2 = this.F.get(seeVar3.getId());
                t08.checkNotNull(teeVar2);
                sendAccessibilitySemanticsStructureChangeEvents(seeVar3, teeVar2);
            }
        }
    }

    private final boolean sendEvent(AccessibilityEvent accessibilityEvent) {
        if (!isEnabled$ui_release()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.n = true;
        }
        try {
            return this.c.invoke(accessibilityEvent).booleanValue();
        } finally {
            this.n = false;
        }
    }

    private final boolean sendEventForVirtualView(int i2, int i3, Integer num, List<String> list) {
        if (i2 == Integer.MIN_VALUE || !isEnabled$ui_release()) {
            return false;
        }
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i2, i3);
        if (num != null) {
            accessibilityEventCreateEvent.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventCreateEvent.setContentDescription(ww8.fastJoinToString$default(list, ",", null, null, 0, null, null, 62, null));
        }
        Trace.beginSection("sendEvent");
        try {
            return sendEvent(accessibilityEventCreateEvent);
        } finally {
            Trace.endSection();
        }
    }

    private final void sendPaneChangeEvents(int i2, int i3, String str) {
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i2), 32);
        accessibilityEventCreateEvent.setContentChangeTypes(i3);
        if (str != null) {
            accessibilityEventCreateEvent.getText().add(str);
        }
        sendEvent(accessibilityEventCreateEvent);
    }

    private final void sendPendingTextTraversedAtGranularityEvent(int i2) {
        g gVar = this.x;
        if (gVar != null) {
            if (i2 != gVar.getNode().getId()) {
                return;
            }
            if (SystemClock.uptimeMillis() - gVar.getTraverseTime() <= 1000) {
                AccessibilityEvent accessibilityEventCreateEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(gVar.getNode().getId()), 131072);
                accessibilityEventCreateEvent.setFromIndex(gVar.getFromIndex());
                accessibilityEventCreateEvent.setToIndex(gVar.getToIndex());
                accessibilityEventCreateEvent.setAction(gVar.getAction());
                accessibilityEventCreateEvent.setMovementGranularity(gVar.getGranularity());
                accessibilityEventCreateEvent.getText().add(getIterableTextForAccessibility(gVar.getNode()));
                sendEvent(accessibilityEventCreateEvent);
            }
        }
        this.x = null;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0564  */
    /*  JADX ERROR: NullPointerException in pass: ProcessVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getUseList()" because "ssaVar" is null
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    private final void sendSemanticsPropertyChangeEvents(defpackage.eu7<defpackage.vee> r38) {
        /*
            Method dump skipped, instruction units count: 1599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.b.sendSemanticsPropertyChangeEvents(eu7):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v12, types: [T, qj8] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, qj8] */
    private final void sendSubtreeChangeAccessibilityEvents(qj8 qj8Var, toa toaVar) {
        mee collapsedSemantics$ui_release;
        ?? FindClosestParentNode;
        if (qj8Var.isAttached() && !this.a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(qj8Var)) {
            int size = this.u.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (ffe.isAncestorOf(this.u.valueAt(i2), qj8Var)) {
                    return;
                }
            }
            Trace.beginSection("GetSemanticsNode");
            try {
                gdd.h hVar = new gdd.h();
                ?? FindClosestParentNode2 = qj8Var.getNodes$ui_release().m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8)) ? qj8Var : uq.findClosestParentNode(qj8Var, s.a);
                hVar.a = FindClosestParentNode2;
                if (FindClosestParentNode2 != 0 && (collapsedSemantics$ui_release = FindClosestParentNode2.getCollapsedSemantics$ui_release()) != null) {
                    if (!collapsedSemantics$ui_release.isMergingSemanticsOfDescendants() && (FindClosestParentNode = uq.findClosestParentNode((qj8) hVar.a, r.a)) != 0) {
                        hVar.a = FindClosestParentNode;
                    }
                    qj8 qj8Var2 = (qj8) hVar.a;
                    if (qj8Var2 == null) {
                        Trace.endSection();
                        return;
                    }
                    int semanticsId = qj8Var2.getSemanticsId();
                    Trace.endSection();
                    if (toaVar.add(semanticsId)) {
                        e(this, semanticsNodeIdToAccessibilityVirtualNodeId(semanticsId), 2048, 1, null, 8, null);
                        return;
                    }
                    return;
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    private final void sendTypeViewScrolledAccessibilityEvent(qj8 qj8Var) {
        if (qj8Var.isAttached() && !this.a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(qj8Var)) {
            int semanticsId = qj8Var.getSemanticsId();
            p8e p8eVar = this.o.get(semanticsId);
            p8e p8eVar2 = this.p.get(semanticsId);
            if (p8eVar == null && p8eVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventCreateEvent = createEvent(semanticsId, 4096);
            if (p8eVar != null) {
                accessibilityEventCreateEvent.setScrollX((int) p8eVar.getValue().invoke().floatValue());
                accessibilityEventCreateEvent.setMaxScrollX((int) p8eVar.getMaxValue().invoke().floatValue());
            }
            if (p8eVar2 != null) {
                accessibilityEventCreateEvent.setScrollY((int) p8eVar2.getValue().invoke().floatValue());
                accessibilityEventCreateEvent.setMaxScrollY((int) p8eVar2.getMaxValue().invoke().floatValue());
            }
            sendEvent(accessibilityEventCreateEvent);
        }
    }

    private final boolean setAccessibilitySelection(see seeVar, int i2, int i3, boolean z) {
        String iterableTextForAccessibility;
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        lee leeVar = lee.a;
        if (unmergedConfig$ui_release.contains(leeVar.getSetSelection()) && uq.enabled(seeVar)) {
            an6 an6Var = (an6) ((e6) seeVar.getUnmergedConfig$ui_release().get(leeVar.getSetSelection())).getAction();
            if (an6Var != null) {
                return ((Boolean) an6Var.invoke(Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
            }
            return false;
        }
        if ((i2 == i3 && i3 == this.s) || (iterableTextForAccessibility = getIterableTextForAccessibility(seeVar)) == null) {
            return false;
        }
        if (i2 < 0 || i2 != i3 || i3 > iterableTextForAccessibility.length()) {
            i2 = -1;
        }
        this.s = i2;
        boolean z2 = iterableTextForAccessibility.length() > 0;
        sendEvent(createTextSelectionChangedEvent(semanticsNodeIdToAccessibilityVirtualNodeId(seeVar.getId()), z2 ? Integer.valueOf(this.s) : null, z2 ? Integer.valueOf(this.s) : null, z2 ? Integer.valueOf(iterableTextForAccessibility.length()) : null, iterableTextForAccessibility));
        sendPendingTextTraversedAtGranularityEvent(seeVar.getId());
        return true;
    }

    private final void setContentInvalid(see seeVar, i7 i7Var) {
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        if (unmergedConfig$ui_release.contains(yeeVar.getError())) {
            i7Var.setContentInvalid(true);
            i7Var.setError((CharSequence) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yeeVar.getError()));
        }
    }

    private final void setIsCheckable(see seeVar, i7 i7Var) {
        i7Var.setCheckable(getInfoIsCheckable(seeVar));
    }

    private final void setStateDescription(see seeVar, i7 i7Var) {
        i7Var.setStateDescription(getInfoStateDescriptionOrNull(seeVar));
    }

    private final void setText(see seeVar, i7 i7Var) {
        iz infoText = getInfoText(seeVar);
        i7Var.setText(infoText != null ? toSpannableString(infoText) : null);
    }

    private final void setTraversalValues() {
        this.A.clear();
        this.B.clear();
        vee veeVar = getCurrentSemanticsNodes().get(-1);
        see semanticsNode = veeVar != null ? veeVar.getSemanticsNode() : null;
        t08.checkNotNull(semanticsNode);
        List<see> listSubtreeSortedByGeometryGrouping = subtreeSortedByGeometryGrouping(uq.isRtl(semanticsNode), t82.mutableListOf(semanticsNode));
        int lastIndex = t82.getLastIndex(listSubtreeSortedByGeometryGrouping);
        int i2 = 1;
        if (1 > lastIndex) {
            return;
        }
        while (true) {
            int id = listSubtreeSortedByGeometryGrouping.get(i2 - 1).getId();
            int id2 = listSubtreeSortedByGeometryGrouping.get(i2).getId();
            this.A.set(id, id2);
            this.B.set(id2, id);
            if (i2 == lastIndex) {
                return;
            } else {
                i2++;
            }
        }
    }

    private final List<see> sortByGeometryGroupings(boolean z, ArrayList<see> arrayList, soa<List<see>> soaVar) {
        ArrayList arrayList2 = new ArrayList();
        int lastIndex = t82.getLastIndex(arrayList);
        int size = 0;
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                see seeVar = arrayList.get(i2);
                if (i2 == 0 || !sortByGeometryGroupings$placedEntryRowOverlaps(arrayList2, seeVar)) {
                    arrayList2.add(new zvb(seeVar.getBoundsInWindow(), t82.mutableListOf(seeVar)));
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        x82.sortWith(arrayList2, i.a);
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            zvb zvbVar = (zvb) arrayList2.get(i3);
            x82.sortWith((List) zvbVar.getSecond(), new q(new p(z ? h.a : f.a, qj8.A1.getZComparator$ui_release())));
            arrayList3.addAll((Collection) zvbVar.getSecond());
        }
        final t tVar = t.a;
        x82.sortWith(arrayList3, new Comparator() { // from class: qq
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return b.sortByGeometryGroupings$lambda$15(tVar, obj, obj2);
            }
        });
        while (size <= t82.getLastIndex(arrayList3)) {
            List<see> list = soaVar.get(((see) arrayList3.get(size)).getId());
            if (list != null) {
                if (isScreenReaderFocusable((see) arrayList3.get(size))) {
                    size++;
                } else {
                    arrayList3.remove(size);
                }
                arrayList3.addAll(size, list);
                size += list.size();
            } else {
                size++;
            }
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sortByGeometryGroupings$lambda$15(wm6 wm6Var, Object obj, Object obj2) {
        return ((Number) wm6Var.invoke(obj, obj2)).intValue();
    }

    private static final boolean sortByGeometryGroupings$placedEntryRowOverlaps(ArrayList<zvb<ocd, List<see>>> arrayList, see seeVar) {
        float top = seeVar.getBoundsInWindow().getTop();
        float bottom = seeVar.getBoundsInWindow().getBottom();
        boolean z = top >= bottom;
        int lastIndex = t82.getLastIndex(arrayList);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                ocd first = arrayList.get(i2).getFirst();
                boolean z2 = first.getTop() >= first.getBottom();
                if (!z && !z2 && Math.max(top, first.getTop()) < Math.min(bottom, first.getBottom())) {
                    arrayList.set(i2, new zvb<>(first.intersect(0.0f, top, Float.POSITIVE_INFINITY, bottom), arrayList.get(i2).getSecond()));
                    arrayList.get(i2).getSecond().add(seeVar);
                    return true;
                }
                if (i2 != lastIndex) {
                    i2++;
                }
            }
        }
        return false;
    }

    private final List<see> subtreeSortedByGeometryGrouping(boolean z, List<see> list) {
        soa<List<see>> soaVarMutableIntObjectMapOf = fu7.mutableIntObjectMapOf();
        ArrayList<see> arrayList = new ArrayList<>();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            geometryDepthFirstSearch(list.get(i2), arrayList, soaVarMutableIntObjectMapOf);
        }
        return sortByGeometryGroupings(z, arrayList, soaVarMutableIntObjectMapOf);
    }

    private final RectF toScreenCoords(see seeVar, ocd ocdVar) {
        if (seeVar == null) {
            return null;
        }
        ocd ocdVarM3564translatek4lQ0M = ocdVar.m3564translatek4lQ0M(seeVar.m4336getPositionInRootF1C5BW0());
        ocd boundsInRoot = seeVar.getBoundsInRoot();
        ocd ocdVarIntersect = ocdVarM3564translatek4lQ0M.overlaps(boundsInRoot) ? ocdVarM3564translatek4lQ0M.intersect(boundsInRoot) : null;
        if (ocdVarIntersect == null) {
            return null;
        }
        long jMo716localToScreenMKHz9U = this.a.mo716localToScreenMKHz9U(oib.Offset(ocdVarIntersect.getLeft(), ocdVarIntersect.getTop()));
        long jMo716localToScreenMKHz9U2 = this.a.mo716localToScreenMKHz9U(oib.Offset(ocdVarIntersect.getRight(), ocdVarIntersect.getBottom()));
        return new RectF(kib.m2899getXimpl(jMo716localToScreenMKHz9U), kib.m2900getYimpl(jMo716localToScreenMKHz9U), kib.m2899getXimpl(jMo716localToScreenMKHz9U2), kib.m2900getYimpl(jMo716localToScreenMKHz9U2));
    }

    private final SpannableString toSpannableString(iz izVar) {
        return (SpannableString) trimToSize(lo.toAccessibilitySpannableString(izVar, this.a.getDensity(), this.a.getFontFamilyResolver(), this.E), 100000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void touchExplorationStateListener$lambda$1(b bVar, boolean z) {
        bVar.i = bVar.d.getEnabledAccessibilityServiceList(-1);
    }

    private final boolean traverseAtGranularity(see seeVar, int i2, boolean z, boolean z2) {
        int accessibilitySelectionStart;
        int i3;
        int id = seeVar.getId();
        Integer num = this.t;
        if (num == null || id != num.intValue()) {
            this.s = -1;
            this.t = Integer.valueOf(seeVar.getId());
        }
        String iterableTextForAccessibility = getIterableTextForAccessibility(seeVar);
        boolean z3 = false;
        if (iterableTextForAccessibility != null && iterableTextForAccessibility.length() != 0) {
            androidx.compose.ui.platform.a.f iteratorForGranularity = getIteratorForGranularity(seeVar, i2);
            if (iteratorForGranularity == null) {
                return false;
            }
            int accessibilitySelectionEnd = getAccessibilitySelectionEnd(seeVar);
            if (accessibilitySelectionEnd == -1) {
                accessibilitySelectionEnd = z ? 0 : iterableTextForAccessibility.length();
            }
            int[] iArrFollowing = z ? iteratorForGranularity.following(accessibilitySelectionEnd) : iteratorForGranularity.preceding(accessibilitySelectionEnd);
            if (iArrFollowing == null) {
                return false;
            }
            int i4 = iArrFollowing[0];
            z3 = true;
            int i5 = iArrFollowing[1];
            if (z2 && isAccessibilitySelectionExtendable(seeVar)) {
                accessibilitySelectionStart = getAccessibilitySelectionStart(seeVar);
                if (accessibilitySelectionStart == -1) {
                    accessibilitySelectionStart = z ? i4 : i5;
                }
                i3 = z ? i5 : i4;
            } else {
                accessibilitySelectionStart = z ? i5 : i4;
                i3 = accessibilitySelectionStart;
            }
            this.x = new g(seeVar, z ? 256 : 512, i2, i4, i5, SystemClock.uptimeMillis());
            setAccessibilitySelection(seeVar, accessibilitySelectionStart, i3, true);
        }
        return z3;
    }

    private final <T extends CharSequence> T trimToSize(T t2, @nu7(from = 1) int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (t2 == null || t2.length() == 0 || t2.length() <= i2) {
            return t2;
        }
        int i3 = i2 - 1;
        if (Character.isHighSurrogate(t2.charAt(i3)) && Character.isLowSurrogate(t2.charAt(i2))) {
            i2 = i3;
        }
        T t3 = (T) t2.subSequence(0, i2);
        t08.checkNotNull(t3, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return t3;
    }

    private final void updateHoveredVirtualView(int i2) {
        int i3 = this.b;
        if (i3 == i2) {
            return;
        }
        this.b = i2;
        e(this, i2, 128, null, null, 12, null);
        e(this, i3, 256, null, null, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009c A[LOOP:0: B:5:0x0024->B:28:0x009c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7 A[EDGE_INSN: B:54:0x00a7->B:29:0x00a7 BREAK  A[LOOP:0: B:5:0x0024->B:28:0x009c], SYNTHETIC] */
    private final void updateSemanticsNodesCopyAndPanes() {
        mee unmergedConfig;
        toa toaVar = new toa(0, 1, null);
        toa toaVar2 = this.z;
        int[] iArr = toaVar2.b;
        long[] jArr = toaVar2.a;
        int length = jArr.length - 2;
        long j2 = 128;
        long j3 = 255;
        char c2 = 7;
        long j4 = -9187201950435737472L;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j5 = jArr[i2];
                long[] jArr2 = jArr;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                    jArr = jArr2;
                    j2 = 128;
                    j3 = 255;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((j5 & j3) < j2) {
                            int i5 = iArr[(i2 << 3) + i4];
                            vee veeVar = getCurrentSemanticsNodes().get(i5);
                            see semanticsNode = veeVar != null ? veeVar.getSemanticsNode() : null;
                            if (semanticsNode == null || !semanticsNode.getUnmergedConfig$ui_release().contains(yee.a.getPaneTitle())) {
                                toaVar.add(i5);
                                tee teeVar = this.F.get(i5);
                                sendPaneChangeEvents(i5, 32, (teeVar == null || (unmergedConfig = teeVar.getUnmergedConfig()) == null) ? null : (String) nee.getOrNull(unmergedConfig, yee.a.getPaneTitle()));
                            }
                        }
                        j5 >>= 8;
                        i4++;
                        j2 = 128;
                        j3 = 255;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                    jArr = jArr2;
                    j2 = 128;
                    j3 = 255;
                }
            }
        }
        this.z.removeAll(toaVar);
        this.F.clear();
        eu7<vee> currentSemanticsNodes = getCurrentSemanticsNodes();
        int[] iArr2 = currentSemanticsNodes.b;
        Object[] objArr = currentSemanticsNodes.c;
        long[] jArr3 = currentSemanticsNodes.a;
        int length2 = jArr3.length - 2;
        if (length2 >= 0) {
            int i6 = 0;
            while (true) {
                long j6 = jArr3[i6];
                if ((((~j6) << c2) & j6 & j4) != j4) {
                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j6 & 255) < 128) {
                            int i9 = (i6 << 3) + i8;
                            int i10 = iArr2[i9];
                            vee veeVar2 = (vee) objArr[i9];
                            mee unmergedConfig$ui_release = veeVar2.getSemanticsNode().getUnmergedConfig$ui_release();
                            yee yeeVar = yee.a;
                            if (unmergedConfig$ui_release.contains(yeeVar.getPaneTitle()) && this.z.add(i10)) {
                                sendPaneChangeEvents(i10, 16, (String) veeVar2.getSemanticsNode().getUnmergedConfig$ui_release().get(yeeVar.getPaneTitle()));
                            }
                            this.F.set(i10, new tee(veeVar2.getSemanticsNode(), getCurrentSemanticsNodes()));
                        }
                        j6 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                }
                if (i6 == length2) {
                    break;
                }
                i6++;
                c2 = 7;
                j4 = -9187201950435737472L;
            }
        }
        this.G = new tee(this.a.getSemanticsOwner().getUnmergedRootSemanticsNode(), getCurrentSemanticsNodes());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:56:0x00f9, B:27:0x0069, B:31:0x007b, B:33:0x0083, B:57:0x00fe, B:58:0x0101, B:20:0x0052, B:13:0x0035, B:55:0x00f7, B:34:0x008b, B:36:0x0091, B:38:0x009a, B:40:0x00ac, B:42:0x00b7, B:44:0x00be, B:45:0x00c1, B:47:0x00c3, B:48:0x00c6, B:49:0x00c7, B:51:0x00ce, B:52:0x00d7), top: B:67:0x0023, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0091 A[Catch: all -> 0x003b, TryCatch #3 {all -> 0x003b, blocks: (B:13:0x0035, B:55:0x00f7, B:34:0x008b, B:36:0x0091, B:38:0x009a, B:40:0x00ac, B:42:0x00b7, B:44:0x00be, B:45:0x00c1, B:47:0x00c3, B:48:0x00c6, B:49:0x00c7, B:51:0x00ce, B:52:0x00d7, B:39:0x00a7, B:41:0x00b4), top: B:70:0x0035, outer: #1, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009a A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #3 {all -> 0x003b, blocks: (B:13:0x0035, B:55:0x00f7, B:34:0x008b, B:36:0x0091, B:38:0x009a, B:40:0x00ac, B:42:0x00b7, B:44:0x00be, B:45:0x00c1, B:47:0x00c3, B:48:0x00c6, B:49:0x00c7, B:51:0x00ce, B:52:0x00d7, B:39:0x00a7, B:41:0x00b4), top: B:70:0x0035, outer: #1, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce A[Catch: all -> 0x003b, TryCatch #3 {all -> 0x003b, blocks: (B:13:0x0035, B:55:0x00f7, B:34:0x008b, B:36:0x0091, B:38:0x009a, B:40:0x00ac, B:42:0x00b7, B:44:0x00be, B:45:0x00c1, B:47:0x00c3, B:48:0x00c6, B:49:0x00c7, B:51:0x00ce, B:52:0x00d7, B:39:0x00a7, B:41:0x00b4), top: B:70:0x0035, outer: #1, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f4 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public final java.lang.Object boundsUpdatesEventLoop$ui_release(@defpackage.dza defpackage.uy2<? super defpackage.u1h> r13) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.b.boundsUpdatesEventLoop$ui_release(uy2):java.lang.Object");
    }

    /* JADX INFO: renamed from: canScroll-0AR0LA0$ui_release, reason: not valid java name */
    public final boolean m727canScroll0AR0LA0$ui_release(boolean z, int i2, long j2) {
        if (t08.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return m726canScrollmoWRBKg(getCurrentSemanticsNodes(), z, i2, j2);
        }
        return false;
    }

    public final boolean dispatchHoverEvent$ui_release(@dza MotionEvent motionEvent) {
        if (!isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iHitTestSemanticsAt$ui_release = hitTestSemanticsAt$ui_release(motionEvent.getX(), motionEvent.getY());
            boolean zDispatchGenericMotionEvent = this.a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
            updateHoveredVirtualView(iHitTestSemanticsAt$ui_release);
            if (iHitTestSemanticsAt$ui_release == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.b == Integer.MIN_VALUE) {
            return this.a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
        }
        updateHoveredVirtualView(Integer.MIN_VALUE);
        return true;
    }

    public final boolean getAccessibilityForceEnabledForTesting$ui_release() {
        return this.e;
    }

    @Override // defpackage.g6
    @dza
    public n7 getAccessibilityNodeProvider(@dza View view) {
        return this.k;
    }

    @dza
    public final String getExtraDataTestTraversalAfterVal$ui_release() {
        return this.D;
    }

    @dza
    public final String getExtraDataTestTraversalBeforeVal$ui_release() {
        return this.C;
    }

    public final int getHoveredVirtualViewId$ui_release() {
        return this.b;
    }

    @dza
    public final poa getIdToAfterMap$ui_release() {
        return this.B;
    }

    @dza
    public final poa getIdToBeforeMap$ui_release() {
        return this.A;
    }

    @dza
    public final gm6<AccessibilityEvent, Boolean> getOnSendAccessibilityEvent$ui_release() {
        return this.c;
    }

    public final long getSendRecurringAccessibilityEventsIntervalMillis$ui_release() {
        return this.f;
    }

    @dza
    public final AndroidComposeView getView() {
        return this.a;
    }

    @mkh
    public final int hitTestSemanticsAt$ui_release(float f2, float f3) {
        lxa nodes$ui_release;
        gtb.measureAndLayout$default(this.a, false, 1, null);
        r77 r77Var = new r77();
        this.a.getRoot().m3985hitTestSemanticsM_7yMNQ$ui_release(oib.Offset(f2, f3), r77Var, (12 & 4) != 0, (12 & 8) != 0);
        androidx.compose.ui.e.d dVar = (androidx.compose.ui.e.d) d92.lastOrNull((List) r77Var);
        qj8 qj8VarRequireLayoutNode = dVar != null ? xw3.requireLayoutNode(dVar) : null;
        if (qj8VarRequireLayoutNode != null && (nodes$ui_release = qj8VarRequireLayoutNode.getNodes$ui_release()) != null && nodes$ui_release.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8)) && uq.isVisible(uee.SemanticsNode(qj8VarRequireLayoutNode, false)) && this.a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(qj8VarRequireLayoutNode) == null) {
            return semanticsNodeIdToAccessibilityVirtualNodeId(qj8VarRequireLayoutNode.getSemanticsId());
        }
        return Integer.MIN_VALUE;
    }

    public final boolean isEnabled$ui_release() {
        return this.e || (this.d.isEnabled() && !this.i.isEmpty());
    }

    public final void onLayoutChange$ui_release(@dza qj8 qj8Var) {
        this.w = true;
        if (isEnabled$ui_release()) {
            notifySubtreeAccessibilityStateChangedIfNeeded(qj8Var);
        }
    }

    public final void onSemanticsChange$ui_release() {
        this.w = true;
        if (!isEnabled$ui_release() || this.H) {
            return;
        }
        this.H = true;
        this.j.post(this.I);
    }

    public final void setAccessibilityForceEnabledForTesting$ui_release(boolean z) {
        this.e = z;
        this.w = true;
    }

    public final void setHoveredVirtualViewId$ui_release(int i2) {
        this.b = i2;
    }

    public final void setIdToAfterMap$ui_release(@dza poa poaVar) {
        this.B = poaVar;
    }

    public final void setIdToBeforeMap$ui_release(@dza poa poaVar) {
        this.A = poaVar;
    }

    public final void setOnSendAccessibilityEvent$ui_release(@dza gm6<? super AccessibilityEvent, Boolean> gm6Var) {
        this.c = gm6Var;
    }

    public final void setSendRecurringAccessibilityEventsIntervalMillis$ui_release(long j2) {
        this.f = j2;
    }
}
