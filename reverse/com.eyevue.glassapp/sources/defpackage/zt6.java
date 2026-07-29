package defpackage;

import android.util.Log;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class zt6 implements wnd<GifDrawable> {
    public static final String a = "GifEncoder";

    @Override // defpackage.wnd
    @kya
    public ys4 getEncodeStrategy(@kya oqb oqbVar) {
        return ys4.SOURCE;
    }

    @Override // defpackage.ft4
    public boolean encode(@kya jnd<GifDrawable> jndVar, @kya File file, @kya oqb oqbVar) throws Throwable {
        try {
            di1.toFile(jndVar.get().getBuffer(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(a, 5)) {
                Log.w(a, "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
