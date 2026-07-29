package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface zj1 {
    public static final long a = -1;

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }

        public a(Throwable th) {
            super(th);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface b {
        void onSpanAdded(zj1 zj1Var, bl1 bl1Var);

        void onSpanRemoved(zj1 zj1Var, bl1 bl1Var);

        void onSpanTouched(zj1 zj1Var, bl1 bl1Var, bl1 bl1Var2);
    }

    NavigableSet<bl1> addListener(String str, b bVar);

    @ayh
    void applyContentMetadataMutations(String str, mw2 mw2Var) throws a;

    @ayh
    void commitFile(File file, long j) throws a;

    long getCacheSpace();

    long getCachedBytes(String str, long j, long j2);

    long getCachedLength(String str, long j, long j2);

    NavigableSet<bl1> getCachedSpans(String str);

    lw2 getContentMetadata(String str);

    Set<String> getKeys();

    long getUid();

    boolean isCached(String str, long j, long j2);

    @ayh
    void release();

    void releaseHoleSpan(bl1 bl1Var);

    void removeListener(String str, b bVar);

    @ayh
    void removeResource(String str);

    @ayh
    void removeSpan(bl1 bl1Var);

    @ayh
    File startFile(String str, long j, long j2) throws a;

    @ayh
    bl1 startReadWrite(String str, long j, long j2) throws InterruptedException, a;

    @l1b
    @ayh
    bl1 startReadWriteNonBlocking(String str, long j, long j2) throws a;
}
