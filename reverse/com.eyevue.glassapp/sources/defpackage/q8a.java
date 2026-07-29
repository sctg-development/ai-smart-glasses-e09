package defpackage;

import android.os.Handler;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface q8a {

    public interface a {

        @f4h
        public static final a a = z8a.b;

        @f4h
        q8a createMediaSource(h1a h1aVar);

        @f4h
        @Deprecated
        default a experimentalParseSubtitlesDuringExtraction(boolean z) {
            return this;
        }

        @vn1
        @f4h
        default a experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
            return this;
        }

        @f4h
        int[] getSupportedTypes();

        @f4h
        default a setCmcdConfigurationFactory(u32.c cVar) {
            return this;
        }

        @f4h
        a setDrmSessionManagerProvider(yj4 yj4Var);

        @f4h
        a setLoadErrorHandlingPolicy(ez8 ez8Var);

        @f4h
        default a setSubtitleParserFactory(xpf.a aVar) {
            return this;
        }
    }

    @f4h
    public static final class b {
        public final Object a;
        public final int b;
        public final int c;
        public final long d;
        public final int e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b copyWithPeriodUid(Object obj) {
            return this.a.equals(obj) ? this : new b(obj, this.b, this.c, this.d, this.e);
        }

        public b copyWithWindowSequenceNumber(long j) {
            return this.d == j ? this : new b(this.a, this.b, this.c, j, this.e);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e;
        }

        public int hashCode() {
            return ((((((((527 + this.a.hashCode()) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
        }

        public boolean isAd() {
            return this.b != -1;
        }

        public b(Object obj, long j) {
            this(obj, -1, -1, j, -1);
        }

        public b(Object obj, long j, int i) {
            this(obj, -1, -1, j, i);
        }

        public b(Object obj, int i, int i2, long j) {
            this(obj, i, i2, j, -1);
        }

        private b(Object obj, int i, int i2, long j, int i3) {
            this.a = obj;
            this.b = i;
            this.c = i2;
            this.d = j;
            this.e = i3;
        }
    }

    @f4h
    public interface c {
        void onSourceInfoRefreshed(q8a q8aVar, gcg gcgVar);
    }

    @f4h
    void addDrmEventListener(Handler handler, vj4 vj4Var);

    @f4h
    void addEventListener(Handler handler, y8a y8aVar);

    @f4h
    default boolean canUpdateMediaItem(h1a h1aVar) {
        return false;
    }

    @f4h
    o4a createPeriod(b bVar, gn gnVar, long j);

    @f4h
    void disable(c cVar);

    @f4h
    void enable(c cVar);

    @l1b
    @f4h
    default gcg getInitialTimeline() {
        return null;
    }

    @f4h
    h1a getMediaItem();

    @f4h
    default boolean isSingleWindow() {
        return true;
    }

    @f4h
    void maybeThrowSourceInfoRefreshError() throws IOException;

    @f4h
    @Deprecated
    default void prepareSource(c cVar, @l1b zmg zmgVar) {
        prepareSource(cVar, zmgVar, uic.d);
    }

    @f4h
    void prepareSource(c cVar, @l1b zmg zmgVar, uic uicVar);

    @f4h
    void releasePeriod(o4a o4aVar);

    @f4h
    void releaseSource(c cVar);

    @f4h
    void removeDrmEventListener(vj4 vj4Var);

    @f4h
    void removeEventListener(y8a y8aVar);

    @f4h
    default void updateMediaItem(h1a h1aVar) {
    }
}
