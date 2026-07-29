package defpackage;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public abstract class mc<I, O> {

    public static final class a<T> {
        public final T a;

        public a(T t) {
            this.a = t;
        }

        public final T getValue() {
            return this.a;
        }
    }

    @dza
    public abstract Intent createIntent(@dza Context context, I i);

    @k1b
    public a<O> getSynchronousResult(@dza Context context, I i) {
        t08.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract O parseResult(int i, @k1b Intent intent);
}
