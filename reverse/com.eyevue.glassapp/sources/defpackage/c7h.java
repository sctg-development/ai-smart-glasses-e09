package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class c7h {
    public static final c7h b = new c7h(null);

    @l1b
    public final String a;

    public c7h(@l1b String str) {
        this.a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c7h.class != obj.getClass()) {
            return false;
        }
        String str = this.a;
        String str2 = ((c7h) obj).a;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    @l1b
    public String getUid() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isAuthenticated() {
        return this.a != null;
    }

    public String toString() {
        return "User(uid:" + this.a + wja.d;
    }
}
