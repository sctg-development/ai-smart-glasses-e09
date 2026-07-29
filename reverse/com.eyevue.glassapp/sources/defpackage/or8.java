package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public enum or8 {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");

    public int a;
    public String b;

    or8(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public int toInt() {
        return this.a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}
