package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class s0c extends ArrayList<r0c> {
    public static final int b = 16;
    public final int a;

    public s0c(int i, int i2) {
        super(i);
        this.a = i2;
    }

    public static s0c noTracking() {
        return new s0c(0, 0);
    }

    public static s0c tracking(int i) {
        return new s0c(16, i);
    }

    public boolean a() {
        return size() < this.a;
    }

    public int b() {
        return this.a;
    }
}
