package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum rg3 implements pt2 {
    BEGIN(0),
    CONTINUE(1),
    END(2),
    ONCE(3);

    public final int a;

    rg3(int i) {
        this.a = i;
    }

    public static rg3 valueOf(int i) {
        if (i == 0) {
            return BEGIN;
        }
        if (i == 1) {
            return CONTINUE;
        }
        if (i == 2) {
            return END;
        }
        if (i == 3) {
            return ONCE;
        }
        throw new IllegalArgumentException("type not supported");
    }

    @Override // defpackage.pt2
    public int getValue() {
        return this.a;
    }

    public al next() {
        return al.valueOf(this.a);
    }
}
