package defpackage;

import android.content.Context;
import android.os.Build;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public interface ja2 {
    @l1b
    static ja2 getInstance() {
        int i = Build.VERSION.SDK_INT;
        if ((30 > i || i > 33) && !we1.isAtLeastU()) {
            return null;
        }
        return zod.getInstance();
    }

    boolean applyIfPossible(@kya Context context, @kya Map<Integer, Integer> map);

    @kya
    Context wrapContextIfPossible(@kya Context context, @kya Map<Integer, Integer> map);
}
