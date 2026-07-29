package defpackage;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes3.dex */
@smd(18)
public class tsh implements ush {
    public final WindowId a;

    public tsh(@kya View view) {
        this.a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof tsh) && ((tsh) obj).a.equals(this.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
