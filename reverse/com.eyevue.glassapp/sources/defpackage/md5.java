package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class md5 {
    public static final String a = "FactoryPools";
    public static final int b = 20;
    public static final g<Object> c = new a();

    public class a implements g<Object> {
        @Override // md5.g
        public void reset(@kya Object obj) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements d<List<T>> {
        @Override // md5.d
        @kya
        public List<T> create() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class c<T> implements g<List<T>> {
        @Override // md5.g
        public void reset(@kya List<T> list) {
            list.clear();
        }
    }

    public interface d<T> {
        T create();
    }

    public static final class e<T> implements wmc.a<T> {
        public final d<T> a;
        public final g<T> b;
        public final wmc.a<T> c;

        public e(@kya wmc.a<T> aVar, @kya d<T> dVar, @kya g<T> gVar) {
            this.c = aVar;
            this.a = dVar;
            this.b = gVar;
        }

        @Override // wmc.a
        public T acquire() {
            T tAcquire = this.c.acquire();
            if (tAcquire == null) {
                tAcquire = this.a.create();
                if (Log.isLoggable(md5.a, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Created new ");
                    sb.append(tAcquire.getClass());
                }
            }
            if (tAcquire instanceof f) {
                ((f) tAcquire).getVerifier().setRecycled(false);
            }
            return tAcquire;
        }

        @Override // wmc.a
        public boolean release(@kya T t) {
            if (t instanceof f) {
                ((f) t).getVerifier().setRecycled(true);
            }
            this.b.reset(t);
            return this.c.release(t);
        }
    }

    public interface f {
        @kya
        uff getVerifier();
    }

    public interface g<T> {
        void reset(@kya T t);
    }

    private md5() {
    }

    @kya
    private static <T extends f> wmc.a<T> build(@kya wmc.a<T> aVar, @kya d<T> dVar) {
        return build(aVar, dVar, emptyResetter());
    }

    @kya
    private static <T> g<T> emptyResetter() {
        return (g<T>) c;
    }

    @kya
    public static <T extends f> wmc.a<T> simple(int i, @kya d<T> dVar) {
        return build(new wmc.b(i), dVar);
    }

    @kya
    public static <T extends f> wmc.a<T> threadSafe(int i, @kya d<T> dVar) {
        return build(new wmc.c(i), dVar);
    }

    @kya
    public static <T> wmc.a<List<T>> threadSafeList() {
        return threadSafeList(20);
    }

    @kya
    private static <T> wmc.a<T> build(@kya wmc.a<T> aVar, @kya d<T> dVar, @kya g<T> gVar) {
        return new e(aVar, dVar, gVar);
    }

    @kya
    public static <T> wmc.a<List<T>> threadSafeList(int i) {
        return build(new wmc.c(i), new b(), new c());
    }
}
