package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@np4
public final class boa<B> extends tg6<Class<? extends B>, B> implements bz1<B>, Serializable {
    public final Map<Class<? extends B>, B> a;

    public class a extends ug6<Class<? extends B>, B> {
        public final /* synthetic */ Map.Entry a;

        public a(final Map.Entry val$entry) {
            this.a = val$entry;
        }

        @Override // defpackage.ug6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Map.Entry<Class<? extends B>, B> m() {
            return this.a;
        }

        @Override // defpackage.ug6, java.util.Map.Entry
        @kzb
        public B setValue(@kzb B b) {
            boa.cast(getKey(), b);
            return (B) super.setValue(b);
        }
    }

    public class b extends lh6<Map.Entry<Class<? extends B>, B>> {

        public class a extends png<Map.Entry<Class<? extends B>, B>, Map.Entry<Class<? extends B>, B>> {
            public a(Iterator backingIterator) {
                super(backingIterator);
            }

            @Override // defpackage.png
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<Class<? extends B>, B> a(Map.Entry<Class<? extends B>, B> from) {
                return boa.checkedEntry(from);
            }
        }

        public b() {
        }

        @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Class<? extends B>, B>> iterator() {
            return new a(m().iterator());
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<Map.Entry<Class<? extends B>, B>> m() {
            return boa.this.m().entrySet();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return j();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) k(tArr);
        }
    }

    public static final class c<B> implements Serializable {
        private static final long serialVersionUID = 0;
        public final Map<Class<? extends B>, B> a;

        public c(Map<Class<? extends B>, B> backingMap) {
            this.a = backingMap;
        }

        public Object readResolve() {
            return boa.create(this.a);
        }
    }

    private boa(Map<Class<? extends B>, B> delegate) {
        this.a = (Map) bqc.checkNotNull(delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @vn1
    @tv1
    public static <T> T cast(Class<T> cls, @tv1 Object obj) {
        return (T) ztc.wrap(cls).cast(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <B> Map.Entry<Class<? extends B>, B> checkedEntry(final Map.Entry<Class<? extends B>, B> entry) {
        return new a(entry);
    }

    public static <B> boa<B> create() {
        return new boa<>(new HashMap());
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new c(m());
    }

    @Override // defpackage.tg6, defpackage.ch6
    /* JADX INFO: renamed from: a */
    public Map<Class<? extends B>, B> m() {
        return this.a;
    }

    @Override // defpackage.tg6, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new b();
    }

    @Override // defpackage.bz1
    @tv1
    public <T extends B> T getInstance(Class<T> cls) {
        return (T) cast(cls, get(cls));
    }

    @Override // defpackage.tg6, java.util.Map
    public void putAll(Map<? extends Class<? extends B>, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            cast((Class) entry.getKey(), entry.getValue());
        }
        super.putAll(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz1
    @vn1
    @tv1
    public <T extends B> T putInstance(Class<T> cls, @kzb T t) {
        return (T) cast(cls, put((Class<? extends T>) cls, t));
    }

    public static <B> boa<B> create(Map<Class<? extends B>, B> backingMap) {
        return new boa<>(backingMap);
    }

    @Override // defpackage.tg6, java.util.Map
    @vn1
    @tv1
    public B put(Class<? extends B> cls, @kzb B b2) {
        cast(cls, b2);
        return (B) super.put(cls, b2);
    }
}
