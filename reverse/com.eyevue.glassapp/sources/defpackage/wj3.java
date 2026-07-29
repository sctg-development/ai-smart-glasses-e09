package defpackage;

import defpackage.zj3;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface wj3<I, O, E extends zj3> {
    @l1b
    I dequeueInputBuffer() throws zj3;

    @l1b
    O dequeueOutputBuffer() throws zj3;

    void flush();

    String getName();

    void queueInputBuffer(I i) throws zj3;

    void release();

    void setOutputStartTimeUs(long j);
}
