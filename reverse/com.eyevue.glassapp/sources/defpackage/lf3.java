package defpackage;

import com.bumptech.glide.Priority;

/* JADX INFO: loaded from: classes4.dex */
public interface lf3<T> {

    public interface a<T> {
        void onDataReady(@l1b T t);

        void onLoadFailed(@kya Exception exc);
    }

    void cancel();

    void cleanup();

    @kya
    Class<T> getDataClass();

    @kya
    ig3 getDataSource();

    void loadData(@kya Priority priority, @kya a<? super T> aVar);
}
