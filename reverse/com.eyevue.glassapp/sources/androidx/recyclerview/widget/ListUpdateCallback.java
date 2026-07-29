package androidx.recyclerview.widget;

import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
public interface ListUpdateCallback {
    void onChanged(int i, int i2, @l1b Object obj);

    void onInserted(int i, int i2);

    void onMoved(int i, int i2);

    void onRemoved(int i, int i2);
}
