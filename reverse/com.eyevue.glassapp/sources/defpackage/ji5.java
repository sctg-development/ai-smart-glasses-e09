package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class ji5<T> implements xhf<T> {

    @dza
    public static final b d = new b(null);

    @k07("activeFilesLock")
    @dza
    public static final Set<String> e = new LinkedHashSet();

    @dza
    public static final Object f = new Object();

    @dza
    public final yie<T> a;

    @dza
    public final gm6<File, sw7> b;

    @dza
    public final dm6<File> c;

    public static final class a extends ah8 implements gm6<File, sw7> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final sw7 invoke(@dza File file) {
            t08.checkNotNullParameter(file, "it");
            return uw7.createSingleProcessCoordinator(file);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final Set<String> getActiveFiles$datastore_core_release() {
            return ji5.e;
        }

        @dza
        public final Object getActiveFilesLock$datastore_core_release() {
            return ji5.f;
        }

        private b() {
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ File a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(File file) {
            super(0);
            this.a = file;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b bVar = ji5.d;
            Object activeFilesLock$datastore_core_release = bVar.getActiveFilesLock$datastore_core_release();
            File file = this.a;
            synchronized (activeFilesLock$datastore_core_release) {
                bVar.getActiveFiles$datastore_core_release().remove(file.getAbsolutePath());
                u1h u1hVar = u1h.a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ji5(@dza yie<T> yieVar, @dza gm6<? super File, ? extends sw7> gm6Var, @dza dm6<? extends File> dm6Var) {
        t08.checkNotNullParameter(yieVar, "serializer");
        t08.checkNotNullParameter(gm6Var, "coordinatorProducer");
        t08.checkNotNullParameter(dm6Var, "produceFile");
        this.a = yieVar;
        this.b = gm6Var;
        this.c = dm6Var;
    }

    @Override // defpackage.xhf
    @dza
    public yhf<T> createConnection() throws IOException {
        File canonicalFile = this.c.invoke().getCanonicalFile();
        synchronized (f) {
            String absolutePath = canonicalFile.getAbsolutePath();
            Set<String> set = e;
            if (set.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            t08.checkNotNullExpressionValue(absolutePath, "path");
            set.add(absolutePath);
        }
        t08.checkNotNullExpressionValue(canonicalFile, "file");
        return new ki5(canonicalFile, this.a, this.b.invoke(canonicalFile), new c(canonicalFile));
    }

    public /* synthetic */ ji5(yie yieVar, gm6 gm6Var, dm6 dm6Var, int i, oo3 oo3Var) {
        this(yieVar, (i & 2) != 0 ? a.a : gm6Var, dm6Var);
    }
}
