package defpackage;

/* JADX INFO: loaded from: classes4.dex */
@g17
@mp4
public interface ndd<K, V> {
    long getAccessTime();

    int getHash();

    @tv1
    K getKey();

    @tv1
    ndd<K, V> getNext();

    ndd<K, V> getNextInAccessQueue();

    ndd<K, V> getNextInWriteQueue();

    ndd<K, V> getPreviousInAccessQueue();

    ndd<K, V> getPreviousInWriteQueue();

    @tv1
    zz8.a0<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long time);

    void setNextInAccessQueue(ndd<K, V> next);

    void setNextInWriteQueue(ndd<K, V> next);

    void setPreviousInAccessQueue(ndd<K, V> previous);

    void setPreviousInWriteQueue(ndd<K, V> previous);

    void setValueReference(zz8.a0<K, V> valueReference);

    void setWriteTime(long time);
}
