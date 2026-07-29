package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class msc<Z> extends hd3<Z> {
    public static final int e = 1;
    public static final Handler f = new Handler(Looper.getMainLooper(), new a());
    public final zld d;

    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((msc) message.obj).a();
            return true;
        }
    }

    private msc(zld zldVar, int i, int i2) {
        super(i, i2);
        this.d = zldVar;
    }

    public static <Z> msc<Z> obtain(zld zldVar, int i, int i2) {
        return new msc<>(zldVar, i, i2);
    }

    public void a() {
        this.d.clear(this);
    }

    @Override // defpackage.kxf
    public void onLoadCleared(@l1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public void onResourceReady(@kya Z z, @l1b jog<? super Z> jogVar) {
        jld request = getRequest();
        if (request == null || !request.isComplete()) {
            return;
        }
        f.obtainMessage(1, this).sendToTarget();
    }
}
