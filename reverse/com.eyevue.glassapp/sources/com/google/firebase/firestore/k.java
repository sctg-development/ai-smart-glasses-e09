package com.google.firebase.firestore;

import defpackage.kya;
import defpackage.l1b;
import defpackage.maa;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements maa {

    public static class b {
        @kya
        public k build() {
            return new k();
        }

        private b() {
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
        return obj != null && k.class == obj.getClass();
    }

    public int hashCode() {
        return super.hashCode();
    }

    @kya
    public String toString() {
        return "MemoryEagerGcSettings{}";
    }

    private k() {
    }
}
