package defpackage;

import android.view.View;
import androidx.transition.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bpg {
    public View b;
    public final Map<String, Object> a = new HashMap();
    public final ArrayList<q> c = new ArrayList<>();

    @Deprecated
    public bpg() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof bpg)) {
            return false;
        }
        bpg bpgVar = (bpg) obj;
        return this.b == bpgVar.b && this.a.equals(bpgVar.a);
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.b + "\n") + "    values:";
        for (String str2 : this.a.keySet()) {
            str = str + x88.a + str2 + ": " + this.a.get(str2) + "\n";
        }
        return str;
    }

    public bpg(@kya View view) {
        this.b = view;
    }
}
