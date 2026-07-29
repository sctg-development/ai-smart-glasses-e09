package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class upe implements nw2 {
    public final String a;
    public final List<nw2> b;
    public final boolean c;

    public upe(String str, List<nw2> list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    public List<nw2> getItems() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public boolean isHidden() {
        return this.c;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new mv2(xa9Var, rp0Var, this);
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
