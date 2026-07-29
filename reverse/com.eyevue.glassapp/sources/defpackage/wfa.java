package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@sx7
public final class wfa implements xd9 {

    @dza
    public static final wfa a = new wfa();

    private wfa() {
    }

    @Override // defpackage.xd9
    @dza
    public wd9 createDispatcher(@dza List<? extends xd9> list) {
        return new vfa(null, null, 2, null);
    }

    @Override // defpackage.xd9
    public int getLoadPriority() {
        return -1;
    }

    @Override // defpackage.xd9
    @k1b
    public String hintOnError() {
        return xd9.a.hintOnError(this);
    }
}
