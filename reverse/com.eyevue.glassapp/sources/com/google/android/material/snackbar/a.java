package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import defpackage.kya;
import defpackage.l1b;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final int e = 0;
    public static final int f = 1500;
    public static final int g = 2750;
    public static a h;

    @kya
    public final Object a = new Object();

    @kya
    public final Handler b = new Handler(Looper.getMainLooper(), new C0254a());

    @l1b
    public c c;

    @l1b
    public c d;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$a, reason: collision with other inner class name */
    public class C0254a implements Handler.Callback {
        public C0254a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            if (message.what != 0) {
                return false;
            }
            a.this.b((c) message.obj);
            return true;
        }
    }

    public interface b {
        void dismiss(int i);

        void show();
    }

    public static class c {

        @kya
        public final WeakReference<b> a;
        public int b;
        public boolean c;

        public c(int i, b bVar) {
            this.a = new WeakReference<>(bVar);
            this.b = i;
        }

        public boolean a(@l1b b bVar) {
            return bVar != null && this.a.get() == bVar;
        }
    }

    private a() {
    }

    public static a a() {
        if (h == null) {
            h = new a();
        }
        return h;
    }

    private boolean cancelSnackbarLocked(@kya c cVar, int i) {
        b bVar = cVar.a.get();
        if (bVar == null) {
            return false;
        }
        this.b.removeCallbacksAndMessages(cVar);
        bVar.dismiss(i);
        return true;
    }

    private boolean isCurrentSnackbarLocked(b bVar) {
        c cVar = this.c;
        return cVar != null && cVar.a(bVar);
    }

    private boolean isNextSnackbarLocked(b bVar) {
        c cVar = this.d;
        return cVar != null && cVar.a(bVar);
    }

    private void scheduleTimeoutLocked(@kya c cVar) {
        int i = cVar.b;
        if (i == -2) {
            return;
        }
        if (i <= 0) {
            i = i == -1 ? 1500 : g;
        }
        this.b.removeCallbacksAndMessages(cVar);
        Handler handler = this.b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i);
    }

    private void showNextSnackbarLocked() {
        c cVar = this.d;
        if (cVar != null) {
            this.c = cVar;
            this.d = null;
            b bVar = cVar.a.get();
            if (bVar != null) {
                bVar.show();
            } else {
                this.c = null;
            }
        }
    }

    public void b(@kya c cVar) {
        synchronized (this.a) {
            try {
                if (this.c == cVar || this.d == cVar) {
                    cancelSnackbarLocked(cVar, 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dismiss(b bVar, int i) {
        synchronized (this.a) {
            try {
                if (isCurrentSnackbarLocked(bVar)) {
                    cancelSnackbarLocked(this.c, i);
                } else if (isNextSnackbarLocked(bVar)) {
                    cancelSnackbarLocked(this.d, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isCurrent(b bVar) {
        boolean zIsCurrentSnackbarLocked;
        synchronized (this.a) {
            zIsCurrentSnackbarLocked = isCurrentSnackbarLocked(bVar);
        }
        return zIsCurrentSnackbarLocked;
    }

    public boolean isCurrentOrNext(b bVar) {
        boolean z;
        synchronized (this.a) {
            try {
                z = isCurrentSnackbarLocked(bVar) || isNextSnackbarLocked(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void onDismissed(b bVar) {
        synchronized (this.a) {
            try {
                if (isCurrentSnackbarLocked(bVar)) {
                    this.c = null;
                    if (this.d != null) {
                        showNextSnackbarLocked();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onShown(b bVar) {
        synchronized (this.a) {
            try {
                if (isCurrentSnackbarLocked(bVar)) {
                    scheduleTimeoutLocked(this.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void pauseTimeout(b bVar) {
        synchronized (this.a) {
            try {
                if (isCurrentSnackbarLocked(bVar)) {
                    c cVar = this.c;
                    if (!cVar.c) {
                        cVar.c = true;
                        this.b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void restoreTimeoutIfPaused(b bVar) {
        synchronized (this.a) {
            try {
                if (isCurrentSnackbarLocked(bVar)) {
                    c cVar = this.c;
                    if (cVar.c) {
                        cVar.c = false;
                        scheduleTimeoutLocked(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void show(int i, b bVar) {
        synchronized (this.a) {
            try {
                if (isCurrentSnackbarLocked(bVar)) {
                    c cVar = this.c;
                    cVar.b = i;
                    this.b.removeCallbacksAndMessages(cVar);
                    scheduleTimeoutLocked(this.c);
                    return;
                }
                if (isNextSnackbarLocked(bVar)) {
                    this.d.b = i;
                } else {
                    this.d = new c(i, bVar);
                }
                c cVar2 = this.c;
                if (cVar2 == null || !cancelSnackbarLocked(cVar2, 4)) {
                    this.c = null;
                    showNextSnackbarLocked();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
