package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public interface vg9 extends Serializable {
    public static final String I = "*";
    public static final String J = "+";

    void add(vg9 vg9Var);

    boolean contains(String str);

    boolean contains(vg9 vg9Var);

    boolean equals(Object obj);

    String getName();

    boolean hasChildren();

    boolean hasReferences();

    int hashCode();

    Iterator<vg9> iterator();

    boolean remove(vg9 vg9Var);
}
