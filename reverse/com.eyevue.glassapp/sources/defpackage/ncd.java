package defpackage;

import android.os.Bundle;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class ncd implements n {

    @dza
    public static final a b = new a(null);

    @dza
    public static final String c = "classes_to_restore";

    @dza
    public static final String d = "androidx.savedstate.Restarter";

    @dza
    public final m3e a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements k3e.c {

        @dza
        public final Set<String> a;

        public b(@dza k3e k3eVar) {
            t08.checkNotNullParameter(k3eVar, "registry");
            this.a = new LinkedHashSet();
            k3eVar.registerSavedStateProvider(ncd.d, this);
        }

        public final void add(@dza String str) {
            t08.checkNotNullParameter(str, "className");
            this.a.add(str);
        }

        @Override // k3e.c
        @dza
        public Bundle saveState() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(ncd.c, new ArrayList<>(this.a));
            return bundle;
        }
    }

    public ncd(@dza m3e m3eVar) {
        t08.checkNotNullParameter(m3eVar, "owner");
        this.a = m3eVar;
    }

    private final void reflectiveNew(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, ncd.class.getClassLoader()).asSubclass(k3e.a.class);
            t08.checkNotNullExpressionValue(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    t08.checkNotNullExpressionValue(objNewInstance, "{\n                constr…wInstance()\n            }");
                    ((k3e.a) objNewInstance).onRecreated(this.a);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to instantiate " + str, e);
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("Class " + str + " wasn't found", e3);
        }
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        if (aVar != j.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        js8Var.getLifecycle().removeObserver(this);
        Bundle bundleConsumeRestoredStateForKey = this.a.getSavedStateRegistry().consumeRestoredStateForKey(d);
        if (bundleConsumeRestoredStateForKey == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleConsumeRestoredStateForKey.getStringArrayList(c);
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            reflectiveNew(it.next());
        }
    }
}
