package defpackage;

import android.view.MotionEvent;
import androidx.compose.ui.e;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPointerInteropFilter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter_androidKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,352:1\n135#2:353\n*S KotlinDebug\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter_androidKt\n*L\n73#1:353\n*E\n"})
public final class clc {

    @si3(c = "androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1", f = "PointerInteropFilter.android.kt", i = {}, l = {TarConstants.XSTAR_PREFIX_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gm6<MotionEvent, u1h> c;

        /* JADX INFO: renamed from: clc$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1$1", f = "PointerInteropFilter.android.kt", i = {0}, l = {347}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
        public static final class C0223a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ gm6<MotionEvent, u1h> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0223a(gm6<? super MotionEvent, u1h> gm6Var, uy2<? super C0223a> uy2Var) {
                super(2, uy2Var);
                this.c = gm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0223a c0223a = new C0223a(this.c, uy2Var);
                c0223a.b = obj;
                return c0223a;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0223a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x0038  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r4.a
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.b
                    ll0 r1 = (defpackage.ll0) r1
                    defpackage.opd.throwOnFailure(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1b:
                    defpackage.opd.throwOnFailure(r5)
                    java.lang.Object r5 = r4.b
                    ll0 r5 = (defpackage.ll0) r5
                    r1 = r5
                L23:
                    ckc r5 = defpackage.ckc.Initial
                    r4.b = r1
                    r4.a = r2
                    java.lang.Object r5 = r1.awaitPointerEvent(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    akc r5 = (defpackage.akc) r5
                    android.view.MotionEvent r5 = r5.getMotionEvent$ui_release()
                    if (r5 == 0) goto L23
                    gm6<android.view.MotionEvent, u1h> r3 = r4.c
                    r3.invoke(r5)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: clc.a.C0223a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super MotionEvent, u1h> gm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                zkcVar.setInterceptOutOfBoundsChildEvents(true);
                C0223a c0223a = new C0223a(this.c, null);
                this.a = 1;
                if (zkcVar.awaitPointerEventScope(c0223a, this) == coroutine_suspended) {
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

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter_androidKt\n*L\n1#1,178:1\n74#2,4:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ rld a;
        public final /* synthetic */ gm6 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(rld rldVar, gm6 gm6Var) {
            super(1);
            this.a = rldVar;
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("pointerInteropFilter");
            ms7Var.getProperties().set("requestDisallowInterceptTouchEvent", this.a);
            ms7Var.getProperties().set("onTouchEvent", this.b);
        }
    }

    @p9f({"SMAP\nPointerInteropFilter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter_androidKt$pointerInteropFilter$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,352:1\n1223#2,6:353\n*S KotlinDebug\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter_androidKt$pointerInteropFilter$2\n*L\n79#1:353,6\n*E\n"})
    public static final class c extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ gm6<MotionEvent, Boolean> a;
        public final /* synthetic */ rld b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(gm6<? super MotionEvent, Boolean> gm6Var, rld rldVar) {
            super(3);
            this.a = gm6Var;
            this.b = rldVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(374375707);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(374375707, i, -1, "androidx.compose.ui.input.pointer.pointerInteropFilter.<anonymous> (PointerInteropFilter.android.kt:78)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new blc();
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            blc blcVar = (blc) objRememberedValue;
            blcVar.setOnTouchEvent(this.a);
            blcVar.setRequestDisallowInterceptTouchEvent(this.b);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return blcVar;
        }
    }

    public static final class d extends ah8 implements gm6<MotionEvent, Boolean> {
        public final /* synthetic */ AndroidViewHolder a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AndroidViewHolder androidViewHolder) {
            super(1);
            this.a = androidViewHolder;
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza MotionEvent motionEvent) {
            boolean zDispatchTouchEvent;
            switch (motionEvent.getActionMasked()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    zDispatchTouchEvent = this.a.dispatchTouchEvent(motionEvent);
                    break;
                default:
                    zDispatchTouchEvent = this.a.dispatchGenericMotionEvent(motionEvent);
                    break;
            }
            return Boolean.valueOf(zDispatchTouchEvent);
        }
    }

    @dza
    @o55
    public static final e motionEventSpy(@dza e eVar, @dza gm6<? super MotionEvent, u1h> gm6Var) {
        return zrf.pointerInput(eVar, gm6Var, new a(gm6Var, null));
    }

    @dza
    @o55
    public static final e pointerInteropFilter(@dza e eVar, @dza AndroidViewHolder androidViewHolder) {
        blc blcVar = new blc();
        blcVar.setOnTouchEvent(new d(androidViewHolder));
        rld rldVar = new rld();
        blcVar.setRequestDisallowInterceptTouchEvent(rldVar);
        androidViewHolder.setOnRequestDisallowInterceptTouchEvent$ui_release(rldVar);
        return eVar.then(blcVar);
    }

    public static /* synthetic */ e pointerInteropFilter$default(e eVar, rld rldVar, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            rldVar = null;
        }
        return pointerInteropFilter(eVar, rldVar, gm6Var);
    }

    @dza
    @o55
    public static final e pointerInteropFilter(@dza e eVar, @k1b rld rldVar, @dza gm6<? super MotionEvent, Boolean> gm6Var) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new b(rldVar, gm6Var) : js7.getNoInspectorInfo(), new c(gm6Var, rldVar));
    }
}
