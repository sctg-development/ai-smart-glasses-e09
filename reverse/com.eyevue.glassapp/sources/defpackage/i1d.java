package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@sy0
public enum i1d {
    PRIVATE(':', g2.g),
    REGISTRY('!', '?');

    public final char a;
    public final char b;

    i1d(char innerNodeCode, char leafNodeCode) {
        this.a = innerNodeCode;
        this.b = leafNodeCode;
    }

    public static i1d a(char code) {
        for (i1d i1dVar : values()) {
            if (i1dVar.b() == code || i1dVar.c() == code) {
                return i1dVar;
            }
        }
        throw new IllegalArgumentException("No enum corresponding to given code: " + code);
    }

    public char b() {
        return this.a;
    }

    public char c() {
        return this.b;
    }
}
