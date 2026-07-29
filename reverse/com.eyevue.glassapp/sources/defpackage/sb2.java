package defpackage;

import defpackage.ar0;
import defpackage.nc2;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class sb2<P extends ar0, R extends nc2> {
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public int a;
    public final int b;
    public final String c;
    public final int d;
    public int e;
    public P f;
    public R g;

    public sb2(int i2, String str) {
        this(i2, str, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sb2 sb2Var = (sb2) obj;
            if (this.a == sb2Var.a && this.b == sb2Var.b) {
                return true;
            }
        }
        return false;
    }

    public int getId() {
        return this.b;
    }

    public String getName() {
        return this.c;
    }

    public int getOpCodeSn() {
        return this.a;
    }

    public P getParam() {
        return this.f;
    }

    public R getResponse() {
        return this.g;
    }

    public int getStatus() {
        return this.e;
    }

    public int getType() {
        return this.d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b));
    }

    public boolean isResponseCmd() {
        int i2 = this.d;
        if (i2 != 2) {
            return i2 == 3 && this.f == null && this.g != null;
        }
        return (this.f == null || this.g == null) ? false : true;
    }

    public sb2 setOpCodeSn(int i2) {
        this.a = i2;
        return this;
    }

    public sb2 setParam(P p) {
        this.f = p;
        return this;
    }

    public sb2 setResponse(R r) {
        this.g = r;
        return this;
    }

    public sb2 setStatus(int i2) {
        this.e = i2;
        return this;
    }

    public String toString() {
        return "CommandBase{OpCodeSn=" + oc2.formatInt(this.a) + ", opCode=" + oc2.formatInt(this.b) + ", name='" + this.c + "', type=" + this.d + ", status=" + this.e + ",\n param=" + this.f + ",\n response=" + this.g + '}';
    }

    public sb2(int i2, String str, int i3) {
        this.b = i2;
        this.c = str;
        this.d = i3;
    }
}
