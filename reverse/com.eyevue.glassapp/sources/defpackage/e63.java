package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e63 {

    @dza
    public final Map<b<?>, Object> a = new LinkedHashMap();

    public static final class a extends e63 {

        @dza
        public static final a b = new a();

        private a() {
        }

        @Override // defpackage.e63
        @k1b
        public <T> T get(@dza b<T> bVar) {
            t08.checkNotNullParameter(bVar, "key");
            return null;
        }
    }

    public interface b<T> {
    }

    @k1b
    public abstract <T> T get(@dza b<T> bVar);

    @dza
    public final Map<b<?>, Object> getMap$lifecycle_viewmodel_release() {
        return this.a;
    }
}
