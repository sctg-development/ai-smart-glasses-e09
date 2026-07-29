package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public final class hvd {
    public static final Runnable a = new a();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    private hvd() {
    }

    public static Runnable doNothing() {
        return a;
    }
}
