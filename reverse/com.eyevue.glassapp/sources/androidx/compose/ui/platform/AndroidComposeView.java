package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import defpackage.ah8;
import defpackage.ajd;
import defpackage.an6;
import defpackage.aph;
import defpackage.asf;
import defpackage.bff;
import defpackage.bg8;
import defpackage.bgh;
import defpackage.bkd;
import defpackage.cja;
import defpackage.cp1;
import defpackage.cz3;
import defpackage.d47;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dr;
import defpackage.dw;
import defpackage.dza;
import defpackage.egh;
import defpackage.elc;
import defpackage.eo6;
import defpackage.eq;
import defpackage.er;
import defpackage.eua;
import defpackage.ex3;
import defpackage.ex6;
import defpackage.ez3;
import defpackage.fc6;
import defpackage.ffe;
import defpackage.fr;
import defpackage.ftb;
import defpackage.g6;
import defpackage.g8f;
import defpackage.gjh;
import defpackage.gm6;
import defpackage.gr;
import defpackage.gtb;
import defpackage.gu7;
import defpackage.gx6;
import defpackage.gy9;
import defpackage.hb6;
import defpackage.hja;
import defpackage.hkc;
import defpackage.hr7;
import defpackage.hu7;
import defpackage.hv2;
import defpackage.i7;
import defpackage.ig4;
import defpackage.inc;
import defpackage.ir7;
import defpackage.itb;
import defpackage.iyg;
import defpackage.j6f;
import defpackage.j7f;
import defpackage.jqa;
import defpackage.jr7;
import defpackage.js8;
import defpackage.ju;
import defpackage.jvc;
import defpackage.jx6;
import defpackage.k1b;
import defpackage.kd8;
import defpackage.kib;
import defpackage.kkc;
import defpackage.ko;
import defpackage.ks4;
import defpackage.ku2;
import defpackage.kug;
import defpackage.lc6;
import defpackage.m3e;
import defpackage.mkh;
import defpackage.ml1;
import defpackage.mr;
import defpackage.nl1;
import defpackage.nq9;
import defpackage.nu2;
import defpackage.nv;
import defpackage.o4g;
import defpackage.o7f;
import defpackage.ocd;
import defpackage.oib;
import defpackage.ome;
import defpackage.oo3;
import defpackage.op7;
import defpackage.opd;
import defpackage.p9f;
import defpackage.pc6;
import defpackage.pk0;
import defpackage.pl1;
import defpackage.po;
import defpackage.pqa;
import defpackage.q4g;
import defpackage.qj8;
import defpackage.qkc;
import defpackage.ql2;
import defpackage.qxa;
import defpackage.qz3;
import defpackage.r13;
import defpackage.rkc;
import defpackage.ro;
import defpackage.scd;
import defpackage.sd8;
import defpackage.sg4;
import defpackage.si3;
import defpackage.sj8;
import defpackage.sk0;
import defpackage.skc;
import defpackage.smd;
import defpackage.t08;
import defpackage.ti8;
import defpackage.tkc;
import defpackage.ts;
import defpackage.tsd;
import defpackage.u1h;
import defpackage.u6g;
import defpackage.u8e;
import defpackage.uee;
import defpackage.upa;
import defpackage.uq3;
import defpackage.ux3;
import defpackage.uy2;
import defpackage.v3f;
import defpackage.vd8;
import defpackage.vfh;
import defpackage.vq;
import defpackage.vsh;
import defpackage.w08;
import defpackage.wd8;
import defpackage.wee;
import defpackage.wgc;
import defpackage.wh4;
import defpackage.wk0;
import defpackage.wkc;
import defpackage.wm6;
import defpackage.wp1;
import defpackage.wsh;
import defpackage.ww3;
import defpackage.xfc;
import defpackage.xq;
import defpackage.xw3;
import defpackage.xy2;
import defpackage.y03;
import defpackage.yga;
import defpackage.yq;
import defpackage.yr;
import defpackage.ysd;
import defpackage.z18;
import defpackage.zs;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 12 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 13 IntOffset.kt\nandroidx/compose/ui/unit/IntOffset\n+ 14 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 15 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 16 DebugUtils.kt\nandroidx/compose/ui/platform/DebugUtilsKt\n+ 17 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2769:1\n1382#1,4:2883\n1382#1,4:2887\n1208#2:2770\n1187#2,2:2771\n1208#2:2821\n1187#2,2:2822\n81#3:2773\n107#3,2:2774\n81#3:2853\n107#3,2:2854\n81#3:2856\n81#3:2857\n107#3,2:2858\n81#3:2860\n107#3,2:2861\n82#4:2776\n292#5:2777\n104#5:2778\n105#5,15:2786\n432#5,6:2801\n442#5,2:2808\n444#5,8:2813\n452#5,9:2824\n461#5,8:2836\n121#5,8:2844\n42#6,7:2779\n66#6,9:2927\n66#6,9:2936\n264#7:2807\n245#8,3:2810\n248#8,3:2833\n1#9:2852\n26#10:2863\n26#10:2864\n26#10:2865\n26#10:2866\n523#11:2867\n728#11,2:2868\n460#11,11:2902\n460#11,11:2914\n26#12,5:2870\n26#12,5:2875\n26#12,3:2880\n30#12:2891\n26#12,5:2947\n57#13,4:2892\n47#14,5:2896\n203#15:2901\n203#15:2913\n20#16,2:2925\n20#16,2:2945\n217#17,6:2952\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView\n*L\n1356#1:2883,4\n1357#1:2887,4\n692#1:2770\n692#1:2771,2\n286#1:2821\n286#1:2822,2\n251#1:2773\n251#1:2774,2\n541#1:2853\n541#1:2854,2\n550#1:2856\n612#1:2857\n612#1:2858,2\n626#1:2860\n626#1:2861,2\n286#1:2776\n286#1:2777\n286#1:2778\n286#1:2786,15\n286#1:2801,6\n286#1:2808,2\n286#1:2813,8\n286#1:2824,9\n286#1:2836,8\n286#1:2844,8\n286#1:2779,7\n1712#1:2927,9\n1729#1:2936,9\n286#1:2807\n286#1:2810,3\n286#1:2833,3\n802#1:2863\n803#1:2864\n804#1:2865\n805#1:2866\n1015#1:2867\n1028#1:2868,2\n1646#1:2902,11\n1654#1:2914,11\n1271#1:2870,5\n1284#1:2875,5\n1352#1:2880,3\n1352#1:2891\n1855#1:2947,5\n1424#1:2892,4\n1562#1:2896,5\n1646#1:2901\n1654#1:2913\n1667#1:2925,2\n1734#1:2945,2\n1989#1:2952,6\n*E\n"})
public final class AndroidComposeView extends ViewGroup implements gtb, androidx.compose.ui.platform.e, inc, uq3 {

    @dza
    public static final a t2 = new a(null);
    public static final int u2 = 8;

    @k1b
    public static Class<?> v2;

    @k1b
    public static Method w2;

    @k1b
    public AndroidViewsHandler A1;

    @k1b
    public DrawChildContainer B1;

    @dza
    public final DragAndDropModifierOnDragListener C;

    @k1b
    public ku2 C1;
    public boolean D1;

    @dza
    public final gy9 E1;

    @dza
    public y03 F;

    @dza
    public final bgh F1;
    public long G1;

    @dza
    public final ig4 H;

    @dza
    public final int[] H1;

    @dza
    public final float[] I1;

    @dza
    public final float[] J1;

    @dza
    public final float[] K1;

    @dza
    public final wsh L;
    public long L1;

    @dza
    public final androidx.compose.ui.e M;
    public boolean M1;

    @dza
    public final androidx.compose.ui.e N;
    public long N1;
    public boolean O1;

    @dza
    public final jqa P1;

    @dza
    public final wp1 Q;

    @dza
    public final bff Q1;

    @k1b
    public gm6<? super b, u1h> R1;

    @dza
    public final ViewTreeObserver.OnGlobalLayoutListener S1;

    @dza
    public final ViewTreeObserver.OnScrollChangedListener T1;

    @dza
    public final ViewTreeObserver.OnTouchModeChangeListener U1;

    @dza
    public final q4g V1;

    @dza
    public final o4g W1;

    @dza
    public final AtomicReference<ome.a<Object>> X1;

    @dza
    public final g8f Y1;

    @dza
    public final fc6.b Z1;
    public long a;

    @dza
    public final jqa a2;
    public boolean b;
    public int b2;

    @dza
    public final sj8 c;

    @dza
    public final jqa c2;

    @dza
    public final jqa d;

    @dza
    public final d47 d2;

    @dza
    public final ks4 e;

    @dza
    public final jr7 e2;

    @dza
    public final EmptySemanticsElement f;

    @dza
    public final yga f2;

    @dza
    public final qj8 g1;

    @dza
    public final u6g g2;

    @dza
    public final tsd h1;

    @k1b
    public MotionEvent h2;

    @dza
    public final wee i1;
    public long i2;

    @dza
    public final androidx.compose.ui.platform.b j1;

    @dza
    public final aph<ftb> j2;

    @dza
    public mr k1;

    @dza
    public final pqa<dm6<u1h>> k2;

    @dza
    public final ko l1;

    @dza
    public final u l2;

    @dza
    public final hb6 m;

    @dza
    public final ex6 m1;

    @dza
    public final Runnable m2;

    @dza
    public final wk0 n1;
    public boolean n2;

    @dza
    public final List<ftb> o1;

    @dza
    public final dm6<u1h> o2;

    @k1b
    public List<ftb> p1;

    @dza
    public final ml1 p2;
    public boolean q1;
    public boolean q2;
    public boolean r1;

    @k1b
    public final u8e r2;

    @dza
    public final cja s1;

    @dza
    public final kkc s2;

    @dza
    public final skc t1;

    @dza
    public gm6<? super Configuration, u1h> u1;

    @k1b
    public final po v1;
    public boolean w1;

    @dza
    public final eq x1;

    @dza
    public final itb y1;
    public boolean z1;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getIsShowingLayoutBounds() {
            try {
                if (AndroidComposeView.v2 == null) {
                    AndroidComposeView.v2 = Class.forName("android.os.SystemProperties");
                    Class cls = AndroidComposeView.v2;
                    AndroidComposeView.w2 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.w2;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        private a() {
        }
    }

    @ddf(parameters = 0)
    public static final class b {
        public static final int c = 8;

        @dza
        public final js8 a;

        @dza
        public final m3e b;

        public b(@dza js8 js8Var, @dza m3e m3eVar) {
            this.a = js8Var;
            this.b = m3eVar;
        }

        @dza
        public final js8 getLifecycleOwner() {
            return this.a;
        }

        @dza
        public final m3e getSavedStateRegistryOwner() {
            return this.b;
        }
    }

    public static final class c extends ah8 implements gm6<hr7, Boolean> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(hr7 hr7Var) {
            return m720invokeiuPiT84(hr7Var.m2227unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-iuPiT84, reason: not valid java name */
        public final Boolean m720invokeiuPiT84(int i) {
            boolean zRequestFocusFromTouch;
            hr7.a aVar = hr7.b;
            if (hr7.m2224equalsimpl0(i, aVar.m2229getTouchaOaMEAU())) {
                zRequestFocusFromTouch = AndroidComposeView.this.isInTouchMode();
            } else if (hr7.m2224equalsimpl0(i, aVar.m2228getKeyboardaOaMEAU())) {
                zRequestFocusFromTouch = AndroidComposeView.this.isInTouchMode() ? AndroidComposeView.this.requestFocusFromTouch() : true;
            } else {
                zRequestFocusFromTouch = false;
            }
            return Boolean.valueOf(zRequestFocusFromTouch);
        }
    }

    public static final class d extends g6 {
        public final /* synthetic */ qj8 b;
        public final /* synthetic */ AndroidComposeView c;

        @p9f({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$addAndroidView$1$onInitializeAccessibilityNodeInfo$parentId$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,2769:1\n80#2:2770\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$addAndroidView$1$onInitializeAccessibilityNodeInfo$parentId$1\n*L\n1156#1:2770\n*E\n"})
        public static final class a extends ah8 implements gm6<qj8, Boolean> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza qj8 qj8Var) {
                return Boolean.valueOf(qj8Var.getNodes$ui_release().m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8)));
            }
        }

        public d(qj8 qj8Var, AndroidComposeView androidComposeView) {
            this.b = qj8Var;
            this.c = androidComposeView;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003e  */
        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(@dza View view, @dza i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            if (AndroidComposeView.this.j1.isEnabled$ui_release()) {
                i7Var.setVisibleToUser(false);
            }
            qj8 qj8VarFindClosestParentNode = uee.findClosestParentNode(this.b, a.a);
            Integer numValueOf = qj8VarFindClosestParentNode != null ? Integer.valueOf(qj8VarFindClosestParentNode.getSemanticsId()) : null;
            if (numValueOf != null) {
                if (numValueOf.intValue() == AndroidComposeView.this.getSemanticsOwner().getUnmergedRootSemanticsNode().getId()) {
                    numValueOf = -1;
                }
            } else {
                numValueOf = -1;
            }
            i7Var.setParent(this.c, numValueOf.intValue());
            int semanticsId = this.b.getSemanticsId();
            int orDefault = AndroidComposeView.this.j1.getIdToBeforeMap$ui_release().getOrDefault(semanticsId, -1);
            if (orDefault != -1) {
                View viewSemanticsIdToView = ffe.semanticsIdToView(AndroidComposeView.this.getAndroidViewsHandler$ui_release(), orDefault);
                if (viewSemanticsIdToView != null) {
                    i7Var.setTraversalBefore(viewSemanticsIdToView);
                } else {
                    i7Var.setTraversalBefore(this.c, orDefault);
                }
                AndroidComposeView.this.addExtraDataToAccessibilityNodeInfoHelper(semanticsId, i7Var.unwrap(), AndroidComposeView.this.j1.getExtraDataTestTraversalBeforeVal$ui_release());
            }
            int orDefault2 = AndroidComposeView.this.j1.getIdToAfterMap$ui_release().getOrDefault(semanticsId, -1);
            if (orDefault2 != -1) {
                View viewSemanticsIdToView2 = ffe.semanticsIdToView(AndroidComposeView.this.getAndroidViewsHandler$ui_release(), orDefault2);
                if (viewSemanticsIdToView2 != null) {
                    i7Var.setTraversalAfter(viewSemanticsIdToView2);
                } else {
                    i7Var.setTraversalAfter(this.c, orDefault2);
                }
                AndroidComposeView.this.addExtraDataToAccessibilityNodeInfoHelper(semanticsId, i7Var.unwrap(), AndroidComposeView.this.j1.getExtraDataTestTraversalAfterVal$ui_release());
            }
        }
    }

    public static final class e extends ah8 implements gm6<Configuration, u1h> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Configuration configuration) {
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Configuration configuration) {
            invoke2(configuration);
            return u1h.a;
        }
    }

    public /* synthetic */ class f extends eo6 implements dm6<hv2> {
        public f(Object obj) {
            super(0, obj, gr.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final hv2 invoke() {
            return gr.getContentCaptureSessionCompat((View) this.receiver);
        }
    }

    public static final class g extends ah8 implements dm6<Boolean> {
        public final /* synthetic */ KeyEvent b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(KeyEvent keyEvent) {
            super(0);
            this.b = keyEvent;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(this.b));
        }
    }

    public /* synthetic */ class h extends eo6 implements an6<sg4, v3f, gm6<? super wh4, ? extends u1h>, Boolean> {
        public h(Object obj) {
            super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Boolean invoke(sg4 sg4Var, v3f v3fVar, gm6<? super wh4, ? extends u1h> gm6Var) {
            return m721invoke12SF9DM(sg4Var, v3fVar.m4823unboximpl(), gm6Var);
        }

        @dza
        /* JADX INFO: renamed from: invoke-12SF9DM, reason: not valid java name */
        public final Boolean m721invoke12SF9DM(@dza sg4 sg4Var, long j, @dza gm6<? super wh4, u1h> gm6Var) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).m711startDrag12SF9DM(sg4Var, j, gm6Var));
        }
    }

    public /* synthetic */ class i extends eo6 implements gm6<dm6<? extends u1h>, u1h> {
        public i(Object obj) {
            super(1, obj, AndroidComposeView.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dm6<? extends u1h> dm6Var) {
            invoke2((dm6<u1h>) dm6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dm6<u1h> dm6Var) {
            ((AndroidComposeView) this.receiver).registerOnEndApplyChangesListener(dm6Var);
        }
    }

    public /* synthetic */ class j extends eo6 implements wm6<androidx.compose.ui.focus.c, ocd, Boolean> {
        public j(Object obj) {
            super(2, obj, AndroidComposeView.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0);
        }

        @Override // defpackage.wm6
        @dza
        /* JADX INFO: renamed from: invoke-7o62pno, reason: not valid java name and merged with bridge method [inline-methods] */
        public final Boolean invoke(@k1b androidx.compose.ui.focus.c cVar, @k1b ocd ocdVar) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).m708onRequestFocusForOwner7o62pno(cVar, ocdVar));
        }
    }

    public /* synthetic */ class k extends eo6 implements gm6<androidx.compose.ui.focus.c, Boolean> {
        public k(Object obj) {
            super(1, obj, AndroidComposeView.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.focus.c cVar) {
            return m723invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final Boolean m723invoke3ESFkO8(int i) {
            return Boolean.valueOf(((AndroidComposeView) this.receiver).m707onMoveFocusInChildren3ESFkO8(i));
        }
    }

    public /* synthetic */ class l extends eo6 implements dm6<u1h> {
        public l(Object obj) {
            super(0, obj, AndroidComposeView.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((AndroidComposeView) this.receiver).onClearFocusForOwner();
        }
    }

    public /* synthetic */ class m extends eo6 implements dm6<ocd> {
        public m(Object obj) {
            super(0, obj, AndroidComposeView.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0);
        }

        @Override // defpackage.dm6
        @k1b
        public final ocd invoke() {
            return ((AndroidComposeView) this.receiver).onFetchFocusRect();
        }
    }

    public static final class o extends ah8 implements gm6<FocusTargetNode, Boolean> {
        public static final o a = new o();

        public o() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza FocusTargetNode focusTargetNode) {
            return Boolean.TRUE;
        }
    }

    @p9f({"SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$keyInputModifier$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2769:1\n1#2:2770\n*E\n"})
    public static final class p extends ah8 implements gm6<sd8, Boolean> {

        public static final class a extends ah8 implements gm6<FocusTargetNode, Boolean> {
            public final /* synthetic */ androidx.compose.ui.focus.c a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(androidx.compose.ui.focus.c cVar) {
                super(1);
                this.a = cVar;
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza FocusTargetNode focusTargetNode) {
                Boolean boolM515requestFocusMxy_nc0 = androidx.compose.ui.focus.q.m515requestFocusMxy_nc0(focusTargetNode, this.a.m492unboximpl());
                return Boolean.valueOf(boolM515requestFocusMxy_nc0 != null ? boolM515requestFocusMxy_nc0.booleanValue() : true);
            }
        }

        public static final class b extends ah8 implements gm6<FocusTargetNode, Boolean> {
            public final /* synthetic */ androidx.compose.ui.focus.c a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(androidx.compose.ui.focus.c cVar) {
                super(1);
                this.a = cVar;
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza FocusTargetNode focusTargetNode) {
                Boolean boolM515requestFocusMxy_nc0 = androidx.compose.ui.focus.q.m515requestFocusMxy_nc0(focusTargetNode, this.a.m492unboximpl());
                return Boolean.valueOf(boolM515requestFocusMxy_nc0 != null ? boolM515requestFocusMxy_nc0.booleanValue() : true);
            }
        }

        public p() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(sd8 sd8Var) {
            return m724invokeZmokQxo(sd8Var.m4330unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m724invokeZmokQxo(@dza KeyEvent keyEvent) {
            androidx.compose.ui.focus.c cVarMo714getFocusDirectionP8AzH3I = AndroidComposeView.this.mo714getFocusDirectionP8AzH3I(keyEvent);
            if (cVarMo714getFocusDirectionP8AzH3I == null || !vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY())) {
                return Boolean.FALSE;
            }
            ocd ocdVarOnFetchFocusRect = AndroidComposeView.this.onFetchFocusRect();
            Boolean boolMo479focusSearchULY8qGw = AndroidComposeView.this.getFocusOwner().mo479focusSearchULY8qGw(cVarMo714getFocusDirectionP8AzH3I.m492unboximpl(), ocdVarOnFetchFocusRect, new b(cVarMo714getFocusDirectionP8AzH3I));
            if (boolMo479focusSearchULY8qGw != null ? boolMo479focusSearchULY8qGw.booleanValue() : true) {
                return Boolean.TRUE;
            }
            if (!androidx.compose.ui.focus.h.m504is1dFocusSearch3ESFkO8(cVarMo714getFocusDirectionP8AzH3I.m492unboximpl())) {
                return Boolean.FALSE;
            }
            Integer numM503toAndroidFocusDirection3ESFkO8 = androidx.compose.ui.focus.f.m503toAndroidFocusDirection3ESFkO8(cVarMo714getFocusDirectionP8AzH3I.m492unboximpl());
            if (numM503toAndroidFocusDirection3ESFkO8 == null) {
                throw new IllegalStateException("Invalid focus direction");
            }
            int iIntValue = numM503toAndroidFocusDirection3ESFkO8.intValue();
            Rect androidRect = ocdVarOnFetchFocusRect != null ? scd.toAndroidRect(ocdVarOnFetchFocusRect) : null;
            if (androidRect == null) {
                throw new IllegalStateException("Invalid rect");
            }
            View viewFindNextNonChildView = AndroidComposeView.this.findNextNonChildView(iIntValue);
            if (t08.areEqual(viewFindNextNonChildView, AndroidComposeView.this)) {
                viewFindNextNonChildView = null;
            }
            if ((viewFindNextNonChildView == null || !androidx.compose.ui.focus.f.requestInteropFocus(viewFindNextNonChildView, Integer.valueOf(iIntValue), androidRect)) && AndroidComposeView.this.getFocusOwner().mo476clearFocusI7lrPNg(false, true, false, cVarMo714getFocusDirectionP8AzH3I.m492unboximpl())) {
                Boolean boolMo479focusSearchULY8qGw2 = AndroidComposeView.this.getFocusOwner().mo479focusSearchULY8qGw(cVarMo714getFocusDirectionP8AzH3I.m492unboximpl(), null, new a(cVarMo714getFocusDirectionP8AzH3I));
                return Boolean.valueOf(boolMo479focusSearchULY8qGw2 != null ? boolMo479focusSearchULY8qGw2.booleanValue() : true);
            }
            return Boolean.TRUE;
        }
    }

    public static final class q implements kkc {

        @dza
        public hkc a = hkc.a.getDefault();

        public q() {
        }

        @Override // defpackage.kkc
        @dza
        public hkc getIcon() {
            return this.a;
        }

        @Override // defpackage.kkc
        public void setIcon(@k1b hkc hkcVar) {
            if (hkcVar == null) {
                hkcVar = hkc.a.getDefault();
            }
            this.a = hkcVar;
            er.a.setPointerIcon(AndroidComposeView.this, hkcVar);
        }
    }

    public static final class r extends ah8 implements dm6<u1h> {
        public final /* synthetic */ AndroidViewHolder b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(AndroidViewHolder androidViewHolder) {
            super(0);
            this.b = androidViewHolder;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AndroidComposeView.this.getAndroidViewsHandler$ui_release().removeViewInLayout(this.b);
            HashMap<qj8, AndroidViewHolder> layoutNodeToHolder = AndroidComposeView.this.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder();
            kug.asMutableMap(layoutNodeToHolder).remove(AndroidComposeView.this.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(this.b));
            this.b.setImportantForAccessibility(0);
        }
    }

    public static final class s extends ah8 implements gm6<FocusTargetNode, Boolean> {
        public final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i) {
            super(1);
            this.a = i;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza FocusTargetNode focusTargetNode) {
            Boolean boolM515requestFocusMxy_nc0 = androidx.compose.ui.focus.q.m515requestFocusMxy_nc0(focusTargetNode, this.a);
            return Boolean.valueOf(boolM515requestFocusMxy_nc0 != null ? boolM515requestFocusMxy_nc0.booleanValue() : false);
        }
    }

    public static final class t extends ah8 implements dm6<u1h> {
        public t() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MotionEvent motionEvent = AndroidComposeView.this.h2;
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 7 || actionMasked == 9) {
                    AndroidComposeView.this.i2 = SystemClock.uptimeMillis();
                    AndroidComposeView androidComposeView = AndroidComposeView.this;
                    androidComposeView.post(androidComposeView.l2);
                }
            }
        }
    }

    public static final class u implements Runnable {
        public u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidComposeView.this.removeCallbacks(this);
            MotionEvent motionEvent = AndroidComposeView.this.h2;
            if (motionEvent != null) {
                boolean z = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i = 2;
                }
                AndroidComposeView androidComposeView = AndroidComposeView.this;
                androidComposeView.sendSimulatedEvent(motionEvent, i, androidComposeView.i2, false);
            }
        }
    }

    public static final class v extends ah8 implements gm6<ysd, Boolean> {
        public static final v a = new v();

        public v() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza ysd ysdVar) {
            return Boolean.FALSE;
        }
    }

    public static final class w extends ah8 implements gm6<dm6<? extends u1h>, u1h> {
        public w() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dm6<? extends u1h> dm6Var) {
            invoke2((dm6<u1h>) dm6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza final dm6<u1h> dm6Var) {
            Handler handler = AndroidComposeView.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                dm6Var.invoke();
                return;
            }
            Handler handler2 = AndroidComposeView.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: pq
                    @Override // java.lang.Runnable
                    public final void run() {
                        dm6Var.invoke();
                    }
                });
            }
        }
    }

    @si3(c = "androidx.compose.ui.platform.AndroidComposeView", f = "AndroidComposeView.android.kt", i = {}, l = {592}, m = "textInputSession", n = {}, s = {})
    public static final class x extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public x(uy2<? super x> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return AndroidComposeView.this.textInputSession(null, this);
        }
    }

    public static final class y extends ah8 implements gm6<r13, ju> {
        public y() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final ju invoke(@dza r13 r13Var) {
            AndroidComposeView androidComposeView = AndroidComposeView.this;
            return new ju(androidComposeView, androidComposeView.getTextInputService(), r13Var);
        }
    }

    public static final class z extends ah8 implements dm6<b> {
        public z() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final b invoke() {
            return AndroidComposeView.this.get_viewTreeOwners();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidComposeView(@dza Context context, @dza y03 y03Var) {
        super(context);
        kib.a aVar = kib.b;
        this.a = aVar.m2914getUnspecifiedF1C5BW0();
        this.b = true;
        Object[] objArr = 0;
        this.c = new sj8(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        this.d = j7f.mutableStateOf(yr.Density(context), j7f.referentialEqualityPolicy());
        ks4 ks4Var = new ks4();
        this.e = ks4Var;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(ks4Var);
        this.f = emptySemanticsElement;
        this.m = new FocusOwnerImpl(new i(this), new j(this), new k(this), new l(this), new m(this), new upa(this) { // from class: androidx.compose.ui.platform.AndroidComposeView.n
            @Override // defpackage.upa, defpackage.qc8
            @k1b
            public Object get() {
                return ((AndroidComposeView) this.receiver).getLayoutDirection();
            }

            @Override // defpackage.upa, defpackage.kc8
            public void set(@k1b Object obj) {
                ((AndroidComposeView) this.receiver).setLayoutDirection((ti8) obj);
            }
        });
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener = new DragAndDropModifierOnDragListener(new h(this));
        this.C = dragAndDropModifierOnDragListener;
        this.F = y03Var;
        this.H = dragAndDropModifierOnDragListener;
        this.L = new wsh();
        androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.m0;
        androidx.compose.ui.e eVarOnKeyEvent = androidx.compose.ui.input.key.a.onKeyEvent(aVar2, new p());
        this.M = eVarOnKeyEvent;
        androidx.compose.ui.e eVarOnRotaryScrollEvent = androidx.compose.ui.input.rotary.a.onRotaryScrollEvent(aVar2, v.a);
        this.N = eVarOnRotaryScrollEvent;
        this.Q = new wp1();
        qj8 qj8Var = new qj8(false, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        qj8Var.setMeasurePolicy(androidx.compose.ui.layout.v.c);
        qj8Var.setDensity(getDensity());
        qj8Var.setModifier(aVar2.then(emptySemanticsElement).then(eVarOnRotaryScrollEvent).then(eVarOnKeyEvent).then(getFocusOwner().getModifier()).then(dragAndDropModifierOnDragListener.getModifier()));
        this.g1 = qj8Var;
        this.h1 = this;
        this.i1 = new wee(getRoot(), ks4Var);
        androidx.compose.ui.platform.b bVar = new androidx.compose.ui.platform.b(this);
        this.j1 = bVar;
        this.k1 = new mr(this, new f(this));
        this.l1 = new ko(context);
        this.m1 = zs.GraphicsContext(this);
        this.n1 = new wk0();
        this.o1 = new ArrayList();
        this.s1 = new cja();
        this.t1 = new skc(getRoot());
        this.u1 = e.a;
        this.v1 = autofillSupported() ? new po(this, getAutofillTree()) : null;
        this.x1 = new eq(context);
        this.y1 = new itb(new w());
        this.E1 = new gy9(getRoot());
        this.F1 = new dw(ViewConfiguration.get(context));
        this.G1 = hu7.IntOffset(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.H1 = new int[]{0, 0};
        float[] fArrM3439constructorimpl$default = nq9.m3439constructorimpl$default(null, 1, null);
        this.I1 = fArrM3439constructorimpl$default;
        this.J1 = nq9.m3439constructorimpl$default(null, 1, null);
        this.K1 = nq9.m3439constructorimpl$default(null, 1, null);
        this.L1 = -1L;
        this.N1 = aVar.m2913getInfiniteF1C5BW0();
        this.O1 = true;
        this.P1 = o7f.mutableStateOf$default(null, null, 2, null);
        this.Q1 = j7f.derivedStateOf(new z());
        this.S1 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: lq
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.updatePositionCacheAndDispatch();
            }
        };
        this.T1 = new ViewTreeObserver.OnScrollChangedListener() { // from class: mq
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.a.updatePositionCacheAndDispatch();
            }
        };
        this.U1 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: nq
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z2) {
                AndroidComposeView.touchModeChangeListener$lambda$6(this.a, z2);
            }
        };
        q4g q4gVar = new q4g(getView(), this);
        this.V1 = q4gVar;
        this.W1 = new o4g(gr.getPlatformTextInputServiceInterceptor().invoke(q4gVar));
        this.X1 = ome.m3775constructorimpl();
        this.Y1 = new ux3(getTextInputService());
        this.Z1 = new ts(context);
        this.a2 = j7f.mutableStateOf(pc6.createFontFamilyResolver(context), j7f.referentialEqualityPolicy());
        this.b2 = getFontWeightAdjustmentCompat(context.getResources().getConfiguration());
        ti8 layoutDirection = androidx.compose.ui.focus.f.toLayoutDirection(context.getResources().getConfiguration().getLayoutDirection());
        this.c2 = o7f.mutableStateOf$default(layoutDirection == null ? ti8.Ltr : layoutDirection, null, 2, null);
        this.d2 = new xfc(this);
        this.e2 = new jr7(isInTouchMode() ? hr7.b.m2229getTouchaOaMEAU() : hr7.b.m2228getKeyboardaOaMEAU(), new c(), objArr == true ? 1 : 0);
        this.f2 = new yga(this);
        this.g2 = new nv(this);
        this.j2 = new aph<>();
        this.k2 = new pqa<>(new dm6[16], 0);
        this.l2 = new u();
        this.m2 = new Runnable() { // from class: oq
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.sendHoverExitEvent$lambda$8(this.a);
            }
        };
        this.o2 = new t();
        int i2 = Build.VERSION.SDK_INT;
        this.p2 = i2 < 29 ? new nl1(fArrM3439constructorimpl$default, null) : new pl1();
        addOnAttachStateChangeListener(this.k1);
        setWillNotDraw(false);
        setFocusable(true);
        fr.a.focusable(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        vfh.setAccessibilityDelegate(this, bVar);
        gm6<androidx.compose.ui.platform.e, u1h> onViewCreatedCallback = androidx.compose.ui.platform.e.n0.getOnViewCreatedCallback();
        if (onViewCreatedCallback != null) {
            onViewCreatedCallback.invoke(this);
        }
        setOnDragListener(dragAndDropModifierOnDragListener);
        getRoot().attach$ui_release(this);
        if (i2 >= 29) {
            xq.a.disallowForceDark(this);
        }
        this.r2 = i2 >= 31 ? new u8e() : null;
        this.s2 = new q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addExtraDataToAccessibilityNodeInfoHelper(int i2, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int orDefault;
        if (t08.areEqual(str, this.j1.getExtraDataTestTraversalBeforeVal$ui_release())) {
            int orDefault2 = this.j1.getIdToBeforeMap$ui_release().getOrDefault(i2, -1);
            if (orDefault2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, orDefault2);
                return;
            }
            return;
        }
        if (!t08.areEqual(str, this.j1.getExtraDataTestTraversalAfterVal$ui_release()) || (orDefault = this.j1.getIdToAfterMap$ui_release().getOrDefault(i2, -1)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, orDefault);
    }

    private final boolean autofillSupported() {
        return true;
    }

    private final boolean childSizeCanAffectParentSize(qj8 qj8Var) {
        qj8 parent$ui_release;
        return this.D1 || !((parent$ui_release = qj8Var.getParent$ui_release()) == null || parent$ui_release.getHasFixedInnerContentConstraints$ui_release());
    }

    private final void clearChildInvalidObservations(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).onEndApplyChanges();
            } else if (childAt instanceof ViewGroup) {
                clearChildInvalidObservations((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: component1-VKZWuLQ, reason: not valid java name */
    private final int m703component1VKZWuLQ(long j2) {
        return (int) iyg.m2347constructorimpl(j2 >>> 32);
    }

    /* JADX INFO: renamed from: component2-VKZWuLQ, reason: not valid java name */
    private final int m704component2VKZWuLQ(long j2) {
        return (int) iyg.m2347constructorimpl(j2 & 4294967295L);
    }

    /* JADX INFO: renamed from: convertMeasureSpec-I7RO_PI, reason: not valid java name */
    private final long m705convertMeasureSpecI7RO_PI(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            return m709packZIaKswc(0, size);
        }
        if (mode == 0) {
            return m709packZIaKswc(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return m709packZIaKswc(size, size);
        }
        throw new IllegalStateException();
    }

    private final void dispatchPendingInteropLayoutCallbacks() {
        if (this.r1) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.r1 = false;
        }
    }

    public static /* synthetic */ void e(AndroidComposeView androidComposeView, qj8 qj8Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            qj8Var = null;
        }
        androidComposeView.scheduleMeasureAndLayout(qj8Var);
    }

    public static /* synthetic */ void f(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i2, long j2, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z2 = true;
        }
        androidComposeView.sendSimulatedEvent(motionEvent, i2, j2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View findNextNonChildView(int i2) {
        View viewFindNextFocus = this;
        while (viewFindNextFocus != null) {
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            t08.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindNextFocus, i2);
            if (viewFindNextFocus != null && !gr.containsDescendant(this, viewFindNextFocus)) {
                return viewFindNextFocus;
            }
        }
        return null;
    }

    private final View findViewByAccessibilityIdRootedAtCurrentView(int i2, View view) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (t08.areEqual(declaredMethod.invoke(view, null), Integer.valueOf(i2))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewFindViewByAccessibilityIdRootedAtCurrentView = findViewByAccessibilityIdRootedAtCurrentView(i2, viewGroup.getChildAt(i3));
                    if (viewFindViewByAccessibilityIdRootedAtCurrentView != null) {
                        return viewFindViewByAccessibilityIdRootedAtCurrentView;
                    }
                }
            }
        }
        return null;
    }

    @qz3(message = "fontLoader is deprecated, use fontFamilyResolver", replaceWith = @bkd(expression = "fontFamilyResolver", imports = {}))
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    private final int getFontWeightAdjustmentCompat(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            return configuration.fontWeightAdjustment;
        }
        return 0;
    }

    @mkh
    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final b get_viewTreeOwners() {
        return (b) this.P1.getValue();
    }

    /* JADX INFO: renamed from: handleMotionEvent-8iAsVTc, reason: not valid java name */
    private final int m706handleMotionEvent8iAsVTc(MotionEvent motionEvent) {
        removeCallbacks(this.l2);
        try {
            recalculateWindowPosition(motionEvent);
            this.M1 = true;
            measureAndLayout(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.h2;
                boolean z2 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null && hasChangedDevices(motionEvent, motionEvent2)) {
                    if (isDevicePressEvent(motionEvent2)) {
                        this.t1.processCancel();
                    } else if (motionEvent2.getActionMasked() != 10 && z2) {
                        f(this, motionEvent2, 10, motionEvent2.getEventTime(), false, 8, null);
                    }
                }
                boolean z3 = motionEvent.getToolType(0) == 3;
                if (!z2 && z3 && actionMasked != 3 && actionMasked != 9 && isInBounds(motionEvent)) {
                    f(this, motionEvent, 9, motionEvent.getEventTime(), false, 8, null);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.h2;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.h2;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    if (motionEvent.getAction() == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            this.s1.endStream(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.h2;
                        float x2 = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.h2;
                        boolean z4 = (x2 == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.h2;
                        boolean z5 = (motionEvent7 != null ? motionEvent7.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z4 || z5) {
                            if (pointerId >= 0) {
                                this.s1.endStream(pointerId);
                            }
                            this.t1.clearPreviouslyHitModifierNodes();
                        }
                    }
                }
                this.h2 = MotionEvent.obtainNoHistory(motionEvent);
                int iM710sendMotionEvent8iAsVTc = m710sendMotionEvent8iAsVTc(motionEvent);
                Trace.endSection();
                this.M1 = false;
                return iM710sendMotionEvent8iAsVTc;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.M1 = false;
            throw th2;
        }
    }

    private final boolean handleRotaryEvent(MotionEvent motionEvent) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f2 = -motionEvent.getAxisValue(26);
        return getFocusOwner().dispatchRotaryEvent(new ysd(f2 * egh.getScaledVerticalScrollFactor(viewConfiguration, getContext()), f2 * egh.getScaledHorizontalScrollFactor(viewConfiguration, getContext()), motionEvent.getEventTime(), motionEvent.getDeviceId()));
    }

    private final boolean hasChangedDevices(MotionEvent motionEvent, MotionEvent motionEvent2) {
        return (motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true;
    }

    private final void invalidateLayers(qj8 qj8Var) {
        qj8Var.invalidateLayers$ui_release();
        pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                invalidateLayers(content[i2]);
                i2++;
            } while (i2 < size);
        }
    }

    private final void invalidateLayoutNodeMeasurement(qj8 qj8Var) {
        int i2 = 0;
        gy9.requestRemeasure$default(this.E1, qj8Var, false, 2, null);
        pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            do {
                invalidateLayoutNodeMeasurement(content[i2]);
                i2++;
            } while (i2 < size);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    private final boolean isBadMotionEvent(MotionEvent motionEvent) {
        boolean z2;
        float x2 = motionEvent.getX();
        if (Float.isInfinite(x2) || Float.isNaN(x2)) {
            z2 = true;
        } else {
            float y2 = motionEvent.getY();
            if (Float.isInfinite(y2) || Float.isNaN(y2)) {
                z2 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z2 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
        }
        if (!z2) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i2 = 1; i2 < pointerCount; i2++) {
                float x3 = motionEvent.getX(i2);
                if (Float.isInfinite(x3) || Float.isNaN(x3)) {
                    z2 = true;
                } else {
                    float y3 = motionEvent.getY(i2);
                    if (Float.isInfinite(y3) || Float.isNaN(y3) || (Build.VERSION.SDK_INT >= 29 && !hja.a.isValidMotionEvent(motionEvent, i2))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    break;
                }
            }
        }
        return z2;
    }

    private final boolean isDevicePressEvent(MotionEvent motionEvent) {
        int actionMasked;
        return motionEvent.getButtonState() != 0 || (actionMasked = motionEvent.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6;
    }

    private final boolean isInBounds(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        return 0.0f <= x2 && x2 <= ((float) getWidth()) && 0.0f <= y2 && y2 <= ((float) getHeight());
    }

    private final boolean isPositionChanged(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.h2) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClearFocusForOwner() {
        if (isFocused() || hasFocus()) {
            super.clearFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ocd onFetchFocusRect() {
        if (isFocused()) {
            return getFocusOwner().getFocusRect();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return androidx.compose.ui.focus.f.calculateBoundingRect(viewFindFocus);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onMoveFocusInChildren-3ESFkO8, reason: not valid java name */
    public final boolean m707onMoveFocusInChildren3ESFkO8(int i2) {
        androidx.compose.ui.focus.c.a aVar = androidx.compose.ui.focus.c.b;
        if (androidx.compose.ui.focus.c.m489equalsimpl0(i2, aVar.m496getEnterdhqQ8s()) || androidx.compose.ui.focus.c.m489equalsimpl0(i2, aVar.m497getExitdhqQ8s())) {
            return false;
        }
        Integer numM503toAndroidFocusDirection3ESFkO8 = androidx.compose.ui.focus.f.m503toAndroidFocusDirection3ESFkO8(i2);
        if (numM503toAndroidFocusDirection3ESFkO8 == null) {
            throw new IllegalStateException("Invalid focus direction");
        }
        int iIntValue = numM503toAndroidFocusDirection3ESFkO8.intValue();
        ocd ocdVarOnFetchFocusRect = onFetchFocusRect();
        Rect androidRect = ocdVarOnFetchFocusRect != null ? scd.toAndroidRect(ocdVarOnFetchFocusRect) : null;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = androidRect == null ? focusFinder.findNextFocus(this, findFocus(), iIntValue) : focusFinder.findNextFocusFromRect(this, androidRect, iIntValue);
        if (viewFindNextFocus != null) {
            return androidx.compose.ui.focus.f.requestInteropFocus(viewFindNextFocus, Integer.valueOf(iIntValue), androidRect);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onRequestFocusForOwner-7o62pno, reason: not valid java name */
    public final boolean m708onRequestFocusForOwner7o62pno(androidx.compose.ui.focus.c cVar, ocd ocdVar) {
        Integer numM503toAndroidFocusDirection3ESFkO8;
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus((cVar == null || (numM503toAndroidFocusDirection3ESFkO8 = androidx.compose.ui.focus.f.m503toAndroidFocusDirection3ESFkO8(cVar.m492unboximpl())) == null) ? 130 : numM503toAndroidFocusDirection3ESFkO8.intValue(), ocdVar != null ? scd.toAndroidRect(ocdVar) : null);
    }

    /* JADX INFO: renamed from: pack-ZIaKswc, reason: not valid java name */
    private final long m709packZIaKswc(int i2, int i3) {
        return iyg.m2347constructorimpl(iyg.m2347constructorimpl(i3) | iyg.m2347constructorimpl(iyg.m2347constructorimpl(i2) << 32));
    }

    private final void recalculateWindowPosition() {
        if (this.M1) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.L1) {
            this.L1 = jCurrentAnimationTimeMillis;
            recalculateWindowViewTransforms();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.H1);
            int[] iArr = this.H1;
            float f2 = iArr[0];
            float f3 = iArr[1];
            view.getLocationInWindow(iArr);
            int[] iArr2 = this.H1;
            this.N1 = oib.Offset(f2 - iArr2[0], f3 - iArr2[1]);
        }
    }

    private final void recalculateWindowViewTransforms() {
        this.p2.mo3292calculateMatrixToWindowEL8BTi8(this, this.J1);
        z18.m5570invertToJiSxe2E(this.J1, this.K1);
    }

    private final void scheduleMeasureAndLayout(qj8 qj8Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (qj8Var != null) {
            while (qj8Var != null && qj8Var.getMeasuredByParent$ui_release() == qj8.g.InMeasureBlock && childSizeCanAffectParentSize(qj8Var)) {
                qj8Var = qj8Var.getParent$ui_release();
            }
            if (qj8Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendHoverExitEvent$lambda$8(AndroidComposeView androidComposeView) {
        androidComposeView.n2 = false;
        MotionEvent motionEvent = androidComposeView.h2;
        t08.checkNotNull(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
        androidComposeView.m710sendMotionEvent8iAsVTc(motionEvent);
    }

    /* JADX INFO: renamed from: sendMotionEvent-8iAsVTc, reason: not valid java name */
    private final int m710sendMotionEvent8iAsVTc(MotionEvent motionEvent) {
        rkc rkcVar;
        if (this.q2) {
            this.q2 = false;
            this.L.m5144setKeyboardModifiers5xRPYO0(elc.m1699constructorimpl(motionEvent.getMetaState()));
        }
        qkc qkcVarConvertToPointerInputEvent$ui_release = this.s1.convertToPointerInputEvent$ui_release(motionEvent, this);
        if (qkcVarConvertToPointerInputEvent$ui_release == null) {
            this.t1.processCancel();
            return tkc.ProcessResult(false, false);
        }
        List<rkc> pointers = qkcVarConvertToPointerInputEvent$ui_release.getPointers();
        int size = pointers.size() - 1;
        if (size < 0) {
            rkcVar = null;
            break;
        }
        while (true) {
            int i2 = size - 1;
            rkcVar = pointers.get(size);
            if (rkcVar.getDown()) {
                break;
            }
            if (i2 < 0) {
                rkcVar = null;
                break;
            }
            size = i2;
        }
        rkc rkcVar2 = rkcVar;
        if (rkcVar2 != null) {
            this.a = rkcVar2.m4168getPositionF1C5BW0();
        }
        int iM4392processBIzXfog = this.t1.m4392processBIzXfog(qkcVarConvertToPointerInputEvent$ui_release, this, isInBounds(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || jvc.m2497getDispatchedToAPointerInputModifierimpl(iM4392processBIzXfog)) {
            return iM4392processBIzXfog;
        }
        this.s1.endStream(motionEvent.getPointerId(motionEvent.getActionIndex()));
        return iM4392processBIzXfog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendSimulatedEvent(MotionEvent motionEvent, int i2, long j2, boolean z2) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i2 != 9 && i2 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((actionIndex < 0 || i5 < actionIndex) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            long jMo716localToScreenMKHz9U = mo716localToScreenMKHz9U(oib.Offset(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = kib.m2899getXimpl(jMo716localToScreenMKHz9U);
            pointerCoords.y = kib.m2900getYimpl(jMo716localToScreenMKHz9U);
            i5++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j2 : motionEvent.getDownTime(), j2, i2, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z2 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        qkc qkcVarConvertToPointerInputEvent$ui_release = this.s1.convertToPointerInputEvent$ui_release(motionEventObtain, this);
        t08.checkNotNull(qkcVarConvertToPointerInputEvent$ui_release);
        this.t1.m4392processBIzXfog(qkcVarConvertToPointerInputEvent$ui_release, this, true);
        motionEventObtain.recycle();
    }

    private void setDensity(cz3 cz3Var) {
        this.d.setValue(cz3Var);
    }

    private void setFontFamilyResolver(lc6.b bVar) {
        this.a2.setValue(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLayoutDirection(ti8 ti8Var) {
        this.c2.setValue(ti8Var);
    }

    private final void set_viewTreeOwners(b bVar) {
        this.P1.setValue(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: startDrag-12SF9DM, reason: not valid java name */
    public final boolean m711startDrag12SF9DM(sg4 sg4Var, long j2, gm6<? super wh4, u1h> gm6Var) {
        Resources resources = getContext().getResources();
        return yq.a.startDragAndDrop(this, sg4Var, new ql2(ez3.Density(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), j2, gm6Var, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void touchModeChangeListener$lambda$6(AndroidComposeView androidComposeView, boolean z2) {
        androidComposeView.e2.m2489setInputModeiuPiT84(z2 ? hr7.b.m2229getTouchaOaMEAU() : hr7.b.m2228getKeyboardaOaMEAU());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePositionCacheAndDispatch() {
        getLocationOnScreen(this.H1);
        long j2 = this.G1;
        int iM2079getXimpl = gu7.m2079getXimpl(j2);
        int iM2080getYimpl = gu7.m2080getYimpl(j2);
        int[] iArr = this.H1;
        boolean z2 = false;
        int i2 = iArr[0];
        if (iM2079getXimpl != i2 || iM2080getYimpl != iArr[1]) {
            this.G1 = hu7.IntOffset(i2, iArr[1]);
            if (iM2079getXimpl != Integer.MAX_VALUE && iM2080getYimpl != Integer.MAX_VALUE) {
                getRoot().getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
                z2 = true;
            }
        }
        this.E1.dispatchOnPositionedCallbacks(z2);
    }

    public final void addAndroidView(@dza AndroidViewHolder androidViewHolder, @dza qj8 qj8Var) {
        getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(androidViewHolder, qj8Var);
        getAndroidViewsHandler$ui_release().addView(androidViewHolder);
        getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(qj8Var, androidViewHolder);
        androidViewHolder.setImportantForAccessibility(1);
        vfh.setAccessibilityDelegate(androidViewHolder, new d(qj8Var, this));
    }

    @Override // android.view.ViewGroup
    public void addView(@k1b View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public void autofill(@dza SparseArray<AutofillValue> sparseArray) {
        po poVar;
        if (!autofillSupported() || (poVar = this.v1) == null) {
            return;
        }
        ro.performAutofill(poVar, sparseArray);
    }

    @k1b
    public final Object boundsUpdatesAccessibilityEventLoop(@dza uy2<? super u1h> uy2Var) {
        Object objBoundsUpdatesEventLoop$ui_release = this.j1.boundsUpdatesEventLoop$ui_release(uy2Var);
        return objBoundsUpdatesEventLoop$ui_release == w08.getCOROUTINE_SUSPENDED() ? objBoundsUpdatesEventLoop$ui_release : u1h.a;
    }

    @k1b
    public final Object boundsUpdatesContentCaptureEventLoop(@dza uy2<? super u1h> uy2Var) {
        Object objBoundsUpdatesEventLoop$ui_release = this.k1.boundsUpdatesEventLoop$ui_release(uy2Var);
        return objBoundsUpdatesEventLoop$ui_release == w08.getCOROUTINE_SUSPENDED() ? objBoundsUpdatesEventLoop$ui_release : u1h.a;
    }

    @Override // defpackage.gtb
    /* JADX INFO: renamed from: calculateLocalPosition-MK-Hz9U, reason: not valid java name */
    public long mo712calculateLocalPositionMKHz9U(long j2) {
        recalculateWindowPosition();
        return nq9.m3445mapMKHz9U(this.K1, j2);
    }

    @Override // defpackage.gtb
    /* JADX INFO: renamed from: calculatePositionInWindow-MK-Hz9U, reason: not valid java name */
    public long mo713calculatePositionInWindowMKHz9U(long j2) {
        recalculateWindowPosition();
        return nq9.m3445mapMKHz9U(this.J1, j2);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        return this.j1.m727canScroll0AR0LA0$ui_release(false, i2, this.a);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i2) {
        return this.j1.m727canScroll0AR0LA0$ui_release(true, i2, this.a);
    }

    @Override // defpackage.gtb
    @dza
    public ftb createLayer(@dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var, @k1b gx6 gx6Var) {
        if (gx6Var != null) {
            return new jx6(gx6Var, null, this, wm6Var, dm6Var);
        }
        ftb ftbVarPop = this.j2.pop();
        if (ftbVarPop != null) {
            ftbVarPop.reuseLayer(wm6Var, dm6Var);
            return ftbVarPop;
        }
        if (isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            return new jx6(getGraphicsContext().createGraphicsLayer(), getGraphicsContext(), this, wm6Var, dm6Var);
        }
        if (isHardwareAccelerated() && this.O1) {
            try {
                return new ajd(this, wm6Var, dm6Var);
            } catch (Throwable unused) {
                this.O1 = false;
            }
        }
        if (this.B1 == null) {
            ViewLayer.c cVar = ViewLayer.h1;
            if (!cVar.getHasRetrievedMethod()) {
                cVar.updateDisplayList(new View(getContext()));
            }
            DrawChildContainer drawChildContainer = cVar.getShouldUseDispatchDraw() ? new DrawChildContainer(getContext()) : new ViewLayerContainer(getContext());
            this.B1 = drawChildContainer;
            addView(drawChildContainer);
        }
        DrawChildContainer drawChildContainer2 = this.B1;
        t08.checkNotNull(drawChildContainer2);
        return new ViewLayer(this, drawChildContainer2, wm6Var, dm6Var);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@dza Canvas canvas) {
        if (!isAttachedToWindow()) {
            invalidateLayers(getRoot());
        }
        gtb.measureAndLayout$default(this, false, 1, null);
        j6f.e.sendApplyNotifications();
        this.q1 = true;
        wp1 wp1Var = this.Q;
        Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
        wp1Var.getAndroidCanvas().setInternalCanvas(canvas);
        getRoot().draw$ui_release(wp1Var.getAndroidCanvas(), null);
        wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
        if (!this.o1.isEmpty()) {
            int size = this.o1.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.o1.get(i2).updateDisplayList();
            }
        }
        if (ViewLayer.h1.getShouldUseDispatchDraw()) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.o1.clear();
        this.q1 = false;
        List<ftb> list = this.p1;
        if (list != null) {
            t08.checkNotNull(list);
            this.o1.addAll(list);
            list.clear();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(@dza MotionEvent motionEvent) {
        if (this.n2) {
            removeCallbacks(this.m2);
            if (motionEvent.getActionMasked() == 8) {
                this.n2 = false;
            } else {
                this.m2.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (isBadMotionEvent(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return motionEvent.isFromSource(4194304) ? handleRotaryEvent(motionEvent) : jvc.m2497getDispatchedToAPointerInputModifierimpl(m706handleMotionEvent8iAsVTc(motionEvent));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(@dza MotionEvent motionEvent) {
        if (this.n2) {
            removeCallbacks(this.m2);
            this.m2.run();
        }
        if (isBadMotionEvent(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        this.j1.dispatchHoverEvent$ui_release(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && isInBounds(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.h2;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.h2 = MotionEvent.obtainNoHistory(motionEvent);
                this.n2 = true;
                postDelayed(this.m2, 8L);
                return false;
            }
        } else if (!isPositionChanged(motionEvent)) {
            return false;
        }
        return jvc.m2497getDispatchedToAPointerInputModifierimpl(m706handleMotionEvent8iAsVTc(motionEvent));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@dza KeyEvent keyEvent) {
        if (!isFocused()) {
            return getFocusOwner().mo478dispatchKeyEventYhN2O0w(sd8.m4325constructorimpl(keyEvent), new g(keyEvent));
        }
        this.L.m5144setKeyboardModifiers5xRPYO0(elc.m1699constructorimpl(keyEvent.getMetaState()));
        return hb6.m2156dispatchKeyEventYhN2O0w$default(getFocusOwner(), sd8.m4325constructorimpl(keyEvent), null, 2, null) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(@dza KeyEvent keyEvent) {
        return (isFocused() && getFocusOwner().mo477dispatchInterceptedSoftKeyboardEventZmokQxo(sd8.m4325constructorimpl(keyEvent))) || super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(@dza ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            vq.a.setClassName(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@dza MotionEvent motionEvent) {
        if (this.n2) {
            removeCallbacks(this.m2);
            MotionEvent motionEvent2 = this.h2;
            t08.checkNotNull(motionEvent2);
            if (motionEvent.getActionMasked() != 0 || hasChangedDevices(motionEvent, motionEvent2)) {
                this.m2.run();
            } else {
                this.n2 = false;
            }
        }
        if (isBadMotionEvent(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !isPositionChanged(motionEvent)) {
            return false;
        }
        int iM706handleMotionEvent8iAsVTc = m706handleMotionEvent8iAsVTc(motionEvent);
        if (jvc.m2496getAnyMovementConsumedimpl(iM706handleMotionEvent8iAsVTc)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return jvc.m2497getDispatchedToAPointerInputModifierimpl(iM706handleMotionEvent8iAsVTc);
    }

    public final void drawAndroidView(@dza AndroidViewHolder androidViewHolder, @dza Canvas canvas) {
        getAndroidViewsHandler$ui_release().drawView(androidViewHolder, canvas);
    }

    @k1b
    public final View findViewByAccessibilityIdTraversal(int i2) throws IllegalAccessException, InvocationTargetException {
        View viewFindViewByAccessibilityIdRootedAtCurrentView = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i2));
                if (objInvoke instanceof View) {
                    viewFindViewByAccessibilityIdRootedAtCurrentView = (View) objInvoke;
                }
            } else {
                viewFindViewByAccessibilityIdRootedAtCurrentView = findViewByAccessibilityIdRootedAtCurrentView(i2, this);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewFindViewByAccessibilityIdRootedAtCurrentView;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @k1b
    public View focusSearch(@k1b View view, int i2) {
        if (view != null) {
            ocd ocdVarCalculateBoundingRect = androidx.compose.ui.focus.f.calculateBoundingRect(view);
            androidx.compose.ui.focus.c focusDirection = androidx.compose.ui.focus.f.toFocusDirection(i2);
            if (t08.areEqual(getFocusOwner().mo479focusSearchULY8qGw(focusDirection != null ? focusDirection.m492unboximpl() : androidx.compose.ui.focus.c.b.m495getDowndhqQ8s(), ocdVarCalculateBoundingRect, o.a), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i2);
    }

    @Override // defpackage.tsd
    public void forceAccessibilityForTesting(boolean z2) {
        this.j1.setAccessibilityForceEnabledForTesting$ui_release(z2);
    }

    @Override // defpackage.gtb
    public void forceMeasureTheSubtree(@dza qj8 qj8Var, boolean z2) {
        this.E1.forceMeasureTheSubtree(qj8Var, z2);
    }

    @dza
    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this.A1 == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this.A1 = androidViewsHandler;
            addView(androidViewsHandler);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this.A1;
        t08.checkNotNull(androidViewsHandler2);
        return androidViewsHandler2;
    }

    @Override // defpackage.gtb
    @k1b
    public pk0 getAutofill() {
        return this.v1;
    }

    @Override // defpackage.gtb
    @dza
    public wk0 getAutofillTree() {
        return this.n1;
    }

    @dza
    public final gm6<Configuration, u1h> getConfigurationChangeObserver() {
        return this.u1;
    }

    @dza
    public final mr getContentCaptureManager$ui_release() {
        return this.k1;
    }

    @Override // defpackage.gtb
    @dza
    public y03 getCoroutineContext() {
        return this.F;
    }

    @Override // defpackage.gtb, defpackage.tsd
    @dza
    public cz3 getDensity() {
        return (cz3) this.d.getValue();
    }

    @Override // defpackage.gtb
    @dza
    public ig4 getDragAndDropManager() {
        return this.H;
    }

    @Override // defpackage.gtb
    @k1b
    /* JADX INFO: renamed from: getFocusDirection-P8AzH3I, reason: not valid java name */
    public androidx.compose.ui.focus.c mo714getFocusDirectionP8AzH3I(@dza KeyEvent keyEvent) {
        long jM5024getKeyZmokQxo = wd8.m5024getKeyZmokQxo(keyEvent);
        kd8.a aVar = kd8.b;
        if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2831getTabEK5gGoQ())) {
            return androidx.compose.ui.focus.c.m486boximpl(wd8.m5030isShiftPressedZmokQxo(keyEvent) ? androidx.compose.ui.focus.c.b.m500getPreviousdhqQ8s() : androidx.compose.ui.focus.c.b.m499getNextdhqQ8s());
        }
        if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2672getDirectionRightEK5gGoQ())) {
            return androidx.compose.ui.focus.c.m486boximpl(androidx.compose.ui.focus.c.b.m501getRightdhqQ8s());
        }
        if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2671getDirectionLeftEK5gGoQ())) {
            return androidx.compose.ui.focus.c.m486boximpl(androidx.compose.ui.focus.c.b.m498getLeftdhqQ8s());
        }
        if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2673getDirectionUpEK5gGoQ()) ? true : kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2784getPageUpEK5gGoQ())) {
            return androidx.compose.ui.focus.c.m486boximpl(androidx.compose.ui.focus.c.b.m502getUpdhqQ8s());
        }
        if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2668getDirectionDownEK5gGoQ()) ? true : kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2783getPageDownEK5gGoQ())) {
            return androidx.compose.ui.focus.c.m486boximpl(androidx.compose.ui.focus.c.b.m495getDowndhqQ8s());
        }
        if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2667getDirectionCenterEK5gGoQ()) ? true : kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2681getEnterEK5gGoQ()) ? true : kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2773getNumPadEnterEK5gGoQ())) {
            return androidx.compose.ui.focus.c.m486boximpl(androidx.compose.ui.focus.c.b.m496getEnterdhqQ8s());
        }
        if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2610getBackEK5gGoQ()) ? true : kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, aVar.m2684getEscapeEK5gGoQ())) {
            return androidx.compose.ui.focus.c.m486boximpl(androidx.compose.ui.focus.c.b.m497getExitdhqQ8s());
        }
        return null;
    }

    @Override // defpackage.gtb
    @dza
    public hb6 getFocusOwner() {
        return this.m;
    }

    @Override // android.view.View
    public void getFocusedRect(@dza Rect rect) {
        u1h u1hVar;
        ocd ocdVarOnFetchFocusRect = onFetchFocusRect();
        if (ocdVarOnFetchFocusRect != null) {
            rect.left = Math.round(ocdVarOnFetchFocusRect.getLeft());
            rect.top = Math.round(ocdVarOnFetchFocusRect.getTop());
            rect.right = Math.round(ocdVarOnFetchFocusRect.getRight());
            rect.bottom = Math.round(ocdVarOnFetchFocusRect.getBottom());
            u1hVar = u1h.a;
        } else {
            u1hVar = null;
        }
        if (u1hVar == null) {
            super.getFocusedRect(rect);
        }
    }

    @Override // defpackage.gtb
    @dza
    public lc6.b getFontFamilyResolver() {
        return (lc6.b) this.a2.getValue();
    }

    @Override // defpackage.gtb
    @dza
    public fc6.b getFontLoader() {
        return this.Z1;
    }

    @Override // defpackage.gtb
    @dza
    public ex6 getGraphicsContext() {
        return this.m1;
    }

    @Override // defpackage.gtb
    @dza
    public d47 getHapticFeedBack() {
        return this.d2;
    }

    @Override // androidx.compose.ui.platform.e
    public boolean getHasPendingMeasureOrLayout() {
        return this.E1.getHasPendingMeasureOrLayout();
    }

    @Override // defpackage.gtb
    @dza
    public ir7 getInputModeManager() {
        return this.e2;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.L1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View, android.view.ViewParent, defpackage.gtb
    @dza
    public ti8 getLayoutDirection() {
        return (ti8) this.c2.getValue();
    }

    @Override // defpackage.gtb
    public long getMeasureIteration() {
        return this.E1.getMeasureIteration();
    }

    @Override // defpackage.gtb
    @dza
    public yga getModifierLocalManager() {
        return this.f2;
    }

    @Override // defpackage.gtb
    @dza
    public androidx.compose.ui.layout.t.a getPlacementScope() {
        return androidx.compose.ui.layout.u.PlacementScope(this);
    }

    @Override // defpackage.gtb
    @dza
    public kkc getPointerIconService() {
        return this.s2;
    }

    @Override // defpackage.gtb
    @dza
    public qj8 getRoot() {
        return this.g1;
    }

    @Override // defpackage.gtb
    @dza
    public tsd getRootForTest() {
        return this.h1;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        u8e u8eVar;
        if (Build.VERSION.SDK_INT < 31 || (u8eVar = this.r2) == null) {
            return false;
        }
        return u8eVar.getScrollCaptureInProgress();
    }

    @Override // defpackage.tsd
    @dza
    public wee getSemanticsOwner() {
        return this.i1;
    }

    @Override // defpackage.gtb
    @dza
    public sj8 getSharedDrawScope() {
        return this.c;
    }

    @Override // defpackage.gtb
    public boolean getShowLayoutBounds() {
        return this.z1;
    }

    @Override // defpackage.gtb
    @dza
    public itb getSnapshotObserver() {
        return this.y1;
    }

    @Override // defpackage.gtb
    @dza
    public g8f getSoftwareKeyboardController() {
        return this.Y1;
    }

    @Override // defpackage.gtb, defpackage.tsd
    @dza
    public o4g getTextInputService() {
        return this.W1;
    }

    @Override // defpackage.gtb
    @dza
    public u6g getTextToolbar() {
        return this.g2;
    }

    @Override // androidx.compose.ui.platform.e
    @dza
    public View getView() {
        return this;
    }

    @Override // defpackage.gtb
    @dza
    public bgh getViewConfiguration() {
        return this.F1;
    }

    @k1b
    public final b getViewTreeOwners() {
        return (b) this.Q1.getValue();
    }

    @Override // defpackage.gtb
    @dza
    public vsh getWindowInfo() {
        return this.L;
    }

    @Override // androidx.compose.ui.platform.e
    public void invalidateDescendants() {
        invalidateLayers(getRoot());
    }

    @Override // androidx.compose.ui.platform.e
    public boolean isLifecycleInResumedState() {
        js8 lifecycleOwner;
        androidx.lifecycle.j lifecycle;
        b viewTreeOwners = getViewTreeOwners();
        return ((viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getCurrentState()) == androidx.lifecycle.j.b.RESUMED;
    }

    @Override // defpackage.inc
    /* JADX INFO: renamed from: localToScreen-58bKbWc, reason: not valid java name */
    public void mo715localToScreen58bKbWc(@dza float[] fArr) {
        recalculateWindowPosition();
        nq9.m3456timesAssign58bKbWc(fArr, this.J1);
        gr.m1998preTranslatecG2Xzmc(fArr, kib.m2899getXimpl(this.N1), kib.m2900getYimpl(this.N1), this.I1);
    }

    @Override // defpackage.inc
    /* JADX INFO: renamed from: localToScreen-MK-Hz9U, reason: not valid java name */
    public long mo716localToScreenMKHz9U(long j2) {
        recalculateWindowPosition();
        long jM3445mapMKHz9U = nq9.m3445mapMKHz9U(this.J1, j2);
        return oib.Offset(kib.m2899getXimpl(jM3445mapMKHz9U) + kib.m2899getXimpl(this.N1), kib.m2900getYimpl(jM3445mapMKHz9U) + kib.m2900getYimpl(this.N1));
    }

    @Override // defpackage.gtb
    public void measureAndLayout(boolean z2) {
        dm6<u1h> dm6Var;
        if (this.E1.getHasPendingMeasureOrLayout() || this.E1.getHasPendingOnPositionedCallbacks()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z2) {
                try {
                    dm6Var = this.o2;
                } finally {
                    Trace.endSection();
                }
            } else {
                dm6Var = null;
            }
            if (this.E1.measureAndLayout(dm6Var)) {
                requestLayout();
            }
            gy9.dispatchOnPositionedCallbacks$default(this.E1, false, 1, null);
            dispatchPendingInteropLayoutCallbacks();
            u1h u1hVar = u1h.a;
        }
    }

    @Override // defpackage.gtb
    /* JADX INFO: renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    public void mo717measureAndLayout0kLqBqw(@dza qj8 qj8Var, long j2) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.E1.m2114measureAndLayout0kLqBqw(qj8Var, j2);
            if (!this.E1.getHasPendingMeasureOrLayout()) {
                gy9.dispatchOnPositionedCallbacks$default(this.E1, false, 1, null);
                dispatchPendingInteropLayoutCallbacks();
            }
            u1h u1hVar = u1h.a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.tsd
    public void measureAndLayoutForTest() {
        gtb.measureAndLayout$default(this, false, 1, null);
    }

    public final void notifyLayerIsDirty$ui_release(@dza ftb ftbVar, boolean z2) {
        if (!z2) {
            if (this.q1) {
                return;
            }
            this.o1.remove(ftbVar);
            List<ftb> list = this.p1;
            if (list != null) {
                list.remove(ftbVar);
                return;
            }
            return;
        }
        if (!this.q1) {
            this.o1.add(ftbVar);
            return;
        }
        List arrayList = this.p1;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p1 = arrayList;
        }
        arrayList.add(ftbVar);
    }

    @Override // defpackage.gtb
    public void onAttach(@dza qj8 qj8Var) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        js8 lifecycleOwner;
        androidx.lifecycle.j lifecycle;
        js8 lifecycleOwner2;
        po poVar;
        super.onAttachedToWindow();
        this.L.setWindowFocused(hasWindowFocus());
        invalidateLayoutNodeMeasurement(getRoot());
        invalidateLayers(getRoot());
        getSnapshotObserver().startObserving$ui_release();
        if (autofillSupported() && (poVar = this.v1) != null) {
            sk0.a.register(poVar);
        }
        js8 js8Var = gjh.get(this);
        m3e m3eVar = androidx.savedstate.a.get(this);
        b viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.j lifecycle2 = null;
        if (viewTreeOwners == null || (js8Var != null && m3eVar != null && (js8Var != viewTreeOwners.getLifecycleOwner() || m3eVar != viewTreeOwners.getLifecycleOwner()))) {
            if (js8Var == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (m3eVar == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            js8Var.getLifecycle().addObserver(this);
            b bVar = new b(js8Var, m3eVar);
            set_viewTreeOwners(bVar);
            gm6<? super b, u1h> gm6Var = this.R1;
            if (gm6Var != null) {
                gm6Var.invoke(bVar);
            }
            this.R1 = null;
        }
        this.e2.m2489setInputModeiuPiT84(isInTouchMode() ? hr7.b.m2229getTouchaOaMEAU() : hr7.b.m2228getKeyboardaOaMEAU());
        b viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (lifecycleOwner2 = viewTreeOwners2.getLifecycleOwner()) != null) {
            lifecycle2 = lifecycleOwner2.getLifecycle();
        }
        if (lifecycle2 == null) {
            op7.throwIllegalStateExceptionForNullCheck("No lifecycle owner exists");
            throw new bg8();
        }
        lifecycle2.addObserver(this);
        lifecycle2.addObserver(this.k1);
        getViewTreeObserver().addOnGlobalLayoutListener(this.S1);
        getViewTreeObserver().addOnScrollChangedListener(this.T1);
        getViewTreeObserver().addOnTouchModeChangeListener(this.U1);
        if (Build.VERSION.SDK_INT >= 31) {
            dr.a.setViewTranslationCallback(this);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        ju juVar = (ju) ome.m3779getCurrentSessionimpl(this.X1);
        return juVar == null ? this.V1.isEditorFocused() : juVar.isReadyForConnection();
    }

    @Override // android.view.View
    public void onConfigurationChanged(@dza Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(yr.Density(getContext()));
        if (getFontWeightAdjustmentCompat(configuration) != this.b2) {
            this.b2 = getFontWeightAdjustmentCompat(configuration);
            setFontFamilyResolver(pc6.createFontFamilyResolver(getContext()));
        }
        this.u1.invoke(configuration);
    }

    @Override // android.view.View
    @k1b
    public InputConnection onCreateInputConnection(@dza EditorInfo editorInfo) {
        ju juVar = (ju) ome.m3779getCurrentSessionimpl(this.X1);
        return juVar == null ? this.V1.createInputConnection(editorInfo) : juVar.createInputConnection(editorInfo);
    }

    @Override // android.view.View
    @smd(31)
    public void onCreateVirtualViewTranslationRequests(@dza long[] jArr, @dza int[] iArr, @dza Consumer<ViewTranslationRequest> consumer) {
        this.k1.onCreateVirtualViewTranslationRequests$ui_release(jArr, iArr, consumer);
    }

    @Override // defpackage.gtb
    public void onDetach(@dza qj8 qj8Var) {
        this.E1.onNodeDetached(qj8Var);
        requestClearInvalidObservations();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        po poVar;
        js8 lifecycleOwner;
        super.onDetachedFromWindow();
        getSnapshotObserver().stopObserving$ui_release();
        b viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.j lifecycle = (viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null) ? null : lifecycleOwner.getLifecycle();
        if (lifecycle == null) {
            op7.throwIllegalStateExceptionForNullCheck("No lifecycle owner exists");
            throw new bg8();
        }
        lifecycle.removeObserver(this.k1);
        lifecycle.removeObserver(this);
        if (autofillSupported() && (poVar = this.v1) != null) {
            sk0.a.unregister(poVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.S1);
        getViewTreeObserver().removeOnScrollChangedListener(this.T1);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.U1);
        if (Build.VERSION.SDK_INT >= 31) {
            dr.a.clearViewTranslationCallback(this);
        }
    }

    @Override // android.view.View
    public void onDraw(@dza Canvas canvas) {
    }

    @Override // defpackage.gtb
    public void onEndApplyChanges() {
        if (this.w1) {
            getSnapshotObserver().clearInvalidObservations$ui_release();
            this.w1 = false;
        }
        AndroidViewsHandler androidViewsHandler = this.A1;
        if (androidViewsHandler != null) {
            clearChildInvalidObservations(androidViewsHandler);
        }
        while (this.k2.isNotEmpty()) {
            int size = this.k2.getSize();
            for (int i2 = 0; i2 < size; i2++) {
                dm6<u1h> dm6Var = this.k2.getContent()[i2];
                this.k2.set(i2, null);
                if (dm6Var != null) {
                    dm6Var.invoke();
                }
            }
            this.k2.removeRange(0, size);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z2, int i2, @k1b Rect rect) {
        super.onFocusChanged(z2, i2, rect);
        if (z2 || hasFocus()) {
            return;
        }
        getFocusOwner().releaseFocus();
    }

    @Override // defpackage.gtb
    public void onInteropViewLayoutChange(@dza View view) {
        this.r1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        this.E1.measureAndLayout(this.o2);
        this.C1 = null;
        updatePositionCacheAndDispatch();
        if (this.A1 != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    @Override // defpackage.gtb
    public void onLayoutChange(@dza qj8 qj8Var) {
        this.j1.onLayoutChange$ui_release(qj8Var);
        this.k1.onLayoutChange$ui_release(qj8Var);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                invalidateLayoutNodeMeasurement(getRoot());
            }
            long jM705convertMeasureSpecI7RO_PI = m705convertMeasureSpecI7RO_PI(i2);
            int iM2347constructorimpl = (int) iyg.m2347constructorimpl(jM705convertMeasureSpecI7RO_PI >>> 32);
            int iM2347constructorimpl2 = (int) iyg.m2347constructorimpl(jM705convertMeasureSpecI7RO_PI & 4294967295L);
            long jM705convertMeasureSpecI7RO_PI2 = m705convertMeasureSpecI7RO_PI(i3);
            long jConstraints = nu2.Constraints(iM2347constructorimpl, iM2347constructorimpl2, (int) iyg.m2347constructorimpl(jM705convertMeasureSpecI7RO_PI2 >>> 32), (int) iyg.m2347constructorimpl(4294967295L & jM705convertMeasureSpecI7RO_PI2));
            ku2 ku2Var = this.C1;
            boolean zM2955equalsimpl0 = false;
            if (ku2Var == null) {
                this.C1 = ku2.m2950boximpl(jConstraints);
                this.D1 = false;
            } else {
                if (ku2Var != null) {
                    zM2955equalsimpl0 = ku2.m2955equalsimpl0(ku2Var.m2968unboximpl(), jConstraints);
                }
                if (!zM2955equalsimpl0) {
                    this.D1 = true;
                }
            }
            this.E1.m2115updateRootConstraintsBRTryo0(jConstraints);
            this.E1.measureOnly();
            setMeasuredDimension(getRoot().getWidth(), getRoot().getHeight());
            if (this.A1 != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().getHeight(), 1073741824));
            }
            u1h u1hVar = u1h.a;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(@k1b ViewStructure viewStructure, int i2) {
        po poVar;
        if (!autofillSupported() || viewStructure == null || (poVar = this.v1) == null) {
            return;
        }
        ro.populateViewStructure(poVar, viewStructure);
    }

    @Override // defpackage.gtb
    public void onRequestMeasure(@dza qj8 qj8Var, boolean z2, boolean z3, boolean z4) {
        if (z2) {
            if (this.E1.requestLookaheadRemeasure(qj8Var, z3) && z4) {
                scheduleMeasureAndLayout(qj8Var);
                return;
            }
            return;
        }
        if (this.E1.requestRemeasure(qj8Var, z3) && z4) {
            scheduleMeasureAndLayout(qj8Var);
        }
    }

    @Override // defpackage.gtb
    public void onRequestRelayout(@dza qj8 qj8Var, boolean z2, boolean z3) {
        if (z2) {
            if (this.E1.requestLookaheadRelayout(qj8Var, z3)) {
                e(this, null, 1, null);
            }
        } else if (this.E1.requestRelayout(qj8Var, z3)) {
            e(this, null, 1, null);
        }
    }

    @Override // defpackage.uq3
    public void onResume(@dza js8 js8Var) {
        setShowLayoutBounds(t2.getIsShowingLayoutBounds());
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i2) {
        if (this.b) {
            ti8 layoutDirection = androidx.compose.ui.focus.f.toLayoutDirection(i2);
            if (layoutDirection == null) {
                layoutDirection = ti8.Ltr;
            }
            setLayoutDirection(layoutDirection);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(@dza Rect rect, @dza Point point, @dza Consumer<ScrollCaptureTarget> consumer) {
        u8e u8eVar;
        if (Build.VERSION.SDK_INT < 31 || (u8eVar = this.r2) == null) {
            return;
        }
        u8eVar.onScrollCaptureSearch(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // defpackage.gtb
    public void onSemanticsChange() {
        this.j1.onSemanticsChange$ui_release();
        this.k1.onSemanticsChange$ui_release();
    }

    @Override // android.view.View
    @smd(31)
    public void onVirtualViewTranslationResponses(@dza LongSparseArray<ViewTranslationResponse> longSparseArray) {
        mr mrVar = this.k1;
        mrVar.onVirtualViewTranslationResponses$ui_release(mrVar, longSparseArray);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        boolean isShowingLayoutBounds;
        this.L.setWindowFocused(z2);
        this.q2 = true;
        super.onWindowFocusChanged(z2);
        if (!z2 || getShowLayoutBounds() == (isShowingLayoutBounds = t2.getIsShowingLayoutBounds())) {
            return;
        }
        setShowLayoutBounds(isShowingLayoutBounds);
        invalidateDescendants();
    }

    public final boolean recycle$ui_release(@dza ftb ftbVar) {
        if (this.B1 != null) {
            ViewLayer.h1.getShouldUseDispatchDraw();
        }
        this.j2.push(ftbVar);
        return true;
    }

    @Override // defpackage.gtb
    public void registerOnEndApplyChangesListener(@dza dm6<u1h> dm6Var) {
        if (this.k2.contains(dm6Var)) {
            return;
        }
        this.k2.add(dm6Var);
    }

    @Override // defpackage.gtb
    public void registerOnLayoutCompletedListener(@dza gtb.b bVar) {
        this.E1.registerOnLayoutCompletedListener(bVar);
        e(this, null, 1, null);
    }

    public final void removeAndroidView(@dza AndroidViewHolder androidViewHolder) {
        registerOnEndApplyChangesListener(new r(androidViewHolder));
    }

    public final void requestClearInvalidObservations() {
        this.w1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i2, @k1b Rect rect) {
        if (isFocused()) {
            return true;
        }
        if (getFocusOwner().getRootState().getHasFocus()) {
            return super.requestFocus(i2, rect);
        }
        if (isInTouchMode()) {
            return false;
        }
        androidx.compose.ui.focus.c focusDirection = androidx.compose.ui.focus.f.toFocusDirection(i2);
        int iM492unboximpl = focusDirection != null ? focusDirection.m492unboximpl() : androidx.compose.ui.focus.c.b.m496getEnterdhqQ8s();
        Boolean boolMo479focusSearchULY8qGw = getFocusOwner().mo479focusSearchULY8qGw(iM492unboximpl, rect != null ? scd.toComposeRect(rect) : null, new s(iM492unboximpl));
        if (boolMo479focusSearchULY8qGw != null) {
            return boolMo479focusSearchULY8qGw.booleanValue();
        }
        return false;
    }

    @Override // defpackage.gtb
    public void requestOnPositionedCallback(@dza qj8 qj8Var) {
        this.E1.requestOnPositionedCallback(qj8Var);
        e(this, null, 1, null);
    }

    @Override // defpackage.inc
    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U, reason: not valid java name */
    public long mo718screenToLocalMKHz9U(long j2) {
        recalculateWindowPosition();
        return nq9.m3445mapMKHz9U(this.K1, oib.Offset(kib.m2899getXimpl(j2) - kib.m2899getXimpl(this.N1), kib.m2900getYimpl(j2) - kib.m2900getYimpl(this.N1)));
    }

    @Override // defpackage.tsd
    /* JADX INFO: renamed from: sendKeyEvent-ZmokQxo, reason: not valid java name */
    public boolean mo719sendKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        return getFocusOwner().mo477dispatchInterceptedSoftKeyboardEventZmokQxo(keyEvent) || hb6.m2156dispatchKeyEventYhN2O0w$default(getFocusOwner(), keyEvent, null, 2, null);
    }

    @Override // defpackage.tsd
    public void setAccessibilityEventBatchIntervalMillis(long j2) {
        this.j1.setSendRecurringAccessibilityEventsIntervalMillis$ui_release(j2);
    }

    public final void setConfigurationChangeObserver(@dza gm6<? super Configuration, u1h> gm6Var) {
        this.u1 = gm6Var;
    }

    public final void setContentCaptureManager$ui_release(@dza mr mrVar) {
        this.k1 = mrVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    public void setCoroutineContext(@dza y03 y03Var) {
        this.F = y03Var;
        ww3 head$ui_release = getRoot().getNodes$ui_release().getHead$ui_release();
        if (head$ui_release instanceof asf) {
            ((asf) head$ui_release).resetPointerInputHandler();
        }
        int iM4014constructorimpl = qxa.m4014constructorimpl(16);
        if (!head$ui_release.getNode().isAttached()) {
            op7.throwIllegalStateException("visitSubtree called on an unattached node");
        }
        androidx.compose.ui.e.d child$ui_release = head$ui_release.getNode().getChild$ui_release();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(head$ui_release);
        eua euaVar = new eua();
        while (qj8VarRequireLayoutNode != null) {
            if (child$ui_release == null) {
                child$ui_release = qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release();
            }
            if ((child$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                while (child$ui_release != null) {
                    if ((child$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        androidx.compose.ui.e.d dVarPop = child$ui_release;
                        pqa pqaVar = null;
                        while (dVarPop != 0) {
                            if (dVarPop instanceof wkc) {
                                wkc wkcVar = (wkc) dVarPop;
                                if (wkcVar instanceof asf) {
                                    ((asf) wkcVar).resetPointerInputHandler();
                                }
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release();
                                int i2 = 0;
                                dVarPop = dVarPop;
                                while (delegate$ui_release != null) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar == null) {
                                                pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
                                            }
                                            if (dVarPop != 0) {
                                                pqaVar.add(dVarPop);
                                                dVarPop = 0;
                                            }
                                            pqaVar.add(delegate$ui_release);
                                        }
                                    }
                                    delegate$ui_release = delegate$ui_release.getChild$ui_release();
                                    dVarPop = dVarPop;
                                }
                                if (i2 == 1) {
                                }
                            }
                            dVarPop = xw3.pop(pqaVar);
                        }
                    }
                    child$ui_release = child$ui_release.getChild$ui_release();
                }
            }
            euaVar.push(qj8VarRequireLayoutNode.get_children$ui_release());
            qj8VarRequireLayoutNode = euaVar.isNotEmpty() ? (qj8) euaVar.pop() : null;
            child$ui_release = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j2) {
        this.L1 = j2;
    }

    public final void setOnViewTreeOwnersAvailable(@dza gm6<? super b, u1h> gm6Var) {
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            gm6Var.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.R1 = gm6Var;
    }

    @Override // defpackage.gtb
    public void setShowLayoutBounds(boolean z2) {
        this.z1 = z2;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.gtb
    @k1b
    public Object textInputSession(@dza wm6<? super wgc, ? super uy2<?>, ? extends Object> wm6Var, @dza uy2<?> uy2Var) {
        x xVar;
        if (uy2Var instanceof x) {
            xVar = (x) uy2Var;
            int i2 = xVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xVar.c = i2 - Integer.MIN_VALUE;
            } else {
                xVar = new x(uy2Var);
            }
        } else {
            xVar = new x(uy2Var);
        }
        Object obj = xVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = xVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            AtomicReference<ome.a<Object>> atomicReference = this.X1;
            y yVar = new y();
            xVar.c = 1;
            if (ome.m3782withSessionCancellingPreviousimpl(atomicReference, yVar, wm6Var, xVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }

    @Override // android.view.ViewGroup
    public void addView(@k1b View view, int i2) {
        t08.checkNotNull(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(view, i2, layoutParams);
    }

    @Override // defpackage.gtb
    @dza
    public ko getAccessibilityManager() {
        return this.l1;
    }

    @Override // defpackage.gtb
    @dza
    public eq getClipboardManager() {
        return this.x1;
    }

    @Override // android.view.ViewGroup
    public void addView(@k1b View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i2;
        layoutParamsGenerateDefaultLayoutParams.height = i3;
        u1h u1hVar = u1h.a;
        addView(view, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(@k1b View view, @k1b ViewGroup.LayoutParams layoutParams) {
        addView(view, -1, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(@k1b View view, int i2, @k1b ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i2, layoutParams, true);
    }

    private final void recalculateWindowPosition(MotionEvent motionEvent) {
        this.L1 = AnimationUtils.currentAnimationTimeMillis();
        recalculateWindowViewTransforms();
        long jM3445mapMKHz9U = nq9.m3445mapMKHz9U(this.J1, oib.Offset(motionEvent.getX(), motionEvent.getY()));
        this.N1 = oib.Offset(motionEvent.getRawX() - kib.m2899getXimpl(jM3445mapMKHz9U), motionEvent.getRawY() - kib.m2900getYimpl(jM3445mapMKHz9U));
    }
}
