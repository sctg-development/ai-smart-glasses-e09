package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSet.kt\nandroidx/collection/IntSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,650:1\n33#2,6:651\n33#2,4:684\n38#2:697\n33#2,6:698\n33#2,4:729\n38#2:742\n151#2,3:837\n33#2,4:840\n154#2,2:844\n38#2:846\n156#2:847\n151#2,3:875\n33#2,4:878\n154#2,2:882\n38#2:884\n156#2:885\n33#2,6:886\n33#2,6:892\n262#3,4:657\n232#3,7:661\n243#3,3:669\n246#3,2:673\n266#3,2:675\n249#3,6:677\n268#3:683\n262#3,4:848\n232#3,7:852\n243#3,3:860\n246#3,2:864\n266#3,2:866\n249#3,6:868\n268#3:874\n1810#4:668\n1672#4:672\n1810#4:713\n1672#4:717\n1810#4:752\n1672#4:756\n1810#4:796\n1672#4:800\n1810#4:821\n1672#4:825\n1810#4:859\n1672#4:863\n1810#4:907\n1672#4:911\n1810#4:932\n1672#4:936\n1810#4:957\n1672#4:961\n66#5,9:688\n66#5,9:733\n66#5,9:760\n66#5,9:777\n396#6,3:704\n354#6,6:707\n364#6,3:714\n367#6,2:718\n399#6,2:720\n370#6,6:722\n401#6:728\n396#6,3:743\n354#6,6:746\n364#6,3:753\n367#6,2:757\n399#6:759\n400#6:769\n370#6,6:770\n401#6:776\n382#6,4:786\n354#6,6:790\n364#6,3:797\n367#6,2:801\n387#6,2:803\n370#6,6:805\n389#6:811\n408#6,3:812\n354#6,6:815\n364#6,3:822\n367#6,2:826\n412#6,2:828\n370#6,6:830\n414#6:836\n408#6,3:898\n354#6,6:901\n364#6,3:908\n367#6,2:912\n412#6,2:914\n370#6,6:916\n414#6:922\n408#6,3:923\n354#6,6:926\n364#6,3:933\n367#6,2:937\n412#6,2:939\n370#6,6:941\n414#6:947\n408#6,3:948\n354#6,6:951\n364#6,3:958\n367#6,2:962\n412#6,2:964\n370#6,6:966\n414#6:972\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n*L\n235#1:651,6\n253#1:684,4\n253#1:697\n268#1:698,6\n281#1:729,4\n281#1:742\n458#1:837,3\n458#1:840,4\n458#1:844,2\n458#1:846\n458#1:847\n466#1:875,3\n466#1:878,4\n466#1:882,2\n466#1:884\n466#1:885\n480#1:886,6\n488#1:892,6\n246#1:657,4\n246#1:661,7\n246#1:669,3\n246#1:673,2\n246#1:675,2\n246#1:677,6\n246#1:683\n464#1:848,4\n464#1:852,7\n464#1:860,3\n464#1:864,2\n464#1:866,2\n464#1:868,6\n464#1:874\n246#1:668\n246#1:672\n275#1:713\n275#1:717\n296#1:752\n296#1:756\n345#1:796\n345#1:800\n456#1:821\n456#1:825\n464#1:859\n464#1:863\n526#1:907\n526#1:911\n537#1:932\n537#1:936\n548#1:957\n548#1:961\n255#1:688,9\n284#1:733,9\n300#1:760,9\n338#1:777,9\n275#1:704,3\n275#1:707,6\n275#1:714,3\n275#1:718,2\n275#1:720,2\n275#1:722,6\n275#1:728\n296#1:743,3\n296#1:746,6\n296#1:753,3\n296#1:757,2\n296#1:759\n296#1:769\n296#1:770,6\n296#1:776\n345#1:786,4\n345#1:790,6\n345#1:797,3\n345#1:801,2\n345#1:803,2\n345#1:805,6\n345#1:811\n456#1:812,3\n456#1:815,6\n456#1:822,3\n456#1:826,2\n456#1:828,2\n456#1:830,6\n456#1:836\n526#1:898,3\n526#1:901,6\n526#1:908,3\n526#1:912,2\n526#1:914,2\n526#1:916,6\n526#1:922\n537#1:923,3\n537#1:926,6\n537#1:933,3\n537#1:937,2\n537#1:939,2\n537#1:941,6\n537#1:947\n548#1:948,3\n548#1:951,6\n548#1:958,3\n548#1:962,2\n548#1:964,2\n548#1:966,6\n548#1:972\n*E\n"})
public final class mr implements fv2, uq3, View.OnAttachStateChangeListener {
    public static final int g1 = 8;
    public long N;

    @dza
    public tee X;
    public boolean Y;

    @dza
    public final AndroidComposeView a;

    @dza
    public dm6<? extends hv2> b;

    @k1b
    public hv2 c;

    @dza
    public final soa<wih> d;

    @dza
    public final toa e;
    public long f = 100;

    @dza
    public a m = a.SHOW_ORIGINAL;
    public boolean C = true;

    @dza
    public final c70<qj8> F = new c70<>(0, 1, null);

    @dza
    public final zr1<u1h> H = ms1.Channel$default(1, null, null, 6, null);

    @dza
    public final Handler L = new Handler(Looper.getMainLooper());

    @dza
    public eu7<vee> M = fu7.intObjectMapOf();

    @dza
    public soa<tee> Q = fu7.mutableIntObjectMapOf();

    @dza
    public final Runnable Z = new Runnable() { // from class: lr
        @Override // java.lang.Runnable
        public final void run() {
            mr.contentCaptureChangeChecker$lambda$0(this.a);
        }
    };

    public enum a {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED
    }

    @p9f({"SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,650:1\n13607#2,2:651\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n*L\n568#1:651,2\n*E\n"})
    @smd(31)
    public static final class b {

        @dza
        public static final b a = new b();

        private b() {
        }

        private final void doTranslation(mr mrVar, LongSparseArray<ViewTranslationResponse> longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            vee veeVar;
            see semanticsNode;
            e6 e6Var;
            gm6 gm6Var;
            x79 x79VarKeyIterator = r89.keyIterator(longSparseArray);
            while (x79VarKeyIterator.hasNext()) {
                long jNextLong = x79VarKeyIterator.nextLong();
                ViewTranslationResponse viewTranslationResponseA = nr.a(longSparseArray.get(jNextLong));
                if (viewTranslationResponseA != null && (value = viewTranslationResponseA.getValue("android:text")) != null && (text = value.getText()) != null && (veeVar = mrVar.getCurrentSemanticsNodes$ui_release().get((int) jNextLong)) != null && (semanticsNode = veeVar.getSemanticsNode()) != null && (e6Var = (e6) nee.getOrNull(semanticsNode.getUnmergedConfig$ui_release(), lee.a.getSetTextSubstitution())) != null && (gm6Var = (gm6) e6Var.getAction()) != null) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onVirtualViewTranslationResponses$lambda$1(mr mrVar, LongSparseArray longSparseArray) {
            a.doTranslation(mrVar, longSparseArray);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0073  */
        @la4
        @smd(31)
        public final void onCreateVirtualViewTranslationRequests(@dza mr mrVar, @dza long[] jArr, @dza int[] iArr, @dza Consumer<ViewTranslationRequest> consumer) {
            see semanticsNode;
            String strFastJoinToString$default;
            for (long j : jArr) {
                vee veeVar = mrVar.getCurrentSemanticsNodes$ui_release().get((int) j);
                if (veeVar != null && (semanticsNode = veeVar.getSemanticsNode()) != null) {
                    ur.a();
                    ViewTranslationRequest.Builder builderA = tr.a(mrVar.getView().getAutofillId(), semanticsNode.getId());
                    List list = (List) nee.getOrNull(semanticsNode.getUnmergedConfig$ui_release(), yee.a.getText());
                    if (list != null && (strFastJoinToString$default = ww8.fastJoinToString$default(list, "\n", null, null, 0, null, null, 62, null)) != null) {
                        builderA.setValue("android:text", TranslationRequestValue.forText(new iz(strFastJoinToString$default, null, null, 6, null)));
                        consumer.accept(builderA.build());
                    }
                }
            }
        }

        @la4
        @smd(31)
        public final void onVirtualViewTranslationResponses(@dza final mr mrVar, @dza final LongSparseArray<ViewTranslationResponse> longSparseArray) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (t08.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                doTranslation(mrVar, longSparseArray);
            } else {
                mrVar.getView().post(new Runnable() { // from class: vr
                    @Override // java.lang.Runnable
                    public final void run() {
                        mr.b.onVirtualViewTranslationResponses$lambda$1(mrVar, longSparseArray);
                    }
                });
            }
        }
    }

    @si3(c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", f = "AndroidContentCaptureManager.android.kt", i = {0, 1}, l = {uq9.V1, rb2.t}, m = "boundsUpdatesEventLoop$ui_release", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class c extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return mr.this.boundsUpdatesEventLoop$ui_release(this);
        }
    }

    public mr(@dza AndroidComposeView androidComposeView, @dza dm6<? extends hv2> dm6Var) {
        this.a = androidComposeView;
        this.b = dm6Var;
        int i = 0;
        int i2 = 1;
        oo3 oo3Var = null;
        this.d = new soa<>(i, i2, oo3Var);
        this.e = new toa(i, i2, oo3Var);
        this.X = new tee(androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode(), fu7.intObjectMapOf());
    }

    private final void bufferContentCaptureViewAppeared(int i, wih wihVar) {
        if (wihVar == null) {
            return;
        }
        if (this.e.contains(i)) {
            this.e.remove(i);
        } else {
            this.d.set(i, wihVar);
        }
    }

    private final void bufferContentCaptureViewDisappeared(int i) {
        if (this.d.containsKey(i)) {
            this.d.remove(i);
        } else {
            this.e.add(i);
        }
    }

    private final void checkForContentCapturePropertyChanges(eu7<vee> eu7Var) {
        int i;
        int[] iArr = eu7Var.b;
        long[] jArr = eu7Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j) < 128) {
                        int i6 = iArr[(i2 << 3) + i5];
                        tee teeVar = this.Q.get(i6);
                        vee veeVar = eu7Var.get(i6);
                        see semanticsNode = veeVar != null ? veeVar.getSemanticsNode() : null;
                        if (semanticsNode == null) {
                            op7.throwIllegalStateExceptionForNullCheck("no value for specified key");
                            throw new bg8();
                        }
                        if (teeVar == null) {
                            Iterator<Map.Entry<? extends cfe<?>, ? extends Object>> it = semanticsNode.getUnmergedConfig$ui_release().iterator();
                            while (it.hasNext()) {
                                cfe<?> key = it.next().getKey();
                                yee yeeVar = yee.a;
                                if (t08.areEqual(key, yeeVar.getText())) {
                                    List list = (List) nee.getOrNull(semanticsNode.getUnmergedConfig$ui_release(), yeeVar.getText());
                                    sendContentCaptureTextUpdateEvent(semanticsNode.getId(), String.valueOf(list != null ? (iz) d92.firstOrNull(list) : null));
                                }
                            }
                        } else {
                            Iterator<Map.Entry<? extends cfe<?>, ? extends Object>> it2 = semanticsNode.getUnmergedConfig$ui_release().iterator();
                            while (it2.hasNext()) {
                                cfe<?> key2 = it2.next().getKey();
                                yee yeeVar2 = yee.a;
                                if (t08.areEqual(key2, yeeVar2.getText())) {
                                    List list2 = (List) nee.getOrNull(teeVar.getUnmergedConfig(), yeeVar2.getText());
                                    iz izVar = list2 != null ? (iz) d92.firstOrNull(list2) : null;
                                    List list3 = (List) nee.getOrNull(semanticsNode.getUnmergedConfig$ui_release(), yeeVar2.getText());
                                    iz izVar2 = list3 != null ? (iz) d92.firstOrNull(list3) : null;
                                    if (!t08.areEqual(izVar, izVar2)) {
                                        sendContentCaptureTextUpdateEvent(semanticsNode.getId(), String.valueOf(izVar2));
                                    }
                                }
                            }
                        }
                        i = 8;
                    } else {
                        i = i3;
                    }
                    j >>= i;
                    i5++;
                    i3 = i;
                }
                if (i4 != i3) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    private final void clearTranslatedText() {
        e6 e6Var;
        dm6 dm6Var;
        eu7<vee> currentSemanticsNodes$ui_release = getCurrentSemanticsNodes$ui_release();
        Object[] objArr = currentSemanticsNodes$ui_release.c;
        long[] jArr = currentSemanticsNodes$ui_release.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        mee unmergedConfig$ui_release = ((vee) objArr[(i << 3) + i3]).getSemanticsNode().getUnmergedConfig$ui_release();
                        if (nee.getOrNull(unmergedConfig$ui_release, yee.a.getIsShowingTextSubstitution()) != null && (e6Var = (e6) nee.getOrNull(unmergedConfig$ui_release, lee.a.getClearTextSubstitution())) != null && (dm6Var = (dm6) e6Var.getAction()) != null) {
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void contentCaptureChangeChecker$lambda$0(mr mrVar) {
        if (mrVar.isEnabled$ui_release()) {
            gtb.measureAndLayout$default(mrVar.a, false, 1, null);
            mrVar.sendSemanticsStructureChangeEvents(mrVar.a.getSemanticsOwner().getUnmergedRootSemanticsNode(), mrVar.X);
            mrVar.sendContentCaptureStructureChangeEvents(mrVar.a.getSemanticsOwner().getUnmergedRootSemanticsNode(), mrVar.X);
            mrVar.checkForContentCapturePropertyChanges(mrVar.getCurrentSemanticsNodes$ui_release());
            mrVar.updateSemanticsCopy();
            mrVar.Y = false;
        }
    }

    @mkh
    public static /* synthetic */ void getContentCaptureSession$ui_release$annotations() {
    }

    private final void hideTranslatedText() {
        e6 e6Var;
        gm6 gm6Var;
        eu7<vee> currentSemanticsNodes$ui_release = getCurrentSemanticsNodes$ui_release();
        Object[] objArr = currentSemanticsNodes$ui_release.c;
        long[] jArr = currentSemanticsNodes$ui_release.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        mee unmergedConfig$ui_release = ((vee) objArr[(i << 3) + i3]).getSemanticsNode().getUnmergedConfig$ui_release();
                        if (t08.areEqual(nee.getOrNull(unmergedConfig$ui_release, yee.a.getIsShowingTextSubstitution()), Boolean.TRUE) && (e6Var = (e6) nee.getOrNull(unmergedConfig$ui_release, lee.a.getShowTextSubstitution())) != null && (gm6Var = (gm6) e6Var.getAction()) != null) {
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static /* synthetic */ void isEnabled$ui_release$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0066 A[LOOP:0: B:13:0x0031->B:23:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x006d A[EDGE_INSN: B:53:0x006d->B:24:0x006d BREAK  A[LOOP:0: B:13:0x0031->B:23:0x0066], SYNTHETIC] */
    private final void notifyContentCaptureChanges() {
        hv2 hv2Var = this.c;
        if (hv2Var != null && Build.VERSION.SDK_INT >= 29) {
            long j = 255;
            char c2 = 7;
            if (this.d.isNotEmpty()) {
                ArrayList arrayList = new ArrayList();
                soa<wih> soaVar = this.d;
                Object[] objArr = soaVar.c;
                long[] jArr = soaVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j2 = jArr[i];
                        long[] jArr2 = jArr;
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            int i3 = 0;
                            while (i3 < i2) {
                                if ((j2 & j) < 128) {
                                    arrayList.add((wih) objArr[(i << 3) + i3]);
                                }
                                j2 >>= 8;
                                i3++;
                                j = 255;
                            }
                            if (i2 != 8) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                            jArr = jArr2;
                            j = 255;
                        } else if (i != length) {
                            break;
                            break;
                        } else {
                            i++;
                            jArr = jArr2;
                            j = 255;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    arrayList2.add(((wih) arrayList.get(i4)).toViewStructure());
                }
                hv2Var.notifyViewsAppeared(arrayList2);
                this.d.clear();
            }
            if (this.e.isNotEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                toa toaVar = this.e;
                int[] iArr = toaVar.b;
                long[] jArr3 = toaVar.a;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j3 = jArr3[i5];
                        if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j3 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i5 << 3) + i7]));
                                }
                                j3 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length2) {
                            break;
                        }
                        i5++;
                        c2 = 7;
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i8)).intValue()));
                }
                hv2Var.notifyViewsDisappeared(d92.toLongArray(arrayList4));
                this.e.clear();
            }
        }
    }

    private final void notifySubtreeStateChangeIfNeeded(qj8 qj8Var) {
        if (this.F.add(qj8Var)) {
            this.H.mo1088trySendJP2dKIU(u1h.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007f A[LOOP:1: B:13:0x0040->B:25:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0082 A[EDGE_INSN: B:44:0x0082->B:26:0x0082 BREAK  A[LOOP:1: B:13:0x0040->B:25:0x007f], SYNTHETIC] */
    private final void sendContentCaptureStructureChangeEvents(see seeVar, tee teeVar) {
        List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
        int size = replacedChildren$ui_release.size();
        for (int i = 0; i < size; i++) {
            see seeVar2 = replacedChildren$ui_release.get(i);
            if (getCurrentSemanticsNodes$ui_release().contains(seeVar2.getId()) && !teeVar.getChildren().contains(seeVar2.getId())) {
                updateBuffersOnAppeared(seeVar2);
            }
        }
        soa<tee> soaVar = this.Q;
        int[] iArr = soaVar.b;
        long[] jArr = soaVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = iArr[(i2 << 3) + i4];
                            if (!getCurrentSemanticsNodes$ui_release().contains(i5)) {
                                bufferContentCaptureViewDisappeared(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        List<see> replacedChildren$ui_release2 = seeVar.getReplacedChildren$ui_release();
        int size2 = replacedChildren$ui_release2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            see seeVar3 = replacedChildren$ui_release2.get(i6);
            if (getCurrentSemanticsNodes$ui_release().contains(seeVar3.getId()) && this.Q.contains(seeVar3.getId())) {
                tee teeVar2 = this.Q.get(seeVar3.getId());
                if (teeVar2 == null) {
                    op7.throwIllegalStateExceptionForNullCheck("node not present in pruned tree before this change");
                    throw new bg8();
                }
                sendContentCaptureStructureChangeEvents(seeVar3, teeVar2);
            }
        }
    }

    private final void sendContentCaptureTextUpdateEvent(int i, String str) {
        hv2 hv2Var;
        if (Build.VERSION.SDK_INT >= 29 && (hv2Var = this.c) != null) {
            AutofillId autofillIdNewAutofillId = hv2Var.newAutofillId(i);
            if (autofillIdNewAutofillId != null) {
                hv2Var.notifyViewTextChanged(autofillIdNewAutofillId, str);
            } else {
                op7.throwIllegalStateExceptionForNullCheck("Invalid content capture ID");
                throw new bg8();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[LOOP:1: B:15:0x0057->B:28:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[EDGE_INSN: B:46:0x009a->B:29:0x009a BREAK  A[LOOP:1: B:15:0x0057->B:28:0x0097], SYNTHETIC] */
    private final void sendSemanticsStructureChangeEvents(see seeVar, tee teeVar) {
        int i = 0;
        toa toaVar = new toa(i, 1, null);
        List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
        int size = replacedChildren$ui_release.size();
        for (int i2 = 0; i2 < size; i2++) {
            see seeVar2 = replacedChildren$ui_release.get(i2);
            if (getCurrentSemanticsNodes$ui_release().contains(seeVar2.getId())) {
                if (!teeVar.getChildren().contains(seeVar2.getId())) {
                    notifySubtreeStateChangeIfNeeded(seeVar.getLayoutNode$ui_release());
                    return;
                }
                toaVar.add(seeVar2.getId());
            }
        }
        toa children = teeVar.getChildren();
        int[] iArr = children.b;
        long[] jArr = children.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !toaVar.contains(iArr[(i3 << 3) + i5])) {
                            notifySubtreeStateChangeIfNeeded(seeVar.getLayoutNode$ui_release());
                            return;
                        }
                        j >>= 8;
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
        while (i < size2) {
            see seeVar3 = replacedChildren$ui_release2.get(i);
            if (getCurrentSemanticsNodes$ui_release().contains(seeVar3.getId())) {
                tee teeVar2 = this.Q.get(seeVar3.getId());
                if (teeVar2 == null) {
                    op7.throwIllegalStateExceptionForNullCheck("node not present in pruned tree before this change");
                    throw new bg8();
                }
                sendSemanticsStructureChangeEvents(seeVar3, teeVar2);
            }
            i++;
        }
    }

    private final void showTranslatedText() {
        e6 e6Var;
        gm6 gm6Var;
        eu7<vee> currentSemanticsNodes$ui_release = getCurrentSemanticsNodes$ui_release();
        Object[] objArr = currentSemanticsNodes$ui_release.c;
        long[] jArr = currentSemanticsNodes$ui_release.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        mee unmergedConfig$ui_release = ((vee) objArr[(i << 3) + i3]).getSemanticsNode().getUnmergedConfig$ui_release();
                        if (t08.areEqual(nee.getOrNull(unmergedConfig$ui_release, yee.a.getIsShowingTextSubstitution()), Boolean.FALSE) && (e6Var = (e6) nee.getOrNull(unmergedConfig$ui_release, lee.a.getShowTextSubstitution())) != null && (gm6Var = (gm6) e6Var.getAction()) != null) {
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    private final wih toViewStructure(see seeVar) {
        uk0 autofillId;
        AutofillId autofillId2;
        String strM1819toLegacyClassNameV4PA4sw;
        hv2 hv2Var = this.c;
        if (hv2Var == null || Build.VERSION.SDK_INT < 29 || (autofillId = xfh.getAutofillId(this.a)) == null) {
            return null;
        }
        see parent = seeVar.getParent();
        if (parent != null) {
            autofillId2 = hv2Var.newAutofillId(parent.getId());
            if (autofillId2 == null) {
                return null;
            }
        } else {
            autofillId2 = autofillId.toAutofillId();
        }
        wih wihVarNewVirtualViewStructure = hv2Var.newVirtualViewStructure(autofillId2, seeVar.getId());
        if (wihVarNewVirtualViewStructure == null) {
            return null;
        }
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        yee yeeVar = yee.a;
        if (unmergedConfig$ui_release.contains(yeeVar.getPassword())) {
            return null;
        }
        Bundle extras = wihVarNewVirtualViewStructure.getExtras();
        if (extras != null) {
            extras.putLong("android.view.contentcapture.EventTimestamp", this.N);
        }
        String str = (String) nee.getOrNull(unmergedConfig$ui_release, yeeVar.getTestTag());
        if (str != null) {
            wihVarNewVirtualViewStructure.setId(seeVar.getId(), null, null, str);
        }
        List list = (List) nee.getOrNull(unmergedConfig$ui_release, yeeVar.getText());
        if (list != null) {
            wihVarNewVirtualViewStructure.setClassName(androidx.compose.ui.platform.b.Q);
            wihVarNewVirtualViewStructure.setText(ww8.fastJoinToString$default(list, "\n", null, null, 0, null, null, 62, null));
        }
        iz izVar = (iz) nee.getOrNull(unmergedConfig$ui_release, yeeVar.getEditableText());
        if (izVar != null) {
            wihVarNewVirtualViewStructure.setClassName(androidx.compose.ui.platform.b.P);
            wihVarNewVirtualViewStructure.setText(izVar);
        }
        List list2 = (List) nee.getOrNull(unmergedConfig$ui_release, yeeVar.getContentDescription());
        if (list2 != null) {
            wihVarNewVirtualViewStructure.setContentDescription(ww8.fastJoinToString$default(list2, "\n", null, null, 0, null, null, 62, null));
        }
        asd asdVar = (asd) nee.getOrNull(unmergedConfig$ui_release, yeeVar.getRole());
        if (asdVar != null && (strM1819toLegacyClassNameV4PA4sw = ffe.m1819toLegacyClassNameV4PA4sw(asdVar.m770unboximpl())) != null) {
            wihVarNewVirtualViewStructure.setClassName(strM1819toLegacyClassNameV4PA4sw);
        }
        d5g textLayoutResult = ffe.getTextLayoutResult(unmergedConfig$ui_release);
        if (textLayoutResult != null) {
            c5g layoutInput = textLayoutResult.getLayoutInput();
            wihVarNewVirtualViewStructure.setTextStyle(d7g.m1256getValueimpl(layoutInput.getStyle().m4292getFontSizeXSAIIZE()) * layoutInput.getDensity().getDensity() * layoutInput.getDensity().getFontScale(), 0, 0, 0);
        }
        ocd boundsInParent$ui_release = seeVar.getBoundsInParent$ui_release();
        wihVarNewVirtualViewStructure.setDimens((int) boundsInParent$ui_release.getLeft(), (int) boundsInParent$ui_release.getTop(), 0, 0, (int) boundsInParent$ui_release.getWidth(), (int) boundsInParent$ui_release.getHeight());
        return wihVarNewVirtualViewStructure;
    }

    private final void updateBuffersOnAppeared(see seeVar) {
        if (isEnabled$ui_release()) {
            updateTranslationOnAppeared(seeVar);
            bufferContentCaptureViewAppeared(seeVar.getId(), toViewStructure(seeVar));
            List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
            int size = replacedChildren$ui_release.size();
            for (int i = 0; i < size; i++) {
                updateBuffersOnAppeared(replacedChildren$ui_release.get(i));
            }
        }
    }

    private final void updateBuffersOnDisappeared(see seeVar) {
        if (isEnabled$ui_release()) {
            bufferContentCaptureViewDisappeared(seeVar.getId());
            List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
            int size = replacedChildren$ui_release.size();
            for (int i = 0; i < size; i++) {
                updateBuffersOnDisappeared(replacedChildren$ui_release.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0017->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[EDGE_INSN: B:19:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005f], SYNTHETIC] */
    private final void updateSemanticsCopy() {
        this.Q.clear();
        eu7<vee> currentSemanticsNodes$ui_release = getCurrentSemanticsNodes$ui_release();
        int[] iArr = currentSemanticsNodes$ui_release.b;
        Object[] objArr = currentSemanticsNodes$ui_release.c;
        long[] jArr = currentSemanticsNodes$ui_release.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            this.Q.set(iArr[i4], new tee(((vee) objArr[i4]).getSemanticsNode(), getCurrentSemanticsNodes$ui_release()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.X = new tee(this.a.getSemanticsOwner().getUnmergedRootSemanticsNode(), getCurrentSemanticsNodes$ui_release());
    }

    private final void updateTranslationOnAppeared(see seeVar) {
        e6 e6Var;
        gm6 gm6Var;
        gm6 gm6Var2;
        mee unmergedConfig$ui_release = seeVar.getUnmergedConfig$ui_release();
        Boolean bool = (Boolean) nee.getOrNull(unmergedConfig$ui_release, yee.a.getIsShowingTextSubstitution());
        if (this.m == a.SHOW_ORIGINAL && t08.areEqual(bool, Boolean.TRUE)) {
            e6 e6Var2 = (e6) nee.getOrNull(unmergedConfig$ui_release, lee.a.getShowTextSubstitution());
            if (e6Var2 == null || (gm6Var2 = (gm6) e6Var2.getAction()) == null) {
                return;
            }
            return;
        }
        if (this.m != a.SHOW_TRANSLATED || !t08.areEqual(bool, Boolean.FALSE) || (e6Var = (e6) nee.getOrNull(unmergedConfig$ui_release, lee.a.getShowTextSubstitution())) == null || (gm6Var = (gm6) e6Var.getAction()) == null) {
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0098 -> B:14:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public final java.lang.Object boundsUpdatesEventLoop$ui_release(@defpackage.dza defpackage.uy2<? super defpackage.u1h> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof mr.c
            if (r0 == 0) goto L13
            r0 = r10
            mr$c r0 = (mr.c) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            mr$c r0 = new mr$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.c
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r2 = r0.b
            ls1 r2 = (defpackage.ls1) r2
            java.lang.Object r5 = r0.a
            mr r5 = (defpackage.mr) r5
            defpackage.opd.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L35
        L33:
            r10 = r2
            goto L56
        L35:
            r10 = move-exception
            goto La5
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L40:
            java.lang.Object r2 = r0.b
            ls1 r2 = (defpackage.ls1) r2
            java.lang.Object r5 = r0.a
            mr r5 = (defpackage.mr) r5
            defpackage.opd.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L35
            goto L66
        L4c:
            defpackage.opd.throwOnFailure(r10)
            zr1<u1h> r10 = r9.H     // Catch: java.lang.Throwable -> La3
            ls1 r10 = r10.iterator()     // Catch: java.lang.Throwable -> La3
            r5 = r9
        L56:
            r0.a = r5     // Catch: java.lang.Throwable -> L35
            r0.b = r10     // Catch: java.lang.Throwable -> L35
            r0.e = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.hasNext(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L63
            return r1
        L63:
            r8 = r2
            r2 = r10
            r10 = r8
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L9b
            r2.next()     // Catch: java.lang.Throwable -> L35
            boolean r10 = r5.isEnabled$ui_release()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L7a
            r5.notifyContentCaptureChanges()     // Catch: java.lang.Throwable -> L35
        L7a:
            boolean r10 = r5.Y     // Catch: java.lang.Throwable -> L35
            if (r10 != 0) goto L87
            r5.Y = r4     // Catch: java.lang.Throwable -> L35
            android.os.Handler r10 = r5.L     // Catch: java.lang.Throwable -> L35
            java.lang.Runnable r6 = r5.Z     // Catch: java.lang.Throwable -> L35
            r10.post(r6)     // Catch: java.lang.Throwable -> L35
        L87:
            c70<qj8> r10 = r5.F     // Catch: java.lang.Throwable -> L35
            r10.clear()     // Catch: java.lang.Throwable -> L35
            long r6 = r5.f     // Catch: java.lang.Throwable -> L35
            r0.a = r5     // Catch: java.lang.Throwable -> L35
            r0.b = r2     // Catch: java.lang.Throwable -> L35
            r0.e = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = defpackage.qw3.delay(r6, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L33
            return r1
        L9b:
            c70<qj8> r10 = r5.F
            r10.clear()
            u1h r10 = defpackage.u1h.a
            return r10
        La3:
            r10 = move-exception
            r5 = r9
        La5:
            c70<qj8> r0 = r5.F
            r0.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr.boundsUpdatesEventLoop$ui_release(uy2):java.lang.Object");
    }

    @k1b
    public final hv2 getContentCaptureSession$ui_release() {
        return this.c;
    }

    @dza
    public final eu7<vee> getCurrentSemanticsNodes$ui_release() {
        if (this.C) {
            this.C = false;
            this.M = ffe.getAllUncoveredSemanticsNodesToIntObjectMap(this.a.getSemanticsOwner());
            this.N = System.currentTimeMillis();
        }
        return this.M;
    }

    @dza
    public final Handler getHandler$ui_release() {
        return this.L;
    }

    @dza
    public final dm6<hv2> getOnContentCaptureSession() {
        return this.b;
    }

    @dza
    public final AndroidComposeView getView() {
        return this.a;
    }

    public final boolean isEnabled$ui_release() {
        return fv2.r.isEnabled() && this.c != null;
    }

    public final void onClearTranslation$ui_release() {
        this.m = a.SHOW_ORIGINAL;
        clearTranslatedText();
    }

    @smd(31)
    public final void onCreateVirtualViewTranslationRequests$ui_release(@dza long[] jArr, @dza int[] iArr, @dza Consumer<ViewTranslationRequest> consumer) {
        b.a.onCreateVirtualViewTranslationRequests(this, jArr, iArr, consumer);
    }

    public final void onHideTranslation$ui_release() {
        this.m = a.SHOW_ORIGINAL;
        hideTranslatedText();
    }

    public final void onLayoutChange$ui_release(@dza qj8 qj8Var) {
        this.C = true;
        if (isEnabled$ui_release()) {
            notifySubtreeStateChangeIfNeeded(qj8Var);
        }
    }

    public final void onSemanticsChange$ui_release() {
        this.C = true;
        if (!isEnabled$ui_release() || this.Y) {
            return;
        }
        this.Y = true;
        this.L.post(this.Z);
    }

    public final void onShowTranslation$ui_release() {
        this.m = a.SHOW_TRANSLATED;
        showTranslatedText();
    }

    @Override // defpackage.uq3
    public void onStart(@dza js8 js8Var) {
        this.c = this.b.invoke();
        updateBuffersOnAppeared(this.a.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
    }

    @Override // defpackage.uq3
    public void onStop(@dza js8 js8Var) {
        updateBuffersOnDisappeared(this.a.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
        this.c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@dza View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@dza View view) {
        this.L.removeCallbacks(this.Z);
        this.c = null;
    }

    @smd(31)
    public final void onVirtualViewTranslationResponses$ui_release(@dza mr mrVar, @dza LongSparseArray<ViewTranslationResponse> longSparseArray) {
        b.a.onVirtualViewTranslationResponses(mrVar, longSparseArray);
    }

    public final void setContentCaptureSession$ui_release(@k1b hv2 hv2Var) {
        this.c = hv2Var;
    }

    public final void setCurrentSemanticsNodes$ui_release(@dza eu7<vee> eu7Var) {
        this.M = eu7Var;
    }

    public final void setOnContentCaptureSession(@dza dm6<? extends hv2> dm6Var) {
        this.b = dm6Var;
    }
}
