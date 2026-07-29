package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jrc {

    public static final class a<T> {

        @dza
        public final String a;

        public a(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            this.a = str;
        }

        public boolean equals(@k1b Object obj) {
            if (obj instanceof a) {
                return t08.areEqual(this.a, ((a) obj).a);
            }
            return false;
        }

        @dza
        public final String getName() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @dza
        public final b<T> to(T t) {
            return new b<>(this, t);
        }

        @dza
        public String toString() {
            return this.a;
        }
    }

    public static final class b<T> {

        @dza
        public final a<T> a;
        public final T b;

        public b(@dza a<T> aVar, T t) {
            t08.checkNotNullParameter(aVar, "key");
            this.a = aVar;
            this.b = t;
        }

        @dza
        public final a<T> getKey$datastore_preferences_core_release() {
            return this.a;
        }

        public final T getValue$datastore_preferences_core_release() {
            return this.b;
        }
    }

    @dza
    public abstract Map<a<?>, Object> asMap();

    public abstract <T> boolean contains(@dza a<T> aVar);

    @k1b
    public abstract <T> T get(@dza a<T> aVar);

    @dza
    public final spa toMutablePreferences() {
        return new spa(pg9.toMutableMap(asMap()), false);
    }

    @dza
    public final jrc toPreferences() {
        return new spa(pg9.toMutableMap(asMap()), true);
    }
}
