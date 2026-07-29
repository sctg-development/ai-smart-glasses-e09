package defpackage;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class ww2 {
    public final Set<a> a = new HashSet();

    public static final class a {

        @kya
        public final Uri a;
        public final boolean b;

        public a(@kya Uri uri, boolean triggerForDescendants) {
            this.a = uri;
            this.b = triggerForDescendants;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || a.class != o.getClass()) {
                return false;
            }
            a aVar = (a) o;
            return this.b == aVar.b && this.a.equals(aVar.a);
        }

        @kya
        public Uri getUri() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + (this.b ? 1 : 0);
        }

        public boolean shouldTriggerForDescendants() {
            return this.b;
        }
    }

    public void add(@kya Uri uri, boolean triggerForDescendants) {
        this.a.add(new a(uri, triggerForDescendants));
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || ww2.class != o.getClass()) {
            return false;
        }
        return this.a.equals(((ww2) o).a);
    }

    @kya
    public Set<a> getTriggers() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public int size() {
        return this.a.size();
    }
}
