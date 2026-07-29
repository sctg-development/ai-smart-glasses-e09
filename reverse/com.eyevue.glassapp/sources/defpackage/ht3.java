package defpackage;

import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ht3 implements xpf.a {
    @Override // xpf.a
    public xpf create(a aVar) {
        String str = aVar.o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new rl4(aVar.r);
                case "application/pgs":
                    return new sbc();
                case "application/x-mp4-vtt":
                    return new xka();
                case "text/vtt":
                    return new vqh();
                case "application/x-quicktime-tx3g":
                    return new ztg(aVar.r);
                case "text/x-ssa":
                    return new zcf(aVar.r);
                case "application/vobsub":
                    return new skh(aVar.r);
                case "application/x-subrip":
                    return new gof();
                case "application/ttml+xml":
                    return new jtg();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // xpf.a
    public int getCueReplacementBehavior(a aVar) {
        String str = aVar.o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // xpf.a
    public boolean supportsFormat(a aVar) {
        String str = aVar.o;
        return Objects.equals(str, hfa.q0) || Objects.equals(str, hfa.p0) || Objects.equals(str, hfa.E0) || Objects.equals(str, "application/x-subrip") || Objects.equals(str, hfa.D0) || Objects.equals(str, hfa.I0) || Objects.equals(str, hfa.H0) || Objects.equals(str, hfa.O0) || Objects.equals(str, hfa.C0);
    }
}
