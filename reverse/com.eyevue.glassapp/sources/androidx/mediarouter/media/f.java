package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.os.Bundle;
import defpackage.kya;
import defpackage.l1b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final String c = "controlCategories";
    public static final f d = new f(new Bundle(), null);
    public final Bundle a;
    public List<String> b;

    public static final class a {
        public ArrayList<String> a;

        public a() {
        }

        @kya
        public a addControlCategories(@kya Collection<String> collection) {
            if (collection == null) {
                throw new IllegalArgumentException("categories must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator<String> it = collection.iterator();
                while (it.hasNext()) {
                    addControlCategory(it.next());
                }
            }
            return this;
        }

        @kya
        public a addControlCategory(@kya String str) {
            if (str == null) {
                throw new IllegalArgumentException("category must not be null");
            }
            if (this.a == null) {
                this.a = new ArrayList<>();
            }
            if (!this.a.contains(str)) {
                this.a.add(str);
            }
            return this;
        }

        @kya
        public a addSelector(@kya f fVar) {
            if (fVar == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            addControlCategories(fVar.getControlCategories());
            return this;
        }

        @kya
        public f build() {
            if (this.a == null) {
                return f.d;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(f.c, this.a);
            return new f(bundle, this.a);
        }

        public a(@kya f fVar) {
            if (fVar == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            fVar.a();
            if (fVar.b.isEmpty()) {
                return;
            }
            this.a = new ArrayList<>(fVar.b);
        }
    }

    public f(Bundle bundle, List<String> list) {
        this.a = bundle;
        this.b = list;
    }

    public static f fromBundle(@l1b Bundle bundle) {
        if (bundle != null) {
            return new f(bundle, null);
        }
        return null;
    }

    public void a() {
        if (this.b == null) {
            ArrayList<String> stringArrayList = this.a.getStringArrayList(c);
            this.b = stringArrayList;
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                this.b = Collections.emptyList();
            }
        }
    }

    public Bundle asBundle() {
        return this.a;
    }

    public boolean contains(f fVar) {
        if (fVar == null) {
            return false;
        }
        a();
        fVar.a();
        return this.b.containsAll(fVar.b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        a();
        fVar.a();
        return this.b.equals(fVar.b);
    }

    public List<String> getControlCategories() {
        a();
        return this.b;
    }

    public boolean hasControlCategory(String str) {
        if (str != null) {
            a();
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                if (this.b.get(i).equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        a();
        return this.b.hashCode();
    }

    public boolean isEmpty() {
        a();
        return this.b.isEmpty();
    }

    public boolean isValid() {
        a();
        return !this.b.contains(null);
    }

    public boolean matchesControlFilters(List<IntentFilter> list) {
        if (list != null) {
            a();
            int size = this.b.size();
            if (size != 0) {
                int size2 = list.size();
                for (int i = 0; i < size2; i++) {
                    IntentFilter intentFilter = list.get(i);
                    if (intentFilter != null) {
                        for (int i2 = 0; i2 < size; i2++) {
                            if (intentFilter.hasCategory(this.b.get(i2))) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public String toString() {
        return "MediaRouteSelector{ controlCategories=" + Arrays.toString(getControlCategories().toArray()) + " }";
    }
}
