package defpackage;

import android.os.Handler;
import androidx.media3.exoplayer.q;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface pjd {
    q[] createRenderers(Handler handler, gfh gfhVar, gf0 gf0Var, v5g v5gVar, xda xdaVar);

    @l1b
    default q createSecondaryRenderer(q qVar, Handler handler, gfh gfhVar, gf0 gf0Var, v5g v5gVar, xda xdaVar) {
        return null;
    }
}
