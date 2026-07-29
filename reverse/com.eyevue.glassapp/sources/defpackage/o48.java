package defpackage;

import com.iflytek.aikit.core.AiHelper;
import com.iflytek.aikit.core.Auth;
import com.iflytek.aikit.core.c;

/* JADX INFO: loaded from: classes5.dex */
public class o48 extends c {

    public static class b {
        public static final o48 a = new o48();

        private b() {
        }
    }

    private o48() {
    }

    public static o48 getInst() {
        return b.a;
    }

    @Override // com.iflytek.aikit.core.c
    public void registerListener(zk zkVar) {
        AiHelper.getInst().registerListener(zkVar);
    }

    public void registerListener(e03 e03Var) {
        Auth.d().c(e03Var);
    }

    public void registerListener(e03 e03Var, zk zkVar) {
        registerListener(e03Var);
        registerListener(zkVar);
    }

    public void registerListener(String str, sk skVar) {
        AiHelper.getInst().registerListener(str, skVar);
    }
}
