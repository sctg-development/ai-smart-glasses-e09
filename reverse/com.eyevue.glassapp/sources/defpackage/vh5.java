package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public enum vh5 {
    JSON(".json"),
    ZIP(bib.h);

    public final String a;

    vh5(String str) {
        this.a = str;
    }

    public String tempExtension() {
        return ".temp" + this.a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.a;
    }
}
