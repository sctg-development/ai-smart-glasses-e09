package defpackage;

import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
public class ssh implements ush {
    public final IBinder a;

    public ssh(IBinder iBinder) {
        this.a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ssh) && ((ssh) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
