package defpackage;

import androidx.compose.foundation.lazy.layout.e;

/* JADX INFO: loaded from: classes.dex */
@edf
@u55
public interface an8 {
    @rk2
    void Item(int i, @dza Object obj, @k1b jm2 jm2Var, int i2);

    @k1b
    default Object getContentType(int i) {
        return null;
    }

    default int getIndex(@dza Object obj) {
        return -1;
    }

    int getItemCount();

    @dza
    default Object getKey(int i) {
        return e.getDefaultLazyLayoutKey(i);
    }
}
