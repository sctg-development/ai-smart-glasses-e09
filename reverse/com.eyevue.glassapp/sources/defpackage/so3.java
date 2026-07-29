package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public final class so3 implements hg3.a {
    public final Context a;

    @l1b
    public final zmg b;
    public final hg3.a c;

    public so3(Context context) {
        this(context, (String) null, (zmg) null);
    }

    public so3(Context context, @l1b String str) {
        this(context, str, (zmg) null);
    }

    @Override // hg3.a
    public ro3 createDataSource() {
        ro3 ro3Var = new ro3(this.a, this.c.createDataSource());
        zmg zmgVar = this.b;
        if (zmgVar != null) {
            ro3Var.addTransferListener(zmgVar);
        }
        return ro3Var;
    }

    public so3(Context context, @l1b String str, @l1b zmg zmgVar) {
        this(context, zmgVar, new iq3.b().setUserAgent(str));
    }

    public so3(Context context, hg3.a aVar) {
        this(context, (zmg) null, aVar);
    }

    public so3(Context context, @l1b zmg zmgVar, hg3.a aVar) {
        this.a = context.getApplicationContext();
        this.b = zmgVar;
        this.c = aVar;
    }
}
