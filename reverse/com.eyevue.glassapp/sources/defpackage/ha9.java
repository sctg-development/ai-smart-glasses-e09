package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class ha9 {

    @l1b
    public final ib9 a;

    @l1b
    public final hb9 b;
    public final boolean c;

    public static final class b {

        @l1b
        public ib9 a;

        @l1b
        public hb9 b;
        public boolean c = false;

        public class a implements hb9 {
            public final /* synthetic */ File a;

            public a(File file) {
                this.a = file;
            }

            @Override // defpackage.hb9
            @kya
            public File getCacheDir() {
                if (this.a.isDirectory()) {
                    return this.a;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        /* JADX INFO: renamed from: ha9$b$b, reason: collision with other inner class name */
        public class C0397b implements hb9 {
            public final /* synthetic */ hb9 a;

            public C0397b(hb9 hb9Var) {
                this.a = hb9Var;
            }

            @Override // defpackage.hb9
            @kya
            public File getCacheDir() {
                File cacheDir = this.a.getCacheDir();
                if (cacheDir.isDirectory()) {
                    return cacheDir;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        @kya
        public ha9 build() {
            return new ha9(this.a, this.b, this.c);
        }

        @kya
        public b setEnableSystraceMarkers(boolean z) {
            this.c = z;
            return this;
        }

        @kya
        public b setNetworkCacheDir(@kya File file) {
            if (this.b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.b = new a(file);
            return this;
        }

        @kya
        public b setNetworkCacheProvider(@kya hb9 hb9Var) {
            if (this.b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.b = new C0397b(hb9Var);
            return this;
        }

        @kya
        public b setNetworkFetcher(@kya ib9 ib9Var) {
            this.a = ib9Var;
            return this;
        }
    }

    private ha9(@l1b ib9 ib9Var, @l1b hb9 hb9Var, boolean z) {
        this.a = ib9Var;
        this.b = hb9Var;
        this.c = z;
    }
}
