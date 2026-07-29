package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes3.dex */
public class x54 {
    public final Context a;
    public final y54 b;
    public final b c;
    public final a d;

    @l1b
    public VelocityTracker e;
    public float f;
    public int g;
    public int h;
    public int i;
    public final int[] j;

    @mkh
    public interface a {
        float getCurrentVelocity(VelocityTracker velocityTracker, MotionEvent motionEvent, int i);
    }

    @mkh
    public interface b {
        void calculateFlingVelocityThresholds(Context context, int[] iArr, MotionEvent motionEvent, int i);
    }

    public x54(@kya Context context, @kya y54 y54Var) {
        this(context, y54Var, new b() { // from class: v54
            @Override // x54.b
            public final void calculateFlingVelocityThresholds(Context context2, int[] iArr, MotionEvent motionEvent, int i) {
                x54.calculateFlingVelocityThresholds(context2, iArr, motionEvent, i);
            }
        }, new a() { // from class: w54
            @Override // x54.a
            public final float getCurrentVelocity(VelocityTracker velocityTracker, MotionEvent motionEvent, int i) {
                return x54.getCurrentVelocity(velocityTracker, motionEvent, i);
            }
        });
    }

    private boolean calculateFlingVelocityThresholds(MotionEvent motionEvent, int i) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.h == source && this.i == deviceId && this.g == i) {
            return false;
        }
        this.c.calculateFlingVelocityThresholds(this.a, this.j, motionEvent, i);
        this.h = source;
        this.i = deviceId;
        this.g = i;
        return true;
    }

    private float getCurrentVelocity(MotionEvent motionEvent, int i) {
        if (this.e == null) {
            this.e = VelocityTracker.obtain();
        }
        return this.d.getCurrentVelocity(this.e, motionEvent, i);
    }

    public void onMotionEvent(@kya MotionEvent motionEvent, int i) {
        boolean zCalculateFlingVelocityThresholds = calculateFlingVelocityThresholds(motionEvent, i);
        if (this.j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.e = null;
                return;
            }
            return;
        }
        float currentVelocity = getCurrentVelocity(motionEvent, i) * this.b.getScaledScrollFactor();
        float fSignum = Math.signum(currentVelocity);
        if (zCalculateFlingVelocityThresholds || (fSignum != Math.signum(this.f) && fSignum != 0.0f)) {
            this.b.stopDifferentialMotionFling();
        }
        float fAbs = Math.abs(currentVelocity);
        int[] iArr = this.j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i2 = iArr[1];
        float fMax = Math.max(-i2, Math.min(currentVelocity, i2));
        this.f = this.b.startDifferentialMotionFling(fMax) ? fMax : 0.0f;
    }

    @mkh
    public x54(Context context, y54 y54Var, b bVar, a aVar) {
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = new int[]{Integer.MAX_VALUE, 0};
        this.a = context;
        this.b = y54Var;
        this.c = bVar;
        this.d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float getCurrentVelocity(VelocityTracker velocityTracker, MotionEvent motionEvent, int i) {
        pch.addMovement(velocityTracker, motionEvent);
        pch.computeCurrentVelocity(velocityTracker, 1000);
        return pch.getAxisVelocity(velocityTracker, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void calculateFlingVelocityThresholds(Context context, int[] iArr, MotionEvent motionEvent, int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = egh.getScaledMinimumFlingVelocity(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
        iArr[1] = egh.getScaledMaximumFlingVelocity(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
    }
}
