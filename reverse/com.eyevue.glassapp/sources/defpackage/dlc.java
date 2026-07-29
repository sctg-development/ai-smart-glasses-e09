package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class dlc {
    public static final void emptyCancelMotionEventScope(long j, @dza gm6<? super MotionEvent, u1h> gm6Var) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(0);
        gm6Var.invoke(motionEventObtain);
        motionEventObtain.recycle();
    }

    public static /* synthetic */ void emptyCancelMotionEventScope$default(long j, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            j = SystemClock.uptimeMillis();
        }
        emptyCancelMotionEventScope(j, gm6Var);
    }

    /* JADX INFO: renamed from: toCancelMotionEventScope-d-4ec7I, reason: not valid java name */
    public static final void m1455toCancelMotionEventScoped4ec7I(@dza akc akcVar, long j, @dza gm6<? super MotionEvent, u1h> gm6Var) {
        m1457toMotionEventScopeubNVwUQ(akcVar, j, gm6Var, true);
    }

    /* JADX INFO: renamed from: toMotionEventScope-d-4ec7I, reason: not valid java name */
    public static final void m1456toMotionEventScoped4ec7I(@dza akc akcVar, long j, @dza gm6<? super MotionEvent, u1h> gm6Var) {
        m1457toMotionEventScopeubNVwUQ(akcVar, j, gm6Var, false);
    }

    /* JADX INFO: renamed from: toMotionEventScope-ubNVwUQ, reason: not valid java name */
    private static final void m1457toMotionEventScopeubNVwUQ(akc akcVar, long j, gm6<? super MotionEvent, u1h> gm6Var, boolean z) {
        MotionEvent motionEvent$ui_release = akcVar.getMotionEvent$ui_release();
        if (motionEvent$ui_release == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEvent$ui_release.getAction();
        if (z) {
            motionEvent$ui_release.setAction(3);
        }
        motionEvent$ui_release.offsetLocation(-kib.m2899getXimpl(j), -kib.m2900getYimpl(j));
        gm6Var.invoke(motionEvent$ui_release);
        motionEvent$ui_release.offsetLocation(kib.m2899getXimpl(j), kib.m2900getYimpl(j));
        motionEvent$ui_release.setAction(action);
    }
}
