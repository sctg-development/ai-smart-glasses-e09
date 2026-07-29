package com.google.firebase.firestore;

import defpackage.c09;
import defpackage.kya;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements c09 {
    public final long a;

    public static class b {
        public long a;

        @kya
        public m build() {
            return new m(this.a);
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
        return obj != null && m.class == obj.getClass() && this.a == ((m) obj).a;
    }

    public long getSizeBytes() {
        return this.a;
    }

    public int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return "PersistentCacheSettings{sizeBytes=" + this.a + '}';
    }

    private m(long j) {
        this.a = j;
    }
}
