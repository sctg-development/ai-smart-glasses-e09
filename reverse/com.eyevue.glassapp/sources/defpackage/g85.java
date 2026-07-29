package defpackage;

import defpackage.g85;

/* JADX INFO: loaded from: classes5.dex */
public interface g85<R extends g85<R>> {

    public interface a<T extends a<T>> {
        T setShouldCheckLocationServicesState(boolean z);
    }

    R copyWithCallbackType(int i);

    boolean shouldCheckLocationProviderState();
}
