package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class uh1 implements ft4<ByteBuffer> {
    public static final String a = "ByteBufferEncoder";

    @Override // defpackage.ft4
    public boolean encode(@kya ByteBuffer byteBuffer, @kya File file, @kya oqb oqbVar) throws Throwable {
        try {
            di1.toFile(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable(a, 3);
            return false;
        }
    }
}
