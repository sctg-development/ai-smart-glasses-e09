package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class ghe {
    public final ghe a;
    public final Object b;
    public final Object c;
    public final int d;

    public ghe(ghe gheVar, Object obj, Object obj2, int i) {
        this.a = gheVar;
        this.b = obj;
        this.c = obj2;
        this.d = i;
    }

    public String toString() {
        if (this.a == null) {
            return "$";
        }
        if (!(this.c instanceof Integer)) {
            return this.a.toString() + "." + this.c;
        }
        return this.a.toString() + "[" + this.c + "]";
    }
}
