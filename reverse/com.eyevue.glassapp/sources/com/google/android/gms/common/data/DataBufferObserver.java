package com.google.android.gms.common.data;

import defpackage.kya;

/* JADX INFO: loaded from: classes4.dex */
public interface DataBufferObserver {

    public interface Observable {
        void addObserver(@kya DataBufferObserver dataBufferObserver);

        void removeObserver(@kya DataBufferObserver dataBufferObserver);
    }

    void onDataChanged();

    void onDataRangeChanged(int i, int i2);

    void onDataRangeInserted(int i, int i2);

    void onDataRangeMoved(int i, int i2, int i3);

    void onDataRangeRemoved(int i, int i2);
}
