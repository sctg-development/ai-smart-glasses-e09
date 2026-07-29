package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@o55
public final class blc implements vkc {
    public static final int e = 0;
    public gm6<? super MotionEvent, Boolean> a;

    @k1b
    public rld b;
    public boolean c;

    @dza
    public final ukc d = new b();

    public enum a {
        Unknown,
        Dispatching,
        NotDispatching
    }

    @p9f({"SMAP\nPointerInteropFilter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,352:1\n101#2,2:353\n33#2,6:355\n103#2:361\n86#2,2:362\n33#2,6:364\n88#2:370\n101#2,2:371\n33#2,6:373\n103#2:379\n33#2,6:380\n*S KotlinDebug\n*F\n+ 1 PointerInteropFilter.android.kt\nandroidx/compose/ui/input/pointer/PointerInteropFilter$pointerInputFilter$1\n*L\n223#1:353,2\n223#1:355,6\n223#1:361\n238#1:362,2\n238#1:364,6\n238#1:370\n280#1:371,2\n280#1:373,6\n280#1:379\n314#1:380,6\n*E\n"})
    public static final class b extends ukc {

        @dza
        public a d = a.Unknown;

        public static final class a extends ah8 implements gm6<MotionEvent, u1h> {
            public final /* synthetic */ blc a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(blc blcVar) {
                super(1);
                this.a = blcVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(MotionEvent motionEvent) {
                invoke2(motionEvent);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza MotionEvent motionEvent) {
                this.a.getOnTouchEvent().invoke(motionEvent);
            }
        }

        /* JADX INFO: renamed from: blc$b$b, reason: collision with other inner class name */
        public static final class C0205b extends ah8 implements gm6<MotionEvent, u1h> {
            public final /* synthetic */ blc b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0205b(blc blcVar) {
                super(1);
                this.b = blcVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(MotionEvent motionEvent) {
                invoke2(motionEvent);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    this.b.getOnTouchEvent().invoke(motionEvent);
                } else {
                    b.this.d = this.b.getOnTouchEvent().invoke(motionEvent).booleanValue() ? a.Dispatching : a.NotDispatching;
                }
            }
        }

        public static final class c extends ah8 implements gm6<MotionEvent, u1h> {
            public final /* synthetic */ blc a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(blc blcVar) {
                super(1);
                this.a = blcVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(MotionEvent motionEvent) {
                invoke2(motionEvent);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza MotionEvent motionEvent) {
                this.a.getOnTouchEvent().invoke(motionEvent);
            }
        }

        public b() {
        }

        private final void dispatchToView(akc akcVar) {
            List<okc> changes = akcVar.getChanges();
            int size = changes.size();
            for (int i = 0; i < size; i++) {
                if (changes.get(i).isConsumed()) {
                    if (this.d == a.Dispatching) {
                        ri8 layoutCoordinates$ui_release = getLayoutCoordinates$ui_release();
                        if (layoutCoordinates$ui_release == null) {
                            throw new IllegalStateException("layoutCoordinates not set");
                        }
                        dlc.m1455toCancelMotionEventScoped4ec7I(akcVar, layoutCoordinates$ui_release.mo1629localToRootMKHz9U(kib.b.m2915getZeroF1C5BW0()), new a(blc.this));
                    }
                    this.d = a.NotDispatching;
                    return;
                }
            }
            ri8 layoutCoordinates$ui_release2 = getLayoutCoordinates$ui_release();
            if (layoutCoordinates$ui_release2 == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            dlc.m1456toMotionEventScoped4ec7I(akcVar, layoutCoordinates$ui_release2.mo1629localToRootMKHz9U(kib.b.m2915getZeroF1C5BW0()), new C0205b(blc.this));
            if (this.d == a.Dispatching) {
                int size2 = changes.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    changes.get(i2).consume();
                }
                ry7 internalPointerEvent$ui_release = akcVar.getInternalPointerEvent$ui_release();
                if (internalPointerEvent$ui_release == null) {
                    return;
                }
                internalPointerEvent$ui_release.setSuppressMovementConsumption(!blc.this.getDisallowIntercept$ui_release());
            }
        }

        private final void reset() {
            this.d = a.Unknown;
            blc.this.setDisallowIntercept$ui_release(false);
        }

        @Override // defpackage.ukc
        public boolean getShareWithSiblings() {
            return true;
        }

        @Override // defpackage.ukc
        public void onCancel() {
            if (this.d == a.Dispatching) {
                dlc.emptyCancelMotionEventScope(SystemClock.uptimeMillis(), new c(blc.this));
                reset();
            }
        }

        @Override // defpackage.ukc
        /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
        public void mo910onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
            boolean z;
            List<okc> changes = akcVar.getChanges();
            if (blc.this.getDisallowIntercept$ui_release()) {
                z = true;
                break;
            }
            int size = changes.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                okc okcVar = changes.get(i);
                if (bkc.changedToDownIgnoreConsumed(okcVar) || bkc.changedToUpIgnoreConsumed(okcVar)) {
                    z = true;
                    break;
                }
                i++;
            }
            if (this.d != a.NotDispatching) {
                if (ckcVar == ckc.Initial && z) {
                    dispatchToView(akcVar);
                }
                if (ckcVar == ckc.Final && !z) {
                    dispatchToView(akcVar);
                }
            }
            if (ckcVar == ckc.Final) {
                int size2 = changes.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (!bkc.changedToUpIgnoreConsumed(changes.get(i2))) {
                        return;
                    }
                }
                reset();
            }
        }
    }

    public final boolean getDisallowIntercept$ui_release() {
        return this.c;
    }

    @dza
    public final gm6<MotionEvent, Boolean> getOnTouchEvent() {
        gm6 gm6Var = this.a;
        if (gm6Var != null) {
            return gm6Var;
        }
        t08.throwUninitializedPropertyAccessException("onTouchEvent");
        return null;
    }

    @Override // defpackage.vkc
    @dza
    public ukc getPointerInputFilter() {
        return this.d;
    }

    @k1b
    public final rld getRequestDisallowInterceptTouchEvent() {
        return this.b;
    }

    public final void setDisallowIntercept$ui_release(boolean z) {
        this.c = z;
    }

    public final void setOnTouchEvent(@dza gm6<? super MotionEvent, Boolean> gm6Var) {
        this.a = gm6Var;
    }

    public final void setRequestDisallowInterceptTouchEvent(@k1b rld rldVar) {
        rld rldVar2 = this.b;
        if (rldVar2 != null) {
            rldVar2.setPointerInteropFilter$ui_release(null);
        }
        this.b = rldVar;
        if (rldVar == null) {
            return;
        }
        rldVar.setPointerInteropFilter$ui_release(this);
    }
}
