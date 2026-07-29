package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum al implements pt2 {
    BEGIN(0),
    CONTINUE(1),
    END(2),
    ONCE(3);

    public final int a;

    al(int i) {
        this.a = i;
    }

    public static al valueOf(int i) {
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
}
