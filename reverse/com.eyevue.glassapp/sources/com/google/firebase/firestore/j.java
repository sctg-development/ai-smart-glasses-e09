package com.google.firebase.firestore;

import defpackage.c09;
import defpackage.kya;
import defpackage.l1b;
import defpackage.maa;
import defpackage.qqh;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements c09 {
    public maa a;

    public static class b {
        public maa a;

        @kya
        public j build() {
            return new j(this.a);
        }

        @kya
        public b setGcSettings(@kya maa maaVar) {
            this.a = maaVar;
            return this;
        }

        private b() {
            this.a = k.newBuilder().build();
        }
    }

    @kya
    public static b newBuilder() {
        return new b();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        return getGarbageCollectorSettings().equals(((j) obj).getGarbageCollectorSettings());
    }

    @kya
    public maa getGarbageCollectorSettings() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "MemoryCacheSettings{gcSettings=" + getGarbageCollectorSettings() + qqh.e;
    }

    private j(maa maaVar) {
        this.a = maaVar;
    }
}
