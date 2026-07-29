package defpackage;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class yeg implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static final String L = "TooltipCompatHandler";
    public static final long M = 2500;
    public static final long N = 15000;
    public static final long Q = 3000;
    public static yeg X;
    public static yeg Y;
    public afg C;
    public boolean F;
    public boolean H;
    public final View a;
    public final CharSequence b;
    public final int c;
    public final Runnable d = new Runnable() { // from class: weg
        @Override // java.lang.Runnable
        public final void run() {
            this.a.lambda$new$0();
        }
    };
    public final Runnable e = new Runnable() { // from class: xeg
        @Override // java.lang.Runnable
        public final void run() {
            this.a.b();
        }
    };
    public int f;
    public int m;

    private yeg(View view, CharSequence charSequence) {
        this.a = view;
        this.b = charSequence;
        this.c = egh.getScaledHoverSlop(ViewConfiguration.get(view.getContext()));
        forceNextChangeSignificant();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void cancelPendingShow() {
        this.a.removeCallbacks(this.d);
    }

    private void forceNextChangeSignificant() {
        this.H = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        c(false);
    }

    private void scheduleShow() {
        this.a.postDelayed(this.d, ViewConfiguration.getLongPressTimeout());
    }

    private static void setPendingHandler(yeg yegVar) {
        yeg yegVar2 = X;
        if (yegVar2 != null) {
            yegVar2.cancelPendingShow();
        }
        X = yegVar;
        if (yegVar != null) {
            yegVar.scheduleShow();
        }
    }

    public static void setTooltipText(View view, CharSequence charSequence) {
        yeg yegVar = X;
        if (yegVar != null && yegVar.a == view) {
            setPendingHandler(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new yeg(view, charSequence);
            return;
        }
        yeg yegVar2 = Y;
        if (yegVar2 != null && yegVar2.a == view) {
            yegVar2.b();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean updateAnchorPos(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.H && Math.abs(x - this.f) <= this.c && Math.abs(y - this.m) <= this.c) {
            return false;
        }
        this.f = x;
        this.m = y;
        this.H = false;
        return true;
    }

    public void b() {
        if (Y == this) {
            Y = null;
            afg afgVar = this.C;
            if (afgVar != null) {
                afgVar.a();
                this.C = null;
                forceNextChangeSignificant();
                this.a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e(L, "sActiveHandler.mPopup == null");
            }
        }
        if (X == this) {
            setPendingHandler(null);
        }
        this.a.removeCallbacks(this.e);
    }

    public void c(boolean z) {
        long longPressTimeout;
        long j;
        long j2;
        if (vfh.isAttachedToWindow(this.a)) {
            setPendingHandler(null);
            yeg yegVar = Y;
            if (yegVar != null) {
                yegVar.b();
            }
            Y = this;
            this.F = z;
            afg afgVar = new afg(this.a.getContext());
            this.C = afgVar;
            afgVar.c(this.a, this.f, this.m, this.F, this.b);
            this.a.addOnAttachStateChangeListener(this);
            if (this.F) {
                j2 = M;
            } else {
                if ((vfh.getWindowSystemUiVisibility(this.a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            this.a.removeCallbacks(this.e);
            this.a.postDelayed(this.e, j2);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.C != null && this.F) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                forceNextChangeSignificant();
                b();
            }
        } else if (this.a.isEnabled() && this.C == null && updateAnchorPos(motionEvent)) {
            setPendingHandler(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f = view.getWidth() / 2;
        this.m = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
