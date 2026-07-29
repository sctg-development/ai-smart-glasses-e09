package defpackage;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class rh1 implements rnd<ByteBuffer, Bitmap> {
    public final wf4 a;

    public rh1(wf4 wf4Var) {
        this.a = wf4Var;
    }

    @Override // defpackage.rnd
    public jnd<Bitmap> decode(@kya ByteBuffer byteBuffer, int i, int i2, @kya oqb oqbVar) throws IOException {
        return this.a.decode(byteBuffer, i, i2, oqbVar);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya ByteBuffer byteBuffer, @kya oqb oqbVar) {
        return this.a.handles(byteBuffer);
    }
}
