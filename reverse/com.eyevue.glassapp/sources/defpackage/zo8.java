package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class zo8<T> implements zzc<Set<T>> {
    public volatile Set<T> b = null;
    public volatile Set<zzc<T>> a = Collections.newSetFromMap(new ConcurrentHashMap());

    public zo8(Collection<zzc<T>> collection) {
        this.a.addAll(collection);
    }

    public static zo8<?> b(Collection<zzc<?>> collection) {
        return new zo8<>((Set) collection);
    }

    private synchronized void updateSet() {
        try {
            Iterator<zzc<T>> it = this.a.iterator();
            while (it.hasNext()) {
                this.b.add(it.next().get());
            }
            this.a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(zzc<T> zzcVar) {
        try {
            if (this.b == null) {
                this.a.add(zzcVar);
            } else {
                this.b.add(zzcVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.zzc
    public Set<T> get() {
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        this.b = Collections.newSetFromMap(new ConcurrentHashMap());
                        updateSet();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.b);
    }
}
