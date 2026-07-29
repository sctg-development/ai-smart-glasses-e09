package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum zf0 implements qt2 {
    MP3(e5c.w),
    WAV(ti5.b),
    AAC("aac"),
    PCM(ti5.c);

    public final String a;

    zf0(String str) {
        this.a = str;
    }

    @Override // defpackage.qt2
    public String getValue() {
        return this.a;
    }
}
