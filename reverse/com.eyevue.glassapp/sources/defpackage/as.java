package defpackage;

import android.os.Looper;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class as implements xd9 {
    @Override // defpackage.xd9
    @dza
    public wd9 createDispatcher(@dza List<? extends xd9> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new z17(c27.asHandler(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // defpackage.xd9
    public int getLoadPriority() {
        return 1073741823;
    }

    @Override // defpackage.xd9
    @dza
    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}
