package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class rs4 {

    @l1b
    public final l4e[] a;
    public final boolean b;

    public rs4(@l1b l4e... l4eVarArr) {
        boolean z;
        this.a = l4eVarArr;
        if (l4eVarArr == null || l4eVarArr.length == 0) {
            z = true;
        } else {
            z = false;
            for (l4e l4eVar : l4eVarArr) {
                if (l4eVar.isAllFieldsEmpty()) {
                }
            }
            z = true;
        }
        this.b = z;
    }

    public boolean isEmpty() {
        return this.b;
    }

    public boolean matches(xwd xwdVar) {
        l4e[] l4eVarArr = this.a;
        if (l4eVarArr == null || l4eVarArr.length == 0) {
            return true;
        }
        for (l4e l4eVar : l4eVarArr) {
            if (l4eVar.matches(xwdVar)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "emulatedFilters=" + Arrays.toString(this.a);
    }
}
