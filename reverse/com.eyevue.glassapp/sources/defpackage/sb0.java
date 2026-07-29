package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class sb0 implements Map.Entry<String, String>, Cloneable {
    public String a;
    public String b;
    public bc0 c;

    public sb0(String str, String str2) {
        this(str, str2, null);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        sb0 sb0Var = (sb0) obj;
        String str = this.a;
        if (str == null ? sb0Var.a != null : !str.equals(sb0Var.a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = sb0Var.b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public void setKey(String str) {
        int iD;
        z9h.notNull(str);
        String strTrim = str.trim();
        z9h.notEmpty(strTrim);
        bc0 bc0Var = this.c;
        if (bc0Var != null && (iD = bc0Var.d(this.a)) != -1) {
            this.c.b[iD] = strTrim;
        }
        this.a = strTrim;
    }

    public sb0(String str, String str2, bc0 bc0Var) {
        z9h.notNull(str);
        this.a = str.trim();
        z9h.notEmpty(str);
        this.b = str2;
        this.c = bc0Var;
    }

    public sb0 clone() {
        try {
            return (sb0) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.util.Map.Entry
    public String getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public String getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public String setValue(String str) {
        int iD;
        String str2 = this.c.get(this.a);
        bc0 bc0Var = this.c;
        if (bc0Var != null && (iD = bc0Var.d(this.a)) != -1) {
            this.c.c[iD] = str;
        }
        this.b = str;
        return str2;
    }
}
