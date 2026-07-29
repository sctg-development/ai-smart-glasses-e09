package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public abstract class jag {
    public static final jag a = new a();

    public class a extends jag {
        @Override // defpackage.jag
        public long read() {
            return System.nanoTime();
        }
    }

    public static jag systemTicker() {
        return a;
    }

    public abstract long read();
}
