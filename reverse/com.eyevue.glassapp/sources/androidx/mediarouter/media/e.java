package androidx.mediarouter.media;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.kya;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final String d = "routes";
    public static final String e = "supportsDynamicGroupRoute";
    public Bundle a;
    public final List<c> b;
    public final boolean c;

    public e(List<c> list, boolean z) {
        this.b = list == null ? Collections.emptyList() : list;
        this.c = z;
    }

    public static e fromBundle(Bundle bundle) {
        ArrayList arrayList = null;
        if (bundle == null) {
            return null;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(d);
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            int size = parcelableArrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList2.add(c.fromBundle((Bundle) parcelableArrayList.get(i)));
            }
            arrayList = arrayList2;
        }
        return new e(arrayList, bundle.getBoolean(e, false));
    }

    public Bundle asBundle() {
        Bundle bundle = this.a;
        if (bundle != null) {
            return bundle;
        }
        this.a = new Bundle();
        List<c> list = this.b;
        if (list != null && !list.isEmpty()) {
            int size = this.b.size();
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(this.b.get(i).asBundle());
            }
            this.a.putParcelableArrayList(d, arrayList);
        }
        this.a.putBoolean(e, this.c);
        return this.a;
    }

    @kya
    public List<c> getRoutes() {
        return this.b;
    }

    public boolean isValid() {
        int size = getRoutes().size();
        for (int i = 0; i < size; i++) {
            c cVar = this.b.get(i);
            if (cVar == null || !cVar.isValid()) {
                return false;
            }
        }
        return true;
    }

    public boolean supportsDynamicGroupRoute() {
        return this.c;
    }

    public String toString() {
        return "MediaRouteProviderDescriptor{ routes=" + Arrays.toString(getRoutes().toArray()) + ", isValid=" + isValid() + " }";
    }

    public static final class a {
        public List<c> a;
        public boolean b;

        public a() {
            this.b = false;
        }

        public a a(Collection<c> collection) {
            if (collection == null || collection.isEmpty()) {
                this.a = null;
            } else {
                this.a = new ArrayList(collection);
            }
            return this;
        }

        public a addRoute(c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("route must not be null");
            }
            List<c> list = this.a;
            if (list == null) {
                this.a = new ArrayList();
            } else if (list.contains(cVar)) {
                throw new IllegalArgumentException("route descriptor already added");
            }
            this.a.add(cVar);
            return this;
        }

        public a addRoutes(Collection<c> collection) {
            if (collection == null) {
                throw new IllegalArgumentException("routes must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator<c> it = collection.iterator();
                while (it.hasNext()) {
                    addRoute(it.next());
                }
            }
            return this;
        }

        public e build() {
            return new e(this.a, this.b);
        }

        public a setSupportsDynamicGroupRoute(boolean z) {
            this.b = z;
            return this;
        }

        public a(e eVar) {
            this.b = false;
            if (eVar != null) {
                this.a = eVar.b;
                this.b = eVar.c;
                return;
            }
            throw new IllegalArgumentException("descriptor must not be null");
        }
    }
}
