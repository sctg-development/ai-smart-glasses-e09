package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface d3e {

    public interface a {
        void unregister();
    }

    boolean canBeSaved(@dza Object obj);

    @k1b
    Object consumeRestored(@dza String str);

    @dza
    Map<String, List<Object>> performSave();

    @dza
    a registerProvider(@dza String str, @dza dm6<? extends Object> dm6Var);
}
