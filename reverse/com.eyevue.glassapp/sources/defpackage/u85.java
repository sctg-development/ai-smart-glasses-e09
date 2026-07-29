package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface u85 {
    public static final u85 a = new u85() { // from class: t85
        @Override // defpackage.u85
        public final p85[] createExtractors() {
            return u85.lambda$static$0();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ p85[] lambda$static$0() {
        return new p85[0];
    }

    p85[] createExtractors();

    default p85[] createExtractors(Uri uri, Map<String, List<String>> map) {
        return createExtractors();
    }

    @vn1
    default u85 experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
        return this;
    }

    @vn1
    @Deprecated
    default u85 experimentalSetTextTrackTranscodingEnabled(boolean z) {
        return this;
    }

    default u85 setSubtitleParserFactory(xpf.a aVar) {
        return this;
    }
}
