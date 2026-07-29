package com.google.firebase.firestore;

import defpackage.c09;
import defpackage.dqc;
import defpackage.i1b;
import defpackage.kya;
import defpackage.n80;
import defpackage.qqh;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public static final long f = -1;
    public static final String g = "firestore.googleapis.com";
    public static final long h = 1048576;
    public static final long i = 104857600;
    public final String a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public c09 e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.a.equals(gVar.a)) {
            return Objects.equals(this.e, gVar.e);
        }
        return false;
    }

    @i1b
    public c09 getCacheSettings() {
        return this.e;
    }

    @Deprecated
    public long getCacheSizeBytes() {
        c09 c09Var = this.e;
        if (c09Var == null) {
            return this.d;
        }
        if (c09Var instanceof m) {
            return ((m) c09Var).getSizeBytes();
        }
        j jVar = (j) c09Var;
        if (jVar.getGarbageCollectorSettings() instanceof l) {
            return ((l) jVar.getGarbageCollectorSettings()).getSizeBytes();
        }
        return -1L;
    }

    @kya
    public String getHost() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31;
        long j = this.d;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        c09 c09Var = this.e;
        return i2 + (c09Var != null ? c09Var.hashCode() : 0);
    }

    @Deprecated
    public boolean isPersistenceEnabled() {
        c09 c09Var = this.e;
        return c09Var != null ? c09Var instanceof m : this.c;
    }

    public boolean isSslEnabled() {
        return this.b;
    }

    @kya
    public String toString() {
        if (("FirebaseFirestoreSettings{host=" + this.a + ", sslEnabled=" + this.b + ", persistenceEnabled=" + this.c + ", cacheSizeBytes=" + this.d + ", cacheSettings=" + this.e) == null) {
            return "null";
        }
        return this.e.toString() + qqh.e;
    }

    private g(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
    }

    public static final class b {
        public String a;
        public boolean b;
        public boolean c;
        public long d;
        public c09 e;
        public boolean f;

        public b() {
            this.f = false;
            this.a = g.g;
            this.b = true;
            this.c = true;
            this.d = 104857600L;
        }

        @kya
        public g build() {
            if (this.b || !this.a.equals(g.g)) {
                return new g(this);
            }
            throw new IllegalStateException("You can't set the 'sslEnabled' setting unless you also set a non-default 'host'.");
        }

        @Deprecated
        public long getCacheSizeBytes() {
            return this.d;
        }

        @kya
        public String getHost() {
            return this.a;
        }

        @Deprecated
        public boolean isPersistenceEnabled() {
            return this.c;
        }

        public boolean isSslEnabled() {
            return this.b;
        }

        @kya
        @Deprecated
        public b setCacheSizeBytes(long j) {
            if (this.e != null) {
                throw new IllegalStateException("New cache config API setLocalCacheSettings() is already used.");
            }
            if (j != -1 && j < 1048576) {
                throw new IllegalArgumentException("Cache size must be set to at least 1048576 bytes");
            }
            this.d = j;
            this.f = true;
            return this;
        }

        @kya
        public b setHost(@kya String str) {
            this.a = (String) dqc.checkNotNull(str, "Provided host must not be null.");
            return this;
        }

        @kya
        public b setLocalCacheSettings(@kya c09 c09Var) {
            if (this.f) {
                throw new IllegalStateException("Deprecated setPersistenceEnabled() or setCacheSizeBytes() is already used, remove those first.");
            }
            if (!(c09Var instanceof j) && !(c09Var instanceof m)) {
                throw new IllegalArgumentException("Only MemoryCacheSettings and PersistentCacheSettings are accepted");
            }
            this.e = c09Var;
            return this;
        }

        @kya
        @Deprecated
        public b setPersistenceEnabled(boolean z) {
            if (this.e != null) {
                throw new IllegalStateException("New cache config API setLocalCacheSettings() is already used.");
            }
            this.c = z;
            this.f = true;
            return this;
        }

        @kya
        public b setSslEnabled(boolean z) {
            this.b = z;
            return this;
        }

        public b(@kya g gVar) {
            this.f = false;
            dqc.checkNotNull(gVar, "Provided settings must not be null.");
            this.a = gVar.a;
            this.b = gVar.b;
            this.c = gVar.c;
            long j = gVar.d;
            this.d = j;
            if (!this.c || j != 104857600) {
                this.f = true;
            }
            if (!this.f) {
                this.e = gVar.e;
            } else {
                n80.hardAssert(gVar.e == null, "Given settings object mixes both cache config APIs, which is impossible.", new Object[0]);
            }
        }
    }
}
