package defpackage;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class hif implements rnd<InputStream, Bitmap> {
    public final wf4 a;
    public final v60 b;

    public static class a implements wf4.b {
        public final bdd a;
        public final cz4 b;

        public a(bdd bddVar, cz4 cz4Var) {
            this.a = bddVar;
            this.b = cz4Var;
        }

        @Override // wf4.b
        public void onDecodeComplete(y11 y11Var, Bitmap bitmap) throws IOException {
            IOException exception = this.b.getException();
            if (exception != null) {
                if (bitmap == null) {
                    throw exception;
                }
                y11Var.put(bitmap);
                throw exception;
            }
        }

        @Override // wf4.b
        public void onObtainBounds() {
            this.a.fixMarkLimit();
        }
    }

    public hif(wf4 wf4Var, v60 v60Var) {
        this.a = wf4Var;
        this.b = v60Var;
    }

    @Override // defpackage.rnd
    public jnd<Bitmap> decode(@kya InputStream inputStream, int i, int i2, @kya oqb oqbVar) throws IOException {
        boolean z;
        bdd bddVar;
        if (inputStream instanceof bdd) {
            bddVar = (bdd) inputStream;
            z = false;
        } else {
            z = true;
            bddVar = new bdd(inputStream, this.b);
        }
        cz4 cz4VarObtain = cz4.obtain(bddVar);
        try {
            return this.a.decode(new tg9(cz4VarObtain), i, i2, oqbVar, new a(bddVar, cz4VarObtain));
        } finally {
            cz4VarObtain.release();
            if (z) {
                bddVar.release();
            }
        }
    }

    @Override // defpackage.rnd
    public boolean handles(@kya InputStream inputStream, @kya oqb oqbVar) {
        return this.a.handles(inputStream);
    }
}
