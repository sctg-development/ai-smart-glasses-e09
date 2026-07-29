package defpackage;

import android.content.LocusId;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class p49 {
    public final String a;
    public final LocusId b;

    @smd(29)
    public static class a {
        private a() {
        }

        @kya
        public static LocusId a(@kya String str) {
            return new LocusId(str);
        }

        @kya
        public static String b(@kya LocusId locusId) {
            return locusId.getId();
        }
    }

    public p49(@kya String str) {
        this.a = (String) fqc.checkStringNotEmpty(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = a.a(str);
        } else {
            this.b = null;
        }
    }

    @kya
    private String getSanitizedId() {
        return this.a.length() + "_chars";
    }

    @kya
    @smd(29)
    public static p49 toLocusIdCompat(@kya LocusId locusId) {
        fqc.checkNotNull(locusId, "locusId cannot be null");
        return new p49((String) fqc.checkStringNotEmpty(a.b(locusId), "id cannot be empty"));
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p49.class != obj.getClass()) {
            return false;
        }
        p49 p49Var = (p49) obj;
        String str = this.a;
        if (str == null) {
            return p49Var.a == null;
        }
        return str.equals(p49Var.a);
    }

    @kya
    public String getId() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    @kya
    @smd(29)
    public LocusId toLocusId() {
        return this.b;
    }

    @kya
    public String toString() {
        return "LocusIdCompat[" + getSanitizedId() + "]";
    }
}
