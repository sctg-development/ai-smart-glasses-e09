package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface xpf {

    public interface a {
        public static final a a = new C0778a();

        /* JADX INFO: renamed from: xpf$a$a, reason: collision with other inner class name */
        public class C0778a implements a {
            @Override // xpf.a
            public xpf create(androidx.media3.common.a aVar) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }

            @Override // xpf.a
            public int getCueReplacementBehavior(androidx.media3.common.a aVar) {
                return 1;
            }

            @Override // xpf.a
            public boolean supportsFormat(androidx.media3.common.a aVar) {
                return false;
            }
        }

        xpf create(androidx.media3.common.a aVar);

        int getCueReplacementBehavior(androidx.media3.common.a aVar);

        boolean supportsFormat(androidx.media3.common.a aVar);
    }

    public static class b {
        public static final b c = new b(ij1.b, false);
        public final long a;
        public final boolean b;

        private b(long j, boolean z) {
            this.a = j;
            this.b = z;
        }

        public static b allCues() {
            return c;
        }

        public static b cuesAfterThenRemainingCuesBefore(long j) {
            return new b(j, true);
        }

        public static b onlyCuesAfter(long j) {
            return new b(j, false);
        }
    }

    int getCueReplacementBehavior();

    void parse(byte[] bArr, int i, int i2, b bVar, qu2<m93> qu2Var);

    default void parse(byte[] bArr, b bVar, qu2<m93> qu2Var) {
        parse(bArr, 0, bArr.length, bVar, qu2Var);
    }

    default npf parseToLegacySubtitle(byte[] bArr, int i, int i2) {
        final qk7.a aVarBuilder = qk7.builder();
        b bVar = b.c;
        Objects.requireNonNull(aVarBuilder);
        parse(bArr, i, i2, bVar, new qu2() { // from class: wpf
            @Override // defpackage.qu2
            public final void accept(Object obj) {
                aVarBuilder.add((m93) obj);
            }
        });
        return new o93(aVarBuilder.build());
    }

    default void reset() {
    }
}
