package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class mla implements Drawable.Callback {
    public final CopyOnWriteArrayList<a> a;
    public final boolean b;

    public static final class a extends WeakReference<Drawable.Callback> {
        public a(Drawable.Callback callback) {
            super(callback);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && get() == ((a) obj).get();
        }

        public int hashCode() {
            Drawable.Callback callback = get();
            if (callback != null) {
                return callback.hashCode();
            }
            return 0;
        }
    }

    public mla() {
        this(false);
    }

    public void addView(Drawable.Callback callback) {
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            if (aVar.get() == null) {
                this.a.remove(aVar);
            }
        }
        this.a.addIfAbsent(new a(callback));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@kya Drawable drawable) {
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            Drawable.Callback callback = aVar.get();
            if (callback == null) {
                this.a.remove(aVar);
            } else if (this.b && (callback instanceof View)) {
                ((View) callback).invalidate();
            } else {
                callback.invalidateDrawable(drawable);
            }
        }
    }

    public void removeView(Drawable.Callback callback) {
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            Drawable.Callback callback2 = aVar.get();
            if (callback2 == null || callback2 == callback) {
                this.a.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@kya Drawable drawable, @kya Runnable runnable, long j) {
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            Drawable.Callback callback = aVar.get();
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            } else {
                this.a.remove(aVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@kya Drawable drawable, @kya Runnable runnable) {
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            Drawable.Callback callback = aVar.get();
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            } else {
                this.a.remove(aVar);
            }
        }
    }

    public mla(boolean z) {
        this.a = new CopyOnWriteArrayList<>();
        this.b = z;
    }
}
