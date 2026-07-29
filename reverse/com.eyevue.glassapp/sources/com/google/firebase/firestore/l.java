package com.google.firebase.firestore;

import defpackage.kya;
import defpackage.maa;
import defpackage.qqh;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements maa {
    public long a;

    public static class b {
        public long a;

        @kya
        public l build() {
            return new l(this.a);
        }

        @kya
        public b setSizeBytes(long j) {
            this.a = j;
            return this;
        }

        private b() {
            this.a = 104857600L;
        }
    }

    @kya
    public static b newBuilder() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && l.class == obj.getClass() && this.a == ((l) obj).a;
    }

    public long getSizeBytes() {
        return this.a;
    }

    public int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    @kya
    public String toString() {
        return "MemoryLruGcSettings{cacheSize=" + getSizeBytes() + qqh.e;
    }

    private l(long j) {
        this.a = j;
    }
}
