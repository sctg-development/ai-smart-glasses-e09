package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class msa implements Runnable {
    public final String a;

    public msa(String str) {
        this.a = str;
    }

    public abstract void a();

    public abstract void b(InterruptedException interruptedException);

    public abstract void execute() throws InterruptedException;

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            try {
                execute();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                b(e);
            }
        } finally {
            Thread.currentThread().setName(name);
            a();
        }
    }
}
