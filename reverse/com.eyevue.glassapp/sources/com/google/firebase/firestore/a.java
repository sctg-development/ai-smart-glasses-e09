package com.google.firebase.firestore;

import defpackage.fpd;
import defpackage.j43;
import defpackage.kya;
import defpackage.l1b;
import defpackage.zg5;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    @l1b
    public final zg5 a;

    @kya
    public final String b;

    @kya
    public final String c;

    public static class b extends a {
        private b(@kya zg5 zg5Var) {
            super(zg5Var, "average");
        }
    }

    public static class c extends a {
        /* JADX WARN: Multi-variable type inference failed */
        private c() {
            super(null, "count");
        }
    }

    public static class d extends a {
        private d(@kya zg5 zg5Var) {
            super(zg5Var, "sum");
        }
    }

    @kya
    public static b average(@kya String str) {
        return new b(zg5.a(str));
    }

    @kya
    public static c count() {
        return new c();
    }

    @kya
    public static d sum(@kya String str) {
        return new d(zg5.a(str));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        zg5 zg5Var = this.a;
        if (zg5Var == null || aVar.a == null) {
            return zg5Var == null && aVar.a == null;
        }
        return this.b.equals(aVar.getOperator()) && getFieldPath().equals(aVar.getFieldPath());
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public String getAlias() {
        return this.c;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public String getFieldPath() {
        zg5 zg5Var = this.a;
        return zg5Var == null ? "" : zg5Var.toString();
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public String getOperator() {
        return this.b;
    }

    public int hashCode() {
        return Objects.hash(getOperator(), getFieldPath());
    }

    private a(@l1b zg5 zg5Var, @kya String str) {
        String str2;
        this.a = zg5Var;
        this.b = str;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (zg5Var == null) {
            str2 = "";
        } else {
            str2 = j43.m + zg5Var;
        }
        sb.append(str2);
        this.c = sb.toString();
    }

    @kya
    public static b average(@kya zg5 zg5Var) {
        return new b(zg5Var);
    }

    @kya
    public static d sum(@kya zg5 zg5Var) {
        return new d(zg5Var);
    }
}
