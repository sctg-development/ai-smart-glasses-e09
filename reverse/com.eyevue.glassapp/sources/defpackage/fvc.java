package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class fvc {
    public final yh5 a = new yh5();

    public void completeProcessStream(@kya jma jmaVar, @kya rf4 rf4Var) {
    }

    @kya
    public jma createProcessStream(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya pf4 pf4Var) {
        return new jma(rf4Var, kb1Var, pf4Var);
    }

    public void discardProcess(@kya rf4 rf4Var) throws IOException {
        File file = rf4Var.getFile();
        if (file != null && file.exists() && !file.delete()) {
            throw new IOException("Delete file failed!");
        }
    }

    @kya
    public yh5 getFileLock() {
        return this.a;
    }

    public boolean isPreAllocateLength(@kya rf4 rf4Var) {
        if (!ajb.with().outputStreamFactory().supportSeek()) {
            return false;
        }
        if (rf4Var.getSetPreAllocateLength() != null) {
            return rf4Var.getSetPreAllocateLength().booleanValue();
        }
        return true;
    }
}
