package defpackage;

import androidx.compose.ui.e;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1099:1\n1223#2,6:1100\n1223#2,6:1106\n1223#2,6:1112\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManagerKt\n*L\n1002#1:1100,6\n1007#1:1106,6\n1011#1:1112,6\n*E\n"})
public final class l3g {

    public static final class a implements sib {
        public final /* synthetic */ k3g a;
        public final /* synthetic */ boolean b;

        public a(k3g k3gVar, boolean z) {
            this.a = k3gVar;
            this.b = z;
        }

        @Override // defpackage.sib
        /* JADX INFO: renamed from: provide-F1C5BW0 */
        public final long mo1740provideF1C5BW0() {
            return this.a.m2551getHandlePositiontuRUvjQ$foundation_release(this.b);
        }
    }

    @si3(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$2$1", f = "TextFieldSelectionManager.kt", i = {}, l = {1012}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ x1g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(x1g x1gVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = x1gVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                x1g x1gVar = this.c;
                this.a = 1;
                if (h89.detectDownAndDragGesturesWithObserver(zkcVar, x1gVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ hnd b;
        public final /* synthetic */ k3g c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, hnd hndVar, k3g k3gVar, int i) {
            super(2);
            this.a = z;
            this.b = hndVar;
            this.c = k3gVar;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            l3g.TextFieldSelectionHandle(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s17.values().length];
            try {
                iArr[s17.Cursor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s17.SelectionStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s17.SelectionEnd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void TextFieldSelectionHandle(boolean z, @dza hnd hndVar, @dza k3g k3gVar, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1344558920);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changed(hndVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(k3gVar) ? 256 : 128;
        }
        if ((i2 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1344558920, i2, -1, "androidx.compose.foundation.text.selection.TextFieldSelectionHandle (TextFieldSelectionManager.kt:1000)");
            }
            int i3 = i2 & 14;
            boolean zChanged = (i3 == 4) | jm2VarStartRestartGroup.changed(k3gVar);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = k3gVar.handleDragObserver$foundation_release(z);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            x1g x1gVar = (x1g) objRememberedValue;
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(k3gVar) | (i3 == 4);
            Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == jm2.a.getEmpty()) {
                objRememberedValue2 = new a(k3gVar, z);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            sib sibVar = (sib) objRememberedValue2;
            boolean zM1552getReversedimpl = e6g.m1552getReversedimpl(k3gVar.getValue$foundation_release().m4833getSelectiond9O1mEE());
            e.a aVar = e.m0;
            boolean zChangedInstance2 = jm2VarStartRestartGroup.changedInstance(x1gVar);
            Object objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == jm2.a.getEmpty()) {
                objRememberedValue3 = new b(x1gVar, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            bv.m951SelectionHandlepzduO1o(sibVar, z, hndVar, zM1552getReversedimpl, 0L, zrf.pointerInput(aVar, x1gVar, (wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3), jm2VarStartRestartGroup, (i2 << 3) & 1008, 16);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(z, hndVar, k3gVar, i));
        }
    }

    /* JADX INFO: renamed from: calculateSelectionMagnifierCenterAndroid-O0kMr_c, reason: not valid java name */
    public static final long m3044calculateSelectionMagnifierCenterAndroidO0kMr_c(@dza k3g k3gVar, long j) {
        int iM1553getStartimpl;
        e5g layoutResult;
        q1g textDelegate;
        iz text;
        kib kibVarM2549getCurrentDragPosition_m7T9E = k3gVar.m2549getCurrentDragPosition_m7T9E();
        if (kibVarM2549getCurrentDragPosition_m7T9E == null) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        long jM2909unboximpl = kibVarM2549getCurrentDragPosition_m7T9E.m2909unboximpl();
        iz transformedText$foundation_release = k3gVar.getTransformedText$foundation_release();
        if (transformedText$foundation_release == null || transformedText$foundation_release.length() == 0) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        s17 draggingHandle = k3gVar.getDraggingHandle();
        int i = draggingHandle == null ? -1 : d.a[draggingHandle.ordinal()];
        if (i == -1) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        if (i == 1 || i == 2) {
            iM1553getStartimpl = e6g.m1553getStartimpl(k3gVar.getValue$foundation_release().m4833getSelectiond9O1mEE());
        } else {
            if (i != 3) {
                throw new ixa();
            }
            iM1553getStartimpl = e6g.m1548getEndimpl(k3gVar.getValue$foundation_release().m4833getSelectiond9O1mEE());
        }
        dr8 state$foundation_release = k3gVar.getState$foundation_release();
        if (state$foundation_release == null || (layoutResult = state$foundation_release.getLayoutResult()) == null) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        dr8 state$foundation_release2 = k3gVar.getState$foundation_release();
        if (state$foundation_release2 == null || (textDelegate = state$foundation_release2.getTextDelegate()) == null || (text = textDelegate.getText()) == null) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        int iCoerceIn = y6d.coerceIn(k3gVar.getOffsetMapping$foundation_release().originalToTransformed(iM1553getStartimpl), 0, text.length());
        float fM2899getXimpl = kib.m2899getXimpl(layoutResult.m1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release(jM2909unboximpl));
        d5g value = layoutResult.getValue();
        int lineForOffset = value.getLineForOffset(iCoerceIn);
        float lineLeft = value.getLineLeft(lineForOffset);
        float lineRight = value.getLineRight(lineForOffset);
        float fCoerceIn = y6d.coerceIn(fM2899getXimpl, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
        if (!xu7.m5246equalsimpl0(j, xu7.b.m5253getZeroYbymL2g()) && Math.abs(fM2899getXimpl - fCoerceIn) > xu7.m5248getWidthimpl(j) / 2) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        float lineTop = value.getLineTop(lineForOffset);
        return oib.Offset(fCoerceIn, ((value.getLineBottom(lineForOffset) - lineTop) / 2) + lineTop);
    }

    public static final boolean isSelectionHandleInVisibleBound(@dza k3g k3gVar, boolean z) {
        ri8 layoutCoordinates;
        ocd ocdVarVisibleBounds;
        dr8 state$foundation_release = k3gVar.getState$foundation_release();
        if (state$foundation_release == null || (layoutCoordinates = state$foundation_release.getLayoutCoordinates()) == null || (ocdVarVisibleBounds = zde.visibleBounds(layoutCoordinates)) == null) {
            return false;
        }
        return zde.m5610containsInclusiveUv8p0NA(ocdVarVisibleBounds, k3gVar.m2551getHandlePositiontuRUvjQ$foundation_release(z));
    }
}
