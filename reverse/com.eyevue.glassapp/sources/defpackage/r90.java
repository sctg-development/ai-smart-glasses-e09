package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class r90 {
    public static final String e = "AsyncLayoutInflater";
    public LayoutInflater a;
    public Handler.Callback d = new a();
    public Handler b = new Handler(this.d);
    public d c = d.getInstance();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            c cVar = (c) message.obj;
            if (cVar.d == null) {
                cVar.d = r90.this.a.inflate(cVar.c, cVar.b, false);
            }
            cVar.e.onInflateFinished(cVar.d, cVar.c, cVar.b);
            r90.this.c.releaseRequest(cVar);
            return true;
        }
    }

    public static class b extends LayoutInflater {
        public static final String[] a = {"android.widget.", "android.webkit.", "android.app."};

        public b(Context context) {
            super(context);
        }

        @Override // android.view.LayoutInflater
        public LayoutInflater cloneInContext(Context context) {
            return new b(context);
        }

        @Override // android.view.LayoutInflater
        public View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
            for (String str2 : a) {
                try {
                    View viewCreateView = createView(str, str2, attributeSet);
                    if (viewCreateView != null) {
                        return viewCreateView;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            return super.onCreateView(str, attributeSet);
        }
    }

    public static class c {
        public r90 a;
        public ViewGroup b;
        public int c;
        public View d;
        public e e;
    }

    public static class d extends Thread {
        public static final d c;
        public ArrayBlockingQueue<c> a = new ArrayBlockingQueue<>(10);
        public wmc.c<c> b = new wmc.c<>(10);

        static {
            d dVar = new d();
            c = dVar;
            dVar.start();
        }

        private d() {
        }

        public static d getInstance() {
            return c;
        }

        public void enqueue(c cVar) {
            try {
                this.a.put(cVar);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to enqueue async inflate request", e);
            }
        }

        public c obtainRequest() {
            c cVarAcquire = this.b.acquire();
            return cVarAcquire == null ? new c() : cVarAcquire;
        }

        public void releaseRequest(c cVar) {
            cVar.e = null;
            cVar.a = null;
            cVar.b = null;
            cVar.c = 0;
            cVar.d = null;
            this.b.release(cVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                runInner();
            }
        }

        public void runInner() {
            try {
                c cVarTake = this.a.take();
                try {
                    cVarTake.d = cVarTake.a.a.inflate(cVarTake.c, cVarTake.b, false);
                } catch (RuntimeException e) {
                    Log.w(r90.e, "Failed to inflate resource in the background! Retrying on the UI thread", e);
                }
                Message.obtain(cVarTake.a.b, 0, cVarTake).sendToTarget();
            } catch (InterruptedException e2) {
                Log.w(r90.e, e2);
            }
        }
    }

    public interface e {
        void onInflateFinished(@kya View view, @zj8 int i, @l1b ViewGroup viewGroup);
    }

    public r90(@kya Context context) {
        this.a = new b(context);
    }

    @xzg
    public void inflate(@zj8 int i, @l1b ViewGroup viewGroup, @kya e eVar) {
        if (eVar == null) {
            throw new NullPointerException("callback argument may not be null!");
        }
        c cVarObtainRequest = this.c.obtainRequest();
        cVarObtainRequest.a = this;
        cVarObtainRequest.c = i;
        cVarObtainRequest.b = viewGroup;
        cVarObtainRequest.e = eVar;
        this.c.enqueue(cVarObtainRequest);
    }
}
