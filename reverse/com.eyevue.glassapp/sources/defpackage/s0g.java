package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class s0g {
    public final String a;
    public final qzf b;
    public final List<Object> c;

    public s0g(String str, qzf qzfVar, List<Object> list) {
        notNull(str, "The name is missing.");
        notNull(qzfVar, "The test class is missing.");
        notNull(list, "The parameters are missing.");
        this.a = str;
        this.b = qzfVar;
        this.c = Collections.unmodifiableList(new ArrayList(list));
    }

    private static void notNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s0g s0gVar = (s0g) obj;
        return this.a.equals(s0gVar.a) && this.c.equals(s0gVar.c) && this.b.equals(s0gVar.b);
    }

    public String getName() {
        return this.a;
    }

    public List<Object> getParameters() {
        return this.c;
    }

    public qzf getTestClass() {
        return this.b;
    }

    public int hashCode() {
        return ((((this.a.hashCode() + 14747) * 14747) + this.b.hashCode()) * 14747) + this.c.hashCode();
    }

    public String toString() {
        return this.b.getName() + " '" + this.a + "' with parameters " + this.c;
    }
}
