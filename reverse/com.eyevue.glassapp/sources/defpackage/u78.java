package defpackage;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public final class u78 implements gt4<u78> {
    public static final z2b<Object> e = new z2b() { // from class: r78
        @Override // defpackage.dt4
        public final void encode(Object obj, a3b a3bVar) throws IOException {
            u78.lambda$static$0(obj, a3bVar);
        }
    };
    public static final kah<String> f = new kah() { // from class: s78
        @Override // defpackage.dt4
        public final void encode(Object obj, lah lahVar) throws IOException {
            lahVar.add((String) obj);
        }
    };
    public static final kah<Boolean> g = new kah() { // from class: t78
        @Override // defpackage.dt4
        public final void encode(Object obj, lah lahVar) throws IOException {
            u78.lambda$static$2((Boolean) obj, lahVar);
        }
    };
    public static final b h = new b(null);
    public final Map<Class<?>, z2b<?>> a = new HashMap();
    public final Map<Class<?>, kah<?>> b = new HashMap();
    public z2b<Object> c = e;
    public boolean d = false;

    public static final class b implements kah<Date> {
        public static final DateFormat a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(s7h.a));
        }

        private b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // defpackage.dt4
        public void encode(@kya Date date, @kya lah lahVar) throws IOException {
            lahVar.add(a.format(date));
        }
    }

    public u78() {
        registerEncoder(String.class, (kah) f);
        registerEncoder(Boolean.class, (kah) g);
        registerEncoder(Date.class, (kah) h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Object obj, a3b a3bVar) throws IOException {
        throw new lt4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$2(Boolean bool, lah lahVar) throws IOException {
        lahVar.add(bool.booleanValue());
    }

    @kya
    public jf3 build() {
        return new a();
    }

    @kya
    public u78 configureWith(@kya uq2 uq2Var) {
        uq2Var.configure(this);
        return this;
    }

    @kya
    public u78 ignoreNullValues(boolean z) {
        this.d = z;
        return this;
    }

    @kya
    public u78 registerFallbackEncoder(@kya z2b<Object> z2bVar) {
        this.c = z2bVar;
        return this;
    }

    @Override // defpackage.gt4
    @kya
    public <T> u78 registerEncoder(@kya Class<T> cls, @kya z2b<? super T> z2bVar) {
        this.a.put(cls, z2bVar);
        this.b.remove(cls);
        return this;
    }

    public class a implements jf3 {
        public a() {
        }

        @Override // defpackage.jf3
        public void encode(@kya Object obj, @kya Writer writer) throws IOException {
            ja8 ja8Var = new ja8(writer, u78.this.a, u78.this.b, u78.this.c, u78.this.d);
            ja8Var.a(obj, false);
            ja8Var.b();
        }

        @Override // defpackage.jf3
        public String encode(@kya Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                encode(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    @Override // defpackage.gt4
    @kya
    public <T> u78 registerEncoder(@kya Class<T> cls, @kya kah<? super T> kahVar) {
        this.b.put(cls, kahVar);
        this.a.remove(cls);
        return this;
    }
}
