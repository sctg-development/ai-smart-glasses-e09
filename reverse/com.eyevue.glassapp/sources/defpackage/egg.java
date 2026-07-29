package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class egg {
    @qz3(message = "Use androidx.tracing.Trace instead", replaceWith = @bkd(expression = "trace(sectionName, block)", imports = {"androidx.tracing.trace"}))
    public static final <T> T trace(@dza String str, @dza dm6<? extends T> dm6Var) {
        Trace.beginSection(str);
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            Trace.endSection();
            wp7.finallyEnd(1);
        }
    }
}
