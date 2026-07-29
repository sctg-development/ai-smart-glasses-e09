package defpackage;

import android.graphics.Typeface;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class vm1 {

    @kya
    public final vd6.d a;

    @kya
    public final Handler b;

    public class a implements Runnable {
        public final /* synthetic */ vd6.d a;
        public final /* synthetic */ Typeface b;

        public a(vd6.d dVar, Typeface typeface) {
            this.a = dVar;
            this.b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onTypefaceRetrieved(this.b);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ vd6.d a;
        public final /* synthetic */ int b;

        public b(vd6.d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onTypefaceRequestFailed(this.b);
        }
    }

    public vm1(@kya vd6.d dVar, @kya Handler handler) {
        this.a = dVar;
        this.b = handler;
    }

    private void onTypefaceRequestFailed(int i) {
        this.b.post(new b(this.a, i));
    }

    private void onTypefaceRetrieved(@kya Typeface typeface) {
        this.b.post(new a(this.a, typeface));
    }

    public void a(@kya ed6.e eVar) {
        if (eVar.a()) {
            onTypefaceRetrieved(eVar.a);
        } else {
            onTypefaceRequestFailed(eVar.b);
        }
    }

    public vm1(@kya vd6.d dVar) {
        this.a = dVar;
        this.b = an1.a();
    }
}
