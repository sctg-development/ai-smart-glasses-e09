package androidx.core.app;

import defpackage.dza;

/* JADX INFO: loaded from: classes.dex */
public interface OnUserLeaveHintProvider {
    void addOnUserLeaveHintListener(@dza Runnable runnable);

    void removeOnUserLeaveHintListener(@dza Runnable runnable);
}
