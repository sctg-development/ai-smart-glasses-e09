package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class xfg {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = 8;

    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static abstract class b implements View.OnTouchListener {
        public static final int L = 0;
        public static final int M = 1;
        public static final int N = 2;
        public static final int Q = 1000;
        public VelocityTracker C;
        public int F;
        public int H;
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int m;

        public b() {
            resetTouch(-1, -1);
        }

        private void resetTouch(int i, int i2) {
            this.b = i;
            this.c = i2;
            this.d = i;
            this.e = i2;
            this.f = 0;
            this.m = 0;
            VelocityTracker velocityTracker = this.C;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        public abstract boolean onDown(View view, int i, int i2, MotionEvent motionEvent);

        public abstract boolean onMove(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, MotionEvent motionEvent);

        public abstract boolean onStop(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, MotionEvent motionEvent);

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (this.a == 0) {
                this.a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            }
            if (this.F == 0) {
                this.F = ViewConfiguration.get(view.getContext()).getScaledMaximumFlingVelocity();
            }
            if (this.H == 0) {
                this.H = ViewConfiguration.get(view.getContext()).getScaledMinimumFlingVelocity();
            }
            if (this.C == null) {
                this.C = VelocityTracker.obtain();
            }
            this.C.addMovement(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                return onUtilsDown(view, motionEvent);
            }
            if (action != 1) {
                if (action == 2) {
                    return onUtilsMove(view, motionEvent);
                }
                if (action != 3) {
                    return false;
                }
            }
            return onUtilsStop(view, motionEvent);
        }

        public boolean onUtilsDown(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            resetTouch(rawX, rawY);
            view.setPressed(true);
            return onDown(view, rawX, rawY, motionEvent);
        }

        public boolean onUtilsMove(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            if (this.b == -1) {
                resetTouch(rawX, rawY);
                view.setPressed(true);
            }
            if (this.f != 1) {
                if (Math.abs(rawX - this.d) < this.a && Math.abs(rawY - this.e) < this.a) {
                    return true;
                }
                this.f = 1;
                if (Math.abs(rawX - this.d) >= Math.abs(rawY - this.e)) {
                    if (rawX - this.d < 0) {
                        this.m = 1;
                    } else {
                        this.m = 4;
                    }
                } else if (rawY - this.e < 0) {
                    this.m = 2;
                } else {
                    this.m = 8;
                }
            }
            boolean zOnMove = onMove(view, this.m, rawX, rawY, rawX - this.d, rawY - this.e, rawX - this.b, rawY - this.c, motionEvent);
            this.d = rawX;
            this.e = rawY;
            return zOnMove;
        }

        public boolean onUtilsStop(View view, MotionEvent motionEvent) {
            int i;
            int i2;
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            VelocityTracker velocityTracker = this.C;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.F);
                int xVelocity = (int) this.C.getXVelocity();
                int yVelocity = (int) this.C.getYVelocity();
                this.C.recycle();
                if (Math.abs(xVelocity) < this.H) {
                    xVelocity = 0;
                }
                if (Math.abs(yVelocity) < this.H) {
                    yVelocity = 0;
                }
                this.C = null;
                i = xVelocity;
                i2 = yVelocity;
            } else {
                i = 0;
                i2 = 0;
            }
            view.setPressed(false);
            boolean zOnStop = onStop(view, this.m, rawX, rawY, rawX - this.b, rawY - this.c, i, i2, motionEvent);
            if (motionEvent.getAction() == 1 && this.f == 0) {
                if (motionEvent.getEventTime() - motionEvent.getDownTime() <= 1000) {
                    view.performClick();
                } else {
                    view.performLongClick();
                }
            }
            resetTouch(-1, -1);
            return zOnStop;
        }
    }

    private xfg() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void setOnTouchListener(View view, b bVar) {
        if (view == null || bVar == null) {
            return;
        }
        view.setOnTouchListener(bVar);
    }
}
