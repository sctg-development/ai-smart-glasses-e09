package defpackage;

import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rz8 {

    public interface a<D> {
        @be9
        @kya
        oz8<D> onCreateLoader(int i, @l1b Bundle bundle);

        @be9
        void onLoadFinished(@kya oz8<D> oz8Var, D d);

        @be9
        void onLoaderReset(@kya oz8<D> oz8Var);
    }

    public static void enableDebugLogging(boolean z) {
        sz8.d = z;
    }

    @kya
    public static <T extends js8 & uhh> rz8 getInstance(@kya T t) {
        return new sz8(t, t.getViewModelStore());
    }

    @be9
    public abstract void destroyLoader(int i);

    @Deprecated
    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @l1b
    public abstract <D> oz8<D> getLoader(int i);

    public boolean hasRunningLoaders() {
        return false;
    }

    @be9
    @kya
    public abstract <D> oz8<D> initLoader(int i, @l1b Bundle bundle, @kya a<D> aVar);

    public abstract void markForRedelivery();

    @be9
    @kya
    public abstract <D> oz8<D> restartLoader(int i, @l1b Bundle bundle, @kya a<D> aVar);
}
