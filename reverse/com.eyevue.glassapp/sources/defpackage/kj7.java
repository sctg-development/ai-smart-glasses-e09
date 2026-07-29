package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class kj7 {
    public static final int b = 8;

    @dza
    public final HashMap<b, WeakReference<a>> a = new HashMap<>();

    @ddf(parameters = 1)
    public static final class a {
        public static final int c = 0;

        @dza
        public final jj7 a;
        public final int b;

        public a(@dza jj7 jj7Var, int i) {
            this.a = jj7Var;
            this.b = i;
        }

        public static /* synthetic */ a copy$default(a aVar, jj7 jj7Var, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                jj7Var = aVar.a;
            }
            if ((i2 & 2) != 0) {
                i = aVar.b;
            }
            return aVar.copy(jj7Var, i);
        }

        @dza
        public final jj7 component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        @dza
        public final a copy(@dza jj7 jj7Var, int i) {
            return new a(jj7Var, i);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(this.a, aVar.a) && this.b == aVar.b;
        }

        public final int getConfigFlags() {
            return this.b;
        }

        @dza
        public final jj7 getImageVector() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
        }

        @dza
        public String toString() {
            return "ImageVectorEntry(imageVector=" + this.a + ", configFlags=" + this.b + ')';
        }
    }

    @ddf(parameters = 0)
    public static final class b {
        public static final int c = 8;

        @dza
        public final Resources.Theme a;
        public final int b;

        public b(@dza Resources.Theme theme, int i) {
            this.a = theme;
            this.b = i;
        }

        public static /* synthetic */ b copy$default(b bVar, Resources.Theme theme, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                theme = bVar.a;
            }
            if ((i2 & 2) != 0) {
                i = bVar.b;
            }
            return bVar.copy(theme, i);
        }

        @dza
        public final Resources.Theme component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        @dza
        public final b copy(@dza Resources.Theme theme, int i) {
            return new b(theme, i);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t08.areEqual(this.a, bVar.a) && this.b == bVar.b;
        }

        public final int getId() {
            return this.b;
        }

        @dza
        public final Resources.Theme getTheme() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
        }

        @dza
        public String toString() {
            return "Key(theme=" + this.a + ", id=" + this.b + ')';
        }
    }

    public final void clear() {
        this.a.clear();
    }

    @k1b
    public final a get(@dza b bVar) {
        WeakReference<a> weakReference = this.a.get(bVar);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void prune(int i) {
        Iterator<Map.Entry<b, WeakReference<a>>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            a aVar = it.next().getValue().get();
            if (aVar == null || Configuration.needNewResources(i, aVar.getConfigFlags())) {
                it.remove();
            }
        }
    }

    public final void set(@dza b bVar, @dza a aVar) {
        this.a.put(bVar, new WeakReference<>(aVar));
    }
}
