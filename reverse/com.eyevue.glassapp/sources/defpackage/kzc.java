package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class kzc {
    public final Map<Class<?>, z2b<?>> a;
    public final Map<Class<?>, kah<?>> b;
    public final z2b<Object> c;

    public kzc(Map<Class<?>, z2b<?>> map, Map<Class<?>, kah<?>> map2, z2b<Object> z2bVar) {
        this.a = map;
        this.b = map2;
        this.c = z2bVar;
    }

    public static a builder() {
        return new a();
    }

    public void encode(@kya Object obj, @kya OutputStream outputStream) throws IOException {
        new izc(outputStream, this.a, this.b, this.c).h(obj);
    }

    public static final class a implements gt4<a> {
        public static final z2b<Object> d = new z2b() { // from class: jzc
            @Override // defpackage.dt4
            public final void encode(Object obj, a3b a3bVar) throws IOException {
                kzc.a.lambda$static$0(obj, a3bVar);
            }
        };
        public final Map<Class<?>, z2b<?>> a = new HashMap();
        public final Map<Class<?>, kah<?>> b = new HashMap();
        public z2b<Object> c = d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$static$0(Object obj, a3b a3bVar) throws IOException {
            throw new lt4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public kzc build() {
            return new kzc(new HashMap(this.a), new HashMap(this.b), this.c);
        }

        @kya
        public a configureWith(@kya uq2 uq2Var) {
            uq2Var.configure(this);
            return this;
        }

        @kya
        public a registerFallbackEncoder(@kya z2b<Object> z2bVar) {
            this.c = z2bVar;
            return this;
        }

        @Override // defpackage.gt4
        @kya
        public <U> a registerEncoder(@kya Class<U> cls, @kya z2b<? super U> z2bVar) {
            this.a.put(cls, z2bVar);
            this.b.remove(cls);
            return this;
        }

        @Override // defpackage.gt4
        @kya
        public <U> a registerEncoder(@kya Class<U> cls, @kya kah<? super U> kahVar) {
            this.b.put(cls, kahVar);
            this.a.remove(cls);
            return this;
        }
    }

    @kya
    public byte[] encode(@kya Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encode(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
