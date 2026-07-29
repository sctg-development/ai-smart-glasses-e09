package defpackage;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface vj4 {

    public static class a {
        public final int a;

        @l1b
        public final q8a.b b;
        public final CopyOnWriteArrayList<C0738a> c;

        /* JADX INFO: renamed from: vj4$a$a, reason: collision with other inner class name */
        public static final class C0738a {
            public Handler a;
            public vj4 b;

            public C0738a(Handler handler, vj4 vj4Var) {
                this.a = handler;
                this.b = vj4Var;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$drmKeysLoaded$1(vj4 vj4Var) {
            vj4Var.onDrmKeysLoaded(this.a, this.b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$drmKeysRemoved$4(vj4 vj4Var) {
            vj4Var.onDrmKeysRemoved(this.a, this.b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$drmKeysRestored$3(vj4 vj4Var) {
            vj4Var.onDrmKeysRestored(this.a, this.b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$drmSessionAcquired$0(vj4 vj4Var, int i) {
            vj4Var.onDrmSessionAcquired(this.a, this.b, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$drmSessionManagerError$2(vj4 vj4Var, Exception exc) {
            vj4Var.onDrmSessionManagerError(this.a, this.b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$drmSessionReleased$5(vj4 vj4Var) {
            vj4Var.onDrmSessionReleased(this.a, this.b);
        }

        public void addEventListener(Handler handler, vj4 vj4Var) {
            r80.checkNotNull(handler);
            r80.checkNotNull(vj4Var);
            this.c.add(new C0738a(handler, vj4Var));
        }

        public void drmKeysLoaded() {
            for (C0738a c0738a : this.c) {
                final vj4 vj4Var = c0738a.b;
                x8h.postOrRun(c0738a.a, new Runnable() { // from class: tj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$drmKeysLoaded$1(vj4Var);
                    }
                });
            }
        }

        public void drmKeysRemoved() {
            for (C0738a c0738a : this.c) {
                final vj4 vj4Var = c0738a.b;
                x8h.postOrRun(c0738a.a, new Runnable() { // from class: qj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$drmKeysRemoved$4(vj4Var);
                    }
                });
            }
        }

        public void drmKeysRestored() {
            for (C0738a c0738a : this.c) {
                final vj4 vj4Var = c0738a.b;
                x8h.postOrRun(c0738a.a, new Runnable() { // from class: rj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$drmKeysRestored$3(vj4Var);
                    }
                });
            }
        }

        public void drmSessionAcquired(final int i) {
            for (C0738a c0738a : this.c) {
                final vj4 vj4Var = c0738a.b;
                x8h.postOrRun(c0738a.a, new Runnable() { // from class: sj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$drmSessionAcquired$0(vj4Var, i);
                    }
                });
            }
        }

        public void drmSessionManagerError(final Exception exc) {
            for (C0738a c0738a : this.c) {
                final vj4 vj4Var = c0738a.b;
                x8h.postOrRun(c0738a.a, new Runnable() { // from class: pj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$drmSessionManagerError$2(vj4Var, exc);
                    }
                });
            }
        }

        public void drmSessionReleased() {
            for (C0738a c0738a : this.c) {
                final vj4 vj4Var = c0738a.b;
                x8h.postOrRun(c0738a.a, new Runnable() { // from class: uj4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$drmSessionReleased$5(vj4Var);
                    }
                });
            }
        }

        public void removeEventListener(vj4 vj4Var) {
            for (C0738a c0738a : this.c) {
                if (c0738a.b == vj4Var) {
                    this.c.remove(c0738a);
                }
            }
        }

        @vv1
        public a withParameters(int i, @l1b q8a.b bVar) {
            return new a(this.c, i, bVar);
        }

        private a(CopyOnWriteArrayList<C0738a> copyOnWriteArrayList, int i, @l1b q8a.b bVar) {
            this.c = copyOnWriteArrayList;
            this.a = i;
            this.b = bVar;
        }
    }

    default void onDrmKeysLoaded(int i, @l1b q8a.b bVar) {
    }

    default void onDrmKeysRemoved(int i, @l1b q8a.b bVar) {
    }

    default void onDrmKeysRestored(int i, @l1b q8a.b bVar) {
    }

    default void onDrmSessionAcquired(int i, @l1b q8a.b bVar, int i2) {
    }

    default void onDrmSessionManagerError(int i, @l1b q8a.b bVar, Exception exc) {
    }

    default void onDrmSessionReleased(int i, @l1b q8a.b bVar) {
    }
}
