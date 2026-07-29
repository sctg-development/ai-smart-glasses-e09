package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class mo3 implements vs2 {
    public final Context a;
    public final vs2.a b;

    public mo3(@kya Context context, @kya vs2.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    private void register() {
        r3f.a(this.a).b(this.b);
    }

    private void unregister() {
        r3f.a(this.a).d(this.b);
    }

    @Override // defpackage.hs8
    public void onDestroy() {
    }

    @Override // defpackage.hs8
    public void onStart() {
        register();
    }

    @Override // defpackage.hs8
    public void onStop() {
        unregister();
    }
}
