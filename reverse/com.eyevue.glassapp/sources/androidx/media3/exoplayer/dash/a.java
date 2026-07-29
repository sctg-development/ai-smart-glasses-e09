package androidx.media3.exoplayer.dash;

import defpackage.f4h;
import defpackage.ix1;
import defpackage.ke3;
import defpackage.l1b;
import defpackage.l45;
import defpackage.qz8;
import defpackage.rs0;
import defpackage.u32;
import defpackage.uic;
import defpackage.vn1;
import defpackage.xpf;
import defpackage.zmg;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface a extends ix1 {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.dash.a$a, reason: collision with other inner class name */
    public interface InterfaceC0146a {
        a createDashChunkSource(qz8 qz8Var, ke3 ke3Var, rs0 rs0Var, int i, int[] iArr, l45 l45Var, int i2, long j, boolean z, List<androidx.media3.common.a> list, @l1b d.c cVar, @l1b zmg zmgVar, uic uicVar, @l1b u32 u32Var);

        @vn1
        default InterfaceC0146a experimentalParseSubtitlesDuringExtraction(boolean z) {
            return this;
        }

        @vn1
        default InterfaceC0146a experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
            return this;
        }

        default androidx.media3.common.a getOutputTextFormat(androidx.media3.common.a aVar) {
            return aVar;
        }

        @vn1
        default InterfaceC0146a setSubtitleParserFactory(xpf.a aVar) {
            return this;
        }
    }

    void updateManifest(ke3 ke3Var, int i);

    void updateTrackSelection(l45 l45Var);
}
