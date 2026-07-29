package com.zego.ve.sensor;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public interface SensorBase {
    int create(Context context, long j);

    void destroy();

    int start();

    void stop();
}
