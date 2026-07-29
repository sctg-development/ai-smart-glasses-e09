package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import okio.FileSystem;
import okio.Path;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nOkioStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioStorage\n+ 2 Atomic.jvm.kt\nandroidx/datastore/core/okio/Synchronizer\n*L\n1#1,230:1\n49#2,2:231\n*S KotlinDebug\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioStorage\n*L\n64#1:231,2\n*E\n"})
public final class jkb<T> implements xhf<T> {

    @dza
    public static final b f = new b(null);

    @dza
    public static final Set<String> g = new LinkedHashSet();

    @dza
    public static final mtf h = new mtf();

    @dza
    public final FileSystem a;

    @dza
    public final hkb<T> b;

    @dza
    public final wm6<Path, FileSystem, sw7> c;

    @dza
    public final dm6<Path> d;

    @dza
    public final kk8 e;

    public static final class a extends ah8 implements wm6<Path, FileSystem, sw7> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final sw7 invoke(@dza Path path, @dza FileSystem fileSystem) {
            t08.checkNotNullParameter(path, "path");
            t08.checkNotNullParameter(fileSystem, "<anonymous parameter 1>");
            return lkb.createSingleProcessCoordinator(path);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final Set<String> getActiveFiles$datastore_core_okio() {
            return jkb.g;
        }

        @dza
        public final mtf getActiveFilesLock() {
            return jkb.h;
        }

        private b() {
        }
    }

    public static final class c extends ah8 implements dm6<Path> {
        public final /* synthetic */ jkb<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(jkb<T> jkbVar) {
            super(0);
            this.a = jkbVar;
        }

        @Override // defpackage.dm6
        @dza
        public final Path invoke() {
            Path path = (Path) this.a.d.invoke();
            boolean zIsAbsolute = path.isAbsolute();
            jkb<T> jkbVar = this.a;
            if (zIsAbsolute) {
                return path.normalized();
            }
            throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + jkbVar.d + ", instead got " + path).toString());
        }
    }

    @p9f({"SMAP\nOkioStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioStorage$createConnection$2\n+ 2 Atomic.jvm.kt\nandroidx/datastore/core/okio/Synchronizer\n*L\n1#1,230:1\n49#2,2:231\n*S KotlinDebug\n*F\n+ 1 OkioStorage.kt\nandroidx/datastore/core/okio/OkioStorage$createConnection$2\n*L\n80#1:231,2\n*E\n"})
    public static final class d extends ah8 implements dm6<u1h> {
        public final /* synthetic */ jkb<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(jkb<T> jkbVar) {
            super(0);
            this.a = jkbVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b bVar = jkb.f;
            mtf activeFilesLock = bVar.getActiveFilesLock();
            jkb<T> jkbVar = this.a;
            synchronized (activeFilesLock) {
                bVar.getActiveFiles$datastore_core_okio().remove(jkbVar.getCanonicalPath().toString());
                u1h u1hVar = u1h.a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jkb(@dza FileSystem fileSystem, @dza hkb<T> hkbVar, @dza wm6<? super Path, ? super FileSystem, ? extends sw7> wm6Var, @dza dm6<Path> dm6Var) {
        t08.checkNotNullParameter(fileSystem, "fileSystem");
        t08.checkNotNullParameter(hkbVar, "serializer");
        t08.checkNotNullParameter(wm6Var, "coordinatorProducer");
        t08.checkNotNullParameter(dm6Var, "producePath");
        this.a = fileSystem;
        this.b = hkbVar;
        this.c = wm6Var;
        this.d = dm6Var;
        this.e = mm8.lazy(new c(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Path getCanonicalPath() {
        return (Path) this.e.getValue();
    }

    @Override // defpackage.xhf
    @dza
    public yhf<T> createConnection() {
        String string = getCanonicalPath().toString();
        synchronized (h) {
            Set<String> set = g;
            if (set.contains(string)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + string + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            set.add(string);
        }
        return new kkb(this.a, getCanonicalPath(), this.b, this.c.invoke(getCanonicalPath(), this.a), new d(this));
    }

    public /* synthetic */ jkb(FileSystem fileSystem, hkb hkbVar, wm6 wm6Var, dm6 dm6Var, int i, oo3 oo3Var) {
        this(fileSystem, hkbVar, (i & 4) != 0 ? a.a : wm6Var, dm6Var);
    }
}
