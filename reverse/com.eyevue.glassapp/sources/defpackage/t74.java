package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class t74 implements o74.a {
    public final long c;
    public final c d;

    public class a implements c {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // t74.c
        public File getCacheDirectory() {
            return new File(this.a);
        }
    }

    public class b implements c {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // t74.c
        public File getCacheDirectory() {
            return new File(this.a, this.b);
        }
    }

    public interface c {
        File getCacheDirectory();
    }

    public t74(String str, long j) {
        this(new a(str), j);
    }

    @Override // o74.a
    public o74 build() {
        File cacheDirectory = this.d.getCacheDirectory();
        if (cacheDirectory == null) {
            return null;
        }
        if (cacheDirectory.isDirectory() || cacheDirectory.mkdirs()) {
            return u74.create(cacheDirectory, this.c);
        }
        return null;
    }

    public t74(String str, String str2, long j) {
        this(new b(str, str2), j);
    }

    public t74(c cVar, long j) {
        this.c = j;
        this.d = cVar;
    }
}
