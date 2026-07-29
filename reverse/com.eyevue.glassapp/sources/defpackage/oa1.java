package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public enum oa1 {
    OPEN(false),
    CLOSED(true);

    public final boolean a;

    oa1(boolean inclusive) {
        this.a = inclusive;
    }

    public static oa1 a(boolean inclusive) {
        return inclusive ? CLOSED : OPEN;
    }
}
