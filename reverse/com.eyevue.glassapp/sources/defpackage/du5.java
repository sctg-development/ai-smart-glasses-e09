package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class du5 {
    public static du5 f;
    public WindowManager a;
    public View b;
    public WeakReference<Context> c;
    public WindowManager.LayoutParams d;
    public cu5 e = cu5.getInstance();

    public class a implements View.OnTouchListener {
        public int a;
        public int b;
        public float c;
        public float d;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int action = event.getAction();
            if (action == 0) {
                this.a = du5.this.d.x;
                this.b = du5.this.d.y;
                this.c = event.getRawX();
                this.d = event.getRawY();
                return true;
            }
            if (action != 2) {
                return false;
            }
            du5.this.d.x = this.a + ((int) (event.getRawX() - this.c));
            du5.this.d.y = this.b + ((int) (event.getRawY() - this.d));
            du5.this.a.updateViewLayout(du5.this.b, du5.this.d);
            return true;
        }
    }

    private du5(Context context) {
        this.a = (WindowManager) context.getSystemService("window");
        this.c = new WeakReference<>(context);
    }

    public static synchronized du5 getInstance(Context context) {
        try {
            if (f == null) {
                f = new du5(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    public void close() {
        removeFloatingView();
        f = null;
    }

    public void createFloatingView() {
        if (this.b != null) {
            removeFloatingView();
        }
        this.b = ((LayoutInflater) this.c.get().getSystemService("layout_inflater")).inflate(this.e.getLayoutId(), (ViewGroup) null);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 40, -3);
        this.d = layoutParams;
        layoutParams.gravity = 51;
        layoutParams.x = this.e.getxPosition();
        this.d.y = this.e.getyPosition();
        this.a.addView(this.b, this.d);
        setFloatingViewVisibility();
        setDraggable();
    }

    public void removeFloatingView() {
        View view = this.b;
        if (view != null) {
            this.a.removeView(view);
            this.b = null;
        }
    }

    public void setDraggable() {
        if (this.b != null) {
            if (this.e.getDrag().booleanValue()) {
                this.b.setOnTouchListener(new a());
            } else {
                this.b.setOnTouchListener(null);
            }
        }
    }

    public void setFloatingViewVisibility() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(this.e.getVisible().booleanValue() ? 0 : 4);
        }
    }

    public void updateFloatingViewPosition() {
        if (this.b != null) {
            this.d.x = this.e.getxPosition();
            this.d.y = this.e.getyPosition();
            this.a.updateViewLayout(this.b, this.d);
        }
    }
}
