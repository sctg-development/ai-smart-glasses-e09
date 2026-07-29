package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@o55
public final class wk0 {
    public static final int b = 8;

    @dza
    public final Map<Integer, vk0> a = new LinkedHashMap();

    @dza
    public final Map<Integer, vk0> getChildren() {
        return this.a;
    }

    @k1b
    public final u1h performAutofill(int i, @dza String str) {
        gm6<String, u1h> onFill;
        vk0 vk0Var = this.a.get(Integer.valueOf(i));
        if (vk0Var == null || (onFill = vk0Var.getOnFill()) == null) {
            return null;
        }
        onFill.invoke(str);
        return u1h.a;
    }

    public final void plusAssign(@dza vk0 vk0Var) {
        this.a.put(Integer.valueOf(vk0Var.getId()), vk0Var);
    }
}
