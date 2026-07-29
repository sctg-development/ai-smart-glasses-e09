package defpackage;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class lz8 {
    public static final kz8<?, ?, ?> c = new kz8<>(Object.class, Object.class, Object.class, Collections.singletonList(new tj3(Object.class, Object.class, Object.class, Collections.emptyList(), new z1h(), null)), null);
    public final t60<ola, kz8<?, ?, ?>> a = new t60<>();
    public final AtomicReference<ola> b = new AtomicReference<>();

    private ola getKey(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        ola andSet = this.b.getAndSet(null);
        if (andSet == null) {
            andSet = new ola();
        }
        andSet.set(cls, cls2, cls3);
        return andSet;
    }

    @l1b
    public <Data, TResource, Transcode> kz8<Data, TResource, Transcode> get(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        kz8<Data, TResource, Transcode> kz8Var;
        ola key = getKey(cls, cls2, cls3);
        synchronized (this.a) {
            kz8Var = (kz8) this.a.get(key);
        }
        this.b.set(key);
        return kz8Var;
    }

    public boolean isEmptyLoadPath(@l1b kz8<?, ?, ?> kz8Var) {
        return c.equals(kz8Var);
    }

    public void put(Class<?> cls, Class<?> cls2, Class<?> cls3, @l1b kz8<?, ?, ?> kz8Var) {
        synchronized (this.a) {
            t60<ola, kz8<?, ?, ?>> t60Var = this.a;
            ola olaVar = new ola(cls, cls2, cls3);
            if (kz8Var == null) {
                kz8Var = c;
            }
            t60Var.put(olaVar, kz8Var);
        }
    }
}
