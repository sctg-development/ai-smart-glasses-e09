package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class hpd implements wj2 {
    public final Set<f2d<?>> a;
    public final Set<f2d<?>> b;
    public final Set<f2d<?>> c;
    public final Set<f2d<?>> d;
    public final Set<f2d<?>> e;
    public final Set<Class<?>> f;
    public final wj2 g;

    public static class a implements q1d {
        public final Set<Class<?>> a;
        public final q1d b;

        public a(Set<Class<?>> set, q1d q1dVar) {
            this.a = set;
            this.b = q1dVar;
        }

        @Override // defpackage.q1d
        public void publish(ix4<?> ix4Var) {
            if (!this.a.contains(ix4Var.getType())) {
                throw new nz3(String.format("Attempting to publish an undeclared event %s.", ix4Var));
            }
            this.b.publish(ix4Var);
        }
    }

    public hpd(oj2<?> oj2Var, wj2 wj2Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (iz3 iz3Var : oj2Var.getDependencies()) {
            if (iz3Var.isDirectInjection()) {
                if (iz3Var.isSet()) {
                    hashSet4.add(iz3Var.getInterface());
                } else {
                    hashSet.add(iz3Var.getInterface());
                }
            } else if (iz3Var.isDeferred()) {
                hashSet3.add(iz3Var.getInterface());
            } else if (iz3Var.isSet()) {
                hashSet5.add(iz3Var.getInterface());
            } else {
                hashSet2.add(iz3Var.getInterface());
            }
        }
        if (!oj2Var.getPublishedEvents().isEmpty()) {
            hashSet.add(f2d.unqualified(q1d.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = oj2Var.getPublishedEvents();
        this.g = wj2Var;
    }

    @Override // defpackage.wj2
    public <T> T get(Class<T> cls) {
        if (!this.a.contains(f2d.unqualified(cls))) {
            throw new nz3(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.g.get(cls);
        return !cls.equals(q1d.class) ? t : (T) new a(this.f, (q1d) t);
    }

    @Override // defpackage.wj2
    public <T> aw3<T> getDeferred(Class<T> cls) {
        return getDeferred(f2d.unqualified(cls));
    }

    @Override // defpackage.wj2
    public <T> zzc<T> getProvider(Class<T> cls) {
        return getProvider(f2d.unqualified(cls));
    }

    @Override // defpackage.wj2
    public <T> Set<T> setOf(f2d<T> f2dVar) {
        if (this.d.contains(f2dVar)) {
            return this.g.setOf(f2dVar);
        }
        throw new nz3(String.format("Attempting to request an undeclared dependency Set<%s>.", f2dVar));
    }

    @Override // defpackage.wj2
    public <T> zzc<Set<T>> setOfProvider(Class<T> cls) {
        return setOfProvider(f2d.unqualified(cls));
    }

    @Override // defpackage.wj2
    public <T> aw3<T> getDeferred(f2d<T> f2dVar) {
        if (this.c.contains(f2dVar)) {
            return this.g.getDeferred(f2dVar);
        }
        throw new nz3(String.format("Attempting to request an undeclared dependency Deferred<%s>.", f2dVar));
    }

    @Override // defpackage.wj2
    public <T> zzc<T> getProvider(f2d<T> f2dVar) {
        if (this.b.contains(f2dVar)) {
            return this.g.getProvider(f2dVar);
        }
        throw new nz3(String.format("Attempting to request an undeclared dependency Provider<%s>.", f2dVar));
    }

    @Override // defpackage.wj2
    public <T> zzc<Set<T>> setOfProvider(f2d<T> f2dVar) {
        if (this.e.contains(f2dVar)) {
            return this.g.setOfProvider(f2dVar);
        }
        throw new nz3(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", f2dVar));
    }

    @Override // defpackage.wj2
    public <T> T get(f2d<T> f2dVar) {
        if (this.a.contains(f2dVar)) {
            return (T) this.g.get(f2dVar);
        }
        throw new nz3(String.format("Attempting to request an undeclared dependency %s.", f2dVar));
    }
}
