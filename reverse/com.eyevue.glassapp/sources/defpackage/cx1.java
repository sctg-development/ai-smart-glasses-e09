package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface cx1 {

    public interface a {
        @l1b
        cx1 createProgressiveMediaExtractor(int i, androidx.media3.common.a aVar, boolean z, List<androidx.media3.common.a> list, @l1b rgg rggVar, uic uicVar);

        @vn1
        default a experimentalParseSubtitlesDuringExtraction(boolean z) {
            return this;
        }

        @vn1
        default a experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
            return this;
        }

        default androidx.media3.common.a getOutputTextFormat(androidx.media3.common.a aVar) {
            return aVar;
        }

        @vn1
        default a setSubtitleParserFactory(xpf.a aVar) {
            return this;
        }
    }

    public interface b {
        rgg track(int i, int i2);
    }

    @l1b
    ex1 getChunkIndex();

    @l1b
    androidx.media3.common.a[] getSampleFormats();

    void init(@l1b b bVar, long j, long j2);

    boolean read(q85 q85Var) throws IOException;

    void release();
}
