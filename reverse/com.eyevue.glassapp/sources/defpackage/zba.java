package defpackage;

import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public final class zba {
    public static boolean a = true;
    public static boolean b = true;

    @smd(22)
    public static class a {
        private a() {
        }

        @la4
        public static boolean a(Message message) {
            return message.isAsynchronous();
        }

        @la4
        public static void b(Message message, boolean z) {
            message.setAsynchronous(z);
        }
    }

    private zba() {
    }

    @nrf({"NewApi"})
    public static boolean isAsynchronous(@kya Message message) {
        return a.a(message);
    }

    @nrf({"NewApi"})
    public static void setAsynchronous(@kya Message message, boolean z) {
        a.b(message, z);
    }
}
