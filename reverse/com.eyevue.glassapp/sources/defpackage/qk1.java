package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qk1 implements Map.Entry<String, d14> {
    public final String a;
    public final g14 b;

    public qk1(String str, g14 g14Var) {
        this.a = str;
        this.b = g14Var;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk1)) {
            return false;
        }
        qk1 qk1Var = (qk1) obj;
        return this.a.equals(qk1Var.getKey()) && this.b.equals(qk1Var.b);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @Override // java.util.Map.Entry
    public String getKey() {
        return this.a;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map.Entry
    public d14 getValue() {
        return this.b.get();
    }

    @Override // java.util.Map.Entry
    public d14 setValue(d14 d14Var) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
