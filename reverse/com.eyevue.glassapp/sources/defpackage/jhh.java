package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jhh {

    @k1b
    private final lhh impl;

    public jhh() {
        this.impl = new lhh();
    }

    public final void addCloseable(@dza String str, @dza AutoCloseable autoCloseable) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(autoCloseable, "closeable");
        lhh lhhVar = this.impl;
        if (lhhVar != null) {
            lhhVar.addCloseable(str, autoCloseable);
        }
    }

    @be9
    public final void clear$lifecycle_viewmodel_release() {
        lhh lhhVar = this.impl;
        if (lhhVar != null) {
            lhhVar.clear();
        }
        onCleared();
    }

    @k1b
    public final <T extends AutoCloseable> T getCloseable(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        lhh lhhVar = this.impl;
        if (lhhVar != null) {
            return (T) lhhVar.getCloseable(str);
        }
        return null;
    }

    public void onCleared() {
    }

    public void addCloseable(@dza AutoCloseable autoCloseable) {
        t08.checkNotNullParameter(autoCloseable, "closeable");
        lhh lhhVar = this.impl;
        if (lhhVar != null) {
            lhhVar.addCloseable(autoCloseable);
        }
    }

    public jhh(@dza r13 r13Var) {
        t08.checkNotNullParameter(r13Var, "viewModelScope");
        this.impl = new lhh(r13Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Replaced by `AutoCloseable` overload.")
    public /* synthetic */ void addCloseable(Closeable closeable) {
        t08.checkNotNullParameter(closeable, "closeable");
        lhh lhhVar = this.impl;
        if (lhhVar != null) {
            lhhVar.addCloseable(closeable);
        }
    }

    public jhh(@dza AutoCloseable... autoCloseableArr) {
        t08.checkNotNullParameter(autoCloseableArr, "closeables");
        this.impl = new lhh((AutoCloseable[]) Arrays.copyOf(autoCloseableArr, autoCloseableArr.length));
    }

    public jhh(@dza r13 r13Var, @dza AutoCloseable... autoCloseableArr) {
        t08.checkNotNullParameter(r13Var, "viewModelScope");
        t08.checkNotNullParameter(autoCloseableArr, "closeables");
        this.impl = new lhh(r13Var, (AutoCloseable[]) Arrays.copyOf(autoCloseableArr, autoCloseableArr.length));
    }

    @qz3(level = uz3.HIDDEN, message = "Replaced by `AutoCloseable` overload.")
    public /* synthetic */ jhh(Closeable... closeableArr) {
        t08.checkNotNullParameter(closeableArr, "closeables");
        this.impl = new lhh((AutoCloseable[]) Arrays.copyOf(closeableArr, closeableArr.length));
    }
}
