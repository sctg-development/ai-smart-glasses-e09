package com.bumptech.glide.load.data;

import defpackage.kya;
import defpackage.zpc;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static final com.bumptech.glide.load.data.a.InterfaceC0232a<?> b = new a();
    public final Map<Class<?>, com.bumptech.glide.load.data.a.InterfaceC0232a<?>> a = new HashMap();

    public class a implements com.bumptech.glide.load.data.a.InterfaceC0232a<Object> {
        @Override // com.bumptech.glide.load.data.a.InterfaceC0232a
        @kya
        public com.bumptech.glide.load.data.a<Object> build(@kya Object obj) {
            return new C0233b(obj);
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0232a
        @kya
        public Class<Object> getDataClass() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.b$b, reason: collision with other inner class name */
    public static final class C0233b implements com.bumptech.glide.load.data.a<Object> {
        public final Object a;

        public C0233b(@kya Object obj) {
            this.a = obj;
        }

        @Override // com.bumptech.glide.load.data.a
        public void cleanup() {
        }

        @Override // com.bumptech.glide.load.data.a
        @kya
        public Object rewindAndGet() {
            return this.a;
        }
    }

    @kya
    public synchronized <T> com.bumptech.glide.load.data.a<T> build(@kya T t) {
        com.bumptech.glide.load.data.a.InterfaceC0232a<?> interfaceC0232a;
        try {
            zpc.checkNotNull(t);
            interfaceC0232a = this.a.get(t.getClass());
            if (interfaceC0232a == null) {
                for (com.bumptech.glide.load.data.a.InterfaceC0232a<?> interfaceC0232a2 : this.a.values()) {
                    if (interfaceC0232a2.getDataClass().isAssignableFrom(t.getClass())) {
                        interfaceC0232a = interfaceC0232a2;
                        break;
                    }
                }
            }
            if (interfaceC0232a == null) {
                interfaceC0232a = b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (com.bumptech.glide.load.data.a<T>) interfaceC0232a.build(t);
    }

    public synchronized void register(@kya com.bumptech.glide.load.data.a.InterfaceC0232a<?> interfaceC0232a) {
        this.a.put(interfaceC0232a.getDataClass(), interfaceC0232a);
    }
}
