package defpackage;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public abstract class wq0<T> implements vgb<jp0<T>> {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public volatile boolean e;

    public wq0(String str, boolean z, boolean z2) {
        this.a = "BaseObserver";
        this.e = false;
        this.b = str;
        this.c = z;
        this.d = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveResultData$0(jp0 jp0Var) throws Throwable {
        try {
            String json = rua.get().toJson(jp0Var);
            Log.i("BaseObserver", "saveResultData:json:" + json);
            so0.putToCache(this.b, json);
            Log.i("BaseObserver", "saveResultData ok! key:" + this.b);
        } catch (Exception e) {
            Log.e("BaseObserver", "saveResultData Exception:key:" + this.b, e);
        }
    }

    private void saveResultData(final jp0<T> jp0Var) {
        rua.get().postToThread(new Runnable() { // from class: vq0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.lambda$saveResultData$0(jp0Var);
            }
        });
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        Log.i("BaseObserver", "onComplete");
        onCompleted();
    }

    public void onCompleted() {
    }

    public void onDisposable(p84 p84Var) {
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        Log.e("BaseObserver", "onError:", th);
        onFail(yy4.handleException(th));
    }

    public void onFail(yy4.a aVar) {
        Log.i("BaseObserver", "onFail result code:" + aVar.getMessage());
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        Log.i("BaseObserver", "onSubscribe");
        onDisposable(p84Var);
        if (this.c) {
            TextUtils.isEmpty(this.b);
        }
    }

    public void onSuccess(jp0<T> jp0Var, boolean z) {
    }

    @Override // defpackage.vgb
    public void onNext(jp0<T> jp0Var) {
        Log.i("BaseObserver", "onNext result code:" + jp0Var.getMsg());
        if (jp0Var.isSuccess()) {
            onSuccess(jp0Var, false);
        } else {
            onFail(new yy4.a(jp0Var.getMsg(), jp0Var.getCode()));
        }
        this.e = true;
        if (this.d && !TextUtils.isEmpty(this.b) && jp0Var.isSuccess()) {
            saveResultData(jp0Var);
        }
    }

    public wq0() {
        this("", false, false);
    }
}
