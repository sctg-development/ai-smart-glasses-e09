package defpackage;

import com.blankj.utilcode.util.n;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class w22 {
    private w22() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static <T> T deepClone(T t, Type type) {
        try {
            return (T) n.G(n.Y0(t), type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
