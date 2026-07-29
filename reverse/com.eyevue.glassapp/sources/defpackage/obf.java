package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class obf {
    public static final obf d;

    @Deprecated
    public static final obf e;
    public static final obf f;
    public static final obf g;
    public static final obf h;
    public static final obf[] i;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        obf obfVar = new obf(0, true, false);
        d = obfVar;
        obf obfVar2 = new obf(1, true, true);
        e = obfVar2;
        obf obfVar3 = new obf(2, false, false);
        f = obfVar3;
        obf obfVar4 = new obf(3, true, false);
        g = obfVar4;
        obf obfVar5 = new obf(4, true, false);
        h = obfVar5;
        i = new obf[]{obfVar, obfVar2, obfVar3, obfVar4, obfVar5};
    }

    public obf(int i2, boolean z, boolean z2) {
        this.a = i2;
        this.b = z;
        this.c = z2;
    }
}
