package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class fme {
    public final c a;
    public final File b;
    public final File c;
    public final File d;
    public final File e;
    public final File f;
    public final File g;

    public static final class b {
        public c a;
        public File b;
        public File c;
        public File d;
        public File e;
        public File f;
        public File g;

        public b h(File file) {
            this.e = file;
            return this;
        }

        public b i(File file) {
            this.b = file;
            return this;
        }

        public fme j() {
            return new fme(this);
        }

        public b k(File file) {
            this.f = file;
            return this;
        }

        public b l(File file) {
            this.c = file;
            return this;
        }

        public b m(c cVar) {
            this.a = cVar;
            return this;
        }

        public b n(File file) {
            this.g = file;
            return this;
        }

        public b o(File file) {
            this.d = file;
            return this;
        }
    }

    public static final class c {

        @l1b
        public final File a;

        @l1b
        public final t33.a b;

        public c(@l1b File file, @l1b t33.a aVar) {
            this.a = file;
            this.b = aVar;
        }

        public boolean a() {
            File file = this.a;
            return (file != null && file.exists()) || this.b != null;
        }
    }

    private fme(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
    }
}
