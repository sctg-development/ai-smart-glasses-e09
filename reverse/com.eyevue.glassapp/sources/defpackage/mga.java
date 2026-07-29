package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class mga {
    public final AtomicReference<ola> a = new AtomicReference<>();
    public final t60<ola, List<Class<?>>> b = new t60<>();

    public void clear() {
        synchronized (this.b) {
            this.b.clear();
        }
    }

    @l1b
    public List<Class<?>> get(@kya Class<?> cls, @kya Class<?> cls2, @kya Class<?> cls3) {
        List<Class<?>> list;
        ola andSet = this.a.getAndSet(null);
        if (andSet == null) {
            andSet = new ola(cls, cls2, cls3);
        } else {
            andSet.set(cls, cls2, cls3);
        }
        synchronized (this.b) {
            list = this.b.get(andSet);
        }
        this.a.set(andSet);
        return list;
    }

    public void put(@kya Class<?> cls, @kya Class<?> cls2, @kya Class<?> cls3, @kya List<Class<?>> list) {
        synchronized (this.b) {
            this.b.put(new ola(cls, cls2, cls3), list);
        }
    }
}
