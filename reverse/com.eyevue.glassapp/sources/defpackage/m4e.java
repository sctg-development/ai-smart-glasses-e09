package defpackage;

import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m4e<SCAN_RESULT_TYPE, SCAN_CALLBACK_TYPE> extends n5d<SCAN_RESULT_TYPE> {
    public final wvd a;

    public class a implements io1 {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.io1
        public void cancel() {
            zwd.i("Scan operation is requested to stop.", new Object[0]);
            m4e m4eVar = m4e.this;
            m4eVar.e(m4eVar.a, this.a);
        }
    }

    public m4e(wvd wvdVar) {
        this.a = wvdVar;
    }

    @Override // defpackage.n5d
    public final void a(s7b<SCAN_RESULT_TYPE> s7bVar, o5d o5dVar) {
        SCAN_CALLBACK_TYPE scan_callback_typeC = c(s7bVar);
        try {
            s7bVar.setCancellable(new a(scan_callback_typeC));
            zwd.i("Scan operation is requested to start.", new Object[0]);
            if (!d(this.a, scan_callback_typeC)) {
                s7bVar.tryOnError(new o31(0));
            }
        } catch (Throwable th) {
            try {
                zwd.w(th, "Error while calling the start scan function", new Object[0]);
                s7bVar.tryOnError(new o31(0, th));
            } finally {
                o5dVar.release();
            }
        }
    }

    @Override // defpackage.n5d
    public d31 b(DeadObjectException deadObjectException) {
        return new o31(1, deadObjectException);
    }

    public abstract SCAN_CALLBACK_TYPE c(s7b<SCAN_RESULT_TYPE> s7bVar);

    public abstract boolean d(wvd wvdVar, SCAN_CALLBACK_TYPE scan_callback_type);

    public abstract void e(wvd wvdVar, SCAN_CALLBACK_TYPE scan_callback_type);
}
