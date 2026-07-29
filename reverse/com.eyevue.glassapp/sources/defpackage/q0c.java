package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public class q0c {
    public Object a;
    public final q0c b;
    public final Object c;
    public Type d;
    public transient String e;

    public q0c(q0c q0cVar, Object obj, Object obj2) {
        this.b = q0cVar;
        this.a = obj;
        this.c = obj2;
    }

    public String toString() {
        if (this.e == null) {
            if (this.b == null) {
                this.e = "$";
            } else if (this.c instanceof Integer) {
                this.e = this.b.toString() + "[" + this.c + "]";
            } else {
                this.e = this.b.toString() + "." + this.c;
            }
        }
        return this.e;
    }
}
