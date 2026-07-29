package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class p39 extends c4b<Boolean> {

    @kya
    public final c4b<Boolean> a;

    @jp7
    public p39(@kya @esa(p02.e.a) c4b<Boolean> c4bVar) {
        this.a = c4bVar;
    }

    public static p39 createInstance(@kya Context context) {
        return ae3.builder().applicationContext(context.getApplicationContext()).build().locationServicesOkObservable();
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super Boolean> wgbVar) {
        this.a.subscribe(wgbVar);
    }
}
