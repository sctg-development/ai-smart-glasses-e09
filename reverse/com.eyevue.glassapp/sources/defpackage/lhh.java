package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nViewModelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelImpl\n+ 2 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n+ 3 SynchronizedObject.jvm.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObject_jvmKt\n*L\n1#1,136:1\n36#2,2:137\n36#2,2:140\n36#2,2:143\n36#2,2:146\n23#3:139\n23#3:142\n23#3:145\n23#3:148\n*S KotlinDebug\n*F\n+ 1 ViewModelImpl.kt\nandroidx/lifecycle/viewmodel/internal/ViewModelImpl\n*L\n83#1:137,2\n106#1:140,2\n120#1:143,2\n126#1:146,2\n83#1:139\n106#1:142\n120#1:145\n126#1:148\n*E\n"})
public final class lhh {

    @dza
    public final ftf a;

    @dza
    public final Map<String, AutoCloseable> b;

    @dza
    public final Set<AutoCloseable> c;
    public volatile boolean d;

    public lhh() {
        this.a = new ftf();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeWithRuntimeException(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final void addCloseable(@dza String str, @dza AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(autoCloseable, "closeable");
        if (this.d) {
            closeWithRuntimeException(autoCloseable);
            return;
        }
        synchronized (this.a) {
            autoCloseable2 = (AutoCloseable) this.b.put(str, autoCloseable);
        }
        closeWithRuntimeException(autoCloseable2);
    }

    @be9
    public final void clear() {
        if (this.d) {
            return;
        }
        this.d = true;
        synchronized (this.a) {
            try {
                Iterator it = this.b.values().iterator();
                while (it.hasNext()) {
                    closeWithRuntimeException((AutoCloseable) it.next());
                }
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    closeWithRuntimeException((AutoCloseable) it2.next());
                }
                this.c.clear();
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @k1b
    public final <T extends AutoCloseable> T getCloseable(@dza String str) {
        T t;
        t08.checkNotNullParameter(str, "key");
        synchronized (this.a) {
            t = (T) this.b.get(str);
        }
        return t;
    }

    public lhh(@dza r13 r13Var) {
        t08.checkNotNullParameter(r13Var, "viewModelScope");
        this.a = new ftf();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashSet();
        addCloseable(f32.a, f32.asCloseable(r13Var));
    }

    public final void addCloseable(@dza AutoCloseable autoCloseable) {
        t08.checkNotNullParameter(autoCloseable, "closeable");
        if (this.d) {
            closeWithRuntimeException(autoCloseable);
            return;
        }
        synchronized (this.a) {
            this.c.add(autoCloseable);
            u1h u1hVar = u1h.a;
        }
    }

    public lhh(@dza AutoCloseable... autoCloseableArr) {
        t08.checkNotNullParameter(autoCloseableArr, "closeables");
        this.a = new ftf();
        this.b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.c = linkedHashSet;
        y82.addAll(linkedHashSet, autoCloseableArr);
    }

    public lhh(@dza r13 r13Var, @dza AutoCloseable... autoCloseableArr) {
        t08.checkNotNullParameter(r13Var, "viewModelScope");
        t08.checkNotNullParameter(autoCloseableArr, "closeables");
        this.a = new ftf();
        this.b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.c = linkedHashSet;
        addCloseable(f32.a, f32.asCloseable(r13Var));
        y82.addAll(linkedHashSet, autoCloseableArr);
    }
}
