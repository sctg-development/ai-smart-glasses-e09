package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class e7d implements gca {
    public static final int e = 1;
    public static final int f = 4;
    public final mca a;
    public final String b;
    public final Object[] c;
    public final int d;

    public e7d(mca defaultInstance, String info, Object[] objects) {
        this.a = defaultInstance;
        this.b = info;
        this.c = objects;
        char cCharAt = info.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = info.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    public Object[] a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    @Override // defpackage.gca
    public mca getDefaultInstance() {
        return this.a;
    }

    @Override // defpackage.gca
    public azc getSyntax() {
        int i = this.d;
        if ((i & 1) != 0) {
            return azc.PROTO2;
        }
        return (i & 4) == 4 ? azc.EDITIONS : azc.PROTO3;
    }

    @Override // defpackage.gca
    public boolean isMessageSetWireFormat() {
        return (this.d & 2) == 2;
    }
}
