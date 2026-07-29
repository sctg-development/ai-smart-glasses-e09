package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ehg {
    public final int a;
    public final njd[] b;
    public final l45[] c;
    public final ihg d;

    @l1b
    public final Object e;

    @Deprecated
    public ehg(njd[] njdVarArr, l45[] l45VarArr, @l1b Object obj) {
        this(njdVarArr, l45VarArr, ihg.b, obj);
    }

    public boolean isEquivalent(@l1b ehg ehgVar) {
        if (ehgVar == null || ehgVar.c.length != this.c.length) {
            return false;
        }
        for (int i = 0; i < this.c.length; i++) {
            if (!isEquivalent(ehgVar, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean isRendererEnabled(int i) {
        return this.b[i] != null;
    }

    public ehg(njd[] njdVarArr, l45[] l45VarArr, ihg ihgVar, @l1b Object obj) {
        r80.checkArgument(njdVarArr.length == l45VarArr.length);
        this.b = njdVarArr;
        this.c = (l45[]) l45VarArr.clone();
        this.d = ihgVar;
        this.e = obj;
        this.a = njdVarArr.length;
    }

    public boolean isEquivalent(@l1b ehg ehgVar, int i) {
        return ehgVar != null && Objects.equals(this.b[i], ehgVar.b[i]) && Objects.equals(this.c[i], ehgVar.c[i]);
    }
}
