package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public class kod {
    public boolean a;
    public final Handler b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        public static final int a = 1;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((jnd) message.obj).recycle();
            return true;
        }
    }

    public synchronized void a(jnd<?> jndVar, boolean z) {
        try {
            if (this.a || z) {
                this.b.obtainMessage(1, jndVar).sendToTarget();
            } else {
                this.a = true;
                jndVar.recycle();
                this.a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
