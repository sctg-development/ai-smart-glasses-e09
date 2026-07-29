package defpackage;

import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n5d<T> implements bpb<T> {

    public class a implements jbb<T> {
        public final /* synthetic */ o5d a;

        public a(o5d o5dVar) {
            this.a = o5dVar;
        }

        @Override // defpackage.jbb
        public void subscribe(s7b<T> s7bVar) {
            try {
                n5d.this.a(s7bVar, this.a);
            } catch (DeadObjectException e) {
                s7bVar.tryOnError(n5d.this.b(e));
                zwd.e(e, "QueueOperation terminated with a DeadObjectException", new Object[0]);
            } catch (Throwable th) {
                s7bVar.tryOnError(th);
                zwd.e(th, "QueueOperation terminated with an unexpected exception", new Object[0]);
            }
        }
    }

    public abstract void a(s7b<T> s7bVar, o5d o5dVar) throws Throwable;

    public abstract d31 b(DeadObjectException deadObjectException);

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@kya bpb<?> bpbVar) {
        return compareTo2((bpb) bpbVar);
    }

    @Override // defpackage.bpb
    public fuc definedPriority() {
        return fuc.c;
    }

    @Override // defpackage.bpb
    public final c4b<T> run(o5d o5dVar) {
        return c4b.create(new a(o5dVar));
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@kya bpb bpbVar) {
        return bpbVar.definedPriority().a - definedPriority().a;
    }
}
