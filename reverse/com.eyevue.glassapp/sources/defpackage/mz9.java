package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface mz9 {
    public static final mz9 a = new a();

    public class a implements mz9 {
        @Override // defpackage.mz9
        public long getChunkEndTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // defpackage.mz9
        public long getChunkStartTimeUs() {
            throw new NoSuchElementException();
        }

        @Override // defpackage.mz9
        public qg3 getDataSpec() {
            throw new NoSuchElementException();
        }

        @Override // defpackage.mz9
        public boolean isEnded() {
            return true;
        }

        @Override // defpackage.mz9
        public boolean next() {
            return false;
        }

        @Override // defpackage.mz9
        public void reset() {
        }
    }

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    qg3 getDataSpec();

    boolean isEnded();

    boolean next();

    void reset();
}
