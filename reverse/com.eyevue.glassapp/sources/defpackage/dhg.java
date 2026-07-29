package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.s;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class dhg {

    @l1b
    public b a;

    @l1b
    public xn0 b;

    public interface a {
        dhg createTrackSelector(Context context);
    }

    public interface b {
        default void onRendererCapabilitiesChanged(q qVar) {
        }

        void onTrackSelectionsInvalidated();
    }

    public final xn0 a() {
        return (xn0) r80.checkStateNotNull(this.b);
    }

    public final void b() {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onTrackSelectionsInvalidated();
        }
    }

    public final void c(q qVar) {
        b bVar = this.a;
        if (bVar != null) {
            bVar.onRendererCapabilitiesChanged(qVar);
        }
    }

    public zgg getParameters() {
        return zgg.F;
    }

    @l1b
    public s.f getRendererCapabilitiesListener() {
        return null;
    }

    @em1
    public void init(b bVar, xn0 xn0Var) {
        r80.checkState(this.a == null);
        this.a = bVar;
        this.b = xn0Var;
    }

    public boolean isSetParametersSupported() {
        return false;
    }

    public abstract void onSelectionActivated(@l1b Object obj);

    @em1
    public void release() {
        this.a = null;
        this.b = null;
    }

    public abstract ehg selectTracks(s[] sVarArr, pgg pggVar, q8a.b bVar, gcg gcgVar) throws p15;

    public void setAudioAttributes(dc0 dc0Var) {
    }

    public void setParameters(zgg zggVar) {
    }
}
