package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ymg {
    public final List<a<?, ?>> a = new ArrayList();

    public static final class a<Z, R> {
        public final Class<Z> a;
        public final Class<R> b;
        public final sod<Z, R> c;

        public a(@kya Class<Z> cls, @kya Class<R> cls2, @kya sod<Z, R> sodVar) {
            this.a = cls;
            this.b = cls2;
            this.c = sodVar;
        }

        public boolean handles(@kya Class<?> cls, @kya Class<?> cls2) {
            return this.a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.b);
        }
    }

    @kya
    public synchronized <Z, R> sod<Z, R> get(@kya Class<Z> cls, @kya Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return z1h.get();
        }
        for (a<?, ?> aVar : this.a) {
            if (aVar.handles(cls, cls2)) {
                return (sod<Z, R>) aVar.c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @kya
    public synchronized <Z, R> List<Class<R>> getTranscodeClasses(@kya Class<Z> cls, @kya Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.a) {
            if (aVar.handles(cls, cls2) && !arrayList.contains(aVar.b)) {
                arrayList.add(aVar.b);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void register(@kya Class<Z> cls, @kya Class<R> cls2, @kya sod<Z, R> sodVar) {
        this.a.add(new a<>(cls, cls2, sodVar));
    }
}
