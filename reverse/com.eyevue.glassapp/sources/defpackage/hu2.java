package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class hu2<T> {
    public static final String f = u59.tagWithPrefix("ConstraintTracker");
    public final pyf a;
    public final Context b;
    public final Object c = new Object();
    public final Set<fu2<T>> d = new LinkedHashSet();
    public T e;

    public class a implements Runnable {
        public final /* synthetic */ List a;

        public a(final List val$listenersList) {
            this.a = val$listenersList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((fu2) it.next()).onConstraintChanged(hu2.this.e);
            }
        }
    }

    public hu2(@kya Context context, @kya pyf taskExecutor) {
        this.b = context.getApplicationContext();
        this.a = taskExecutor;
    }

    public void addListener(fu2<T> listener) {
        synchronized (this.c) {
            try {
                if (this.d.add(listener)) {
                    if (this.d.size() == 1) {
                        this.e = getInitialState();
                        u59.get().debug(f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.e), new Throwable[0]);
                        startTracking();
                    }
                    listener.onConstraintChanged(this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract T getInitialState();

    public void removeListener(fu2<T> listener) {
        synchronized (this.c) {
            try {
                if (this.d.remove(listener) && this.d.isEmpty()) {
                    stopTracking();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setState(T newState) {
        synchronized (this.c) {
            try {
                T t = this.e;
                if (t != newState && (t == null || !t.equals(newState))) {
                    this.e = newState;
                    this.a.getMainThreadExecutor().execute(new a(new ArrayList(this.d)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void startTracking();

    public abstract void stopTracking();
}
