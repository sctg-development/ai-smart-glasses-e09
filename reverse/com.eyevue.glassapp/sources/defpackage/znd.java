package defpackage;

import android.content.res.Resources;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class znd {
    public static final int b = 8;

    @dza
    public final soa<TypedValue> a = new soa<>(0, 1, null);

    public final void clear() {
        synchronized (this) {
            this.a.clear();
            u1h u1hVar = u1h.a;
        }
    }

    @dza
    public final TypedValue resolveResourcePath(@dza Resources resources, @ui4 int i) {
        TypedValue typedValue;
        synchronized (this) {
            typedValue = this.a.get(i);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i, typedValue, true);
                this.a.put(i, typedValue);
            }
        }
        return typedValue;
    }
}
