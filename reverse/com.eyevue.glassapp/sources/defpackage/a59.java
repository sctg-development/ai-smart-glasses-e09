package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum a59 implements pt2 {
    VERBOSE(0),
    DEBUG(1),
    INFO(2),
    WARN(3),
    ERROR(4),
    FATAL(5),
    OFF(100);

    public final int a;

    a59(int i) {
        this.a = i;
    }

    public static a59 valueOf(int i) {
        if (i == 100) {
            return OFF;
        }
        if (i == 0) {
            return VERBOSE;
        }
        if (i == 1) {
            return DEBUG;
        }
        if (i == 2) {
            return INFO;
        }
        if (i == 3) {
            return WARN;
        }
        if (i == 4) {
            return ERROR;
        }
        if (i == 5) {
            return FATAL;
        }
        return null;
    }

    @Override // defpackage.pt2
    public int getValue() {
        return this.a;
    }
}
