package pl.droidsonroids.gif;

import android.os.SystemClock;
import defpackage.n2e;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class h extends n2e {
    public h(b bVar) {
        super(bVar);
    }

    @Override // defpackage.n2e
    public void doWork() {
        b bVar = this.a;
        long jZ = bVar.m.z(bVar.f);
        if (jZ >= 0) {
            this.a.c = SystemClock.uptimeMillis() + jZ;
            if (this.a.isVisible() && this.a.b) {
                b bVar2 = this.a;
                if (!bVar2.M) {
                    bVar2.a.remove(this);
                    b bVar3 = this.a;
                    bVar3.Y = bVar3.a.schedule(this, jZ, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.a.C.isEmpty() && this.a.getCurrentFrameIndex() == this.a.m.m() - 1) {
                b bVar4 = this.a;
                bVar4.N.sendEmptyMessageAtTime(bVar4.getCurrentLoop(), this.a.c);
            }
        } else {
            b bVar5 = this.a;
            bVar5.c = Long.MIN_VALUE;
            bVar5.b = false;
        }
        if (!this.a.isVisible() || this.a.N.hasMessages(-1)) {
            return;
        }
        this.a.N.sendEmptyMessageAtTime(-1, 0L);
    }
}
