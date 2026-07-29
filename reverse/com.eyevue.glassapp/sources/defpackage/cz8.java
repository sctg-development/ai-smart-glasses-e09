package defpackage;

import android.app.Activity;
import com.google.android.gms.common.api.internal.ActivityLifecycleObserver;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class cz8 extends Task<dz8> {
    public final Object a = new Object();

    @k07("lock")
    public dz8 b = dz8.g;
    public final TaskCompletionSource<dz8> c;
    public final Task<dz8> d;

    @k07("lock")
    public final Queue<a> e;

    public static class a {
        public Executor a;
        public inb<dz8> b;

        public a(@l1b Executor executor, inb<dz8> inbVar) {
            this.a = executor == null ? TaskExecutors.MAIN_THREAD : executor;
            this.b = inbVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$invokeAsync$0(dz8 dz8Var) {
            this.b.onProgress(dz8Var);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.b.equals(((a) obj).b);
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        public void invokeAsync(final dz8 dz8Var) {
            this.a.execute(new Runnable() { // from class: bz8
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$invokeAsync$0(dz8Var);
                }
            });
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public cz8() {
        TaskCompletionSource<dz8> taskCompletionSource = new TaskCompletionSource<>();
        this.c = taskCompletionSource;
        this.d = taskCompletionSource.getTask();
        this.e = new ArrayDeque();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: removeOnProgressListener, reason: merged with bridge method [inline-methods] */
    public void lambda$addOnProgressListener$0(@kya inb<dz8> inbVar) {
        synchronized (this.a) {
            this.e.remove(new a(null, inbVar));
        }
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnCanceledListener(@kya OnCanceledListener onCanceledListener) {
        return this.d.addOnCanceledListener(onCanceledListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnCompleteListener(@kya OnCompleteListener<dz8> onCompleteListener) {
        return this.d.addOnCompleteListener(onCompleteListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnFailureListener(@kya OnFailureListener onFailureListener) {
        return this.d.addOnFailureListener(onFailureListener);
    }

    @kya
    public cz8 addOnProgressListener(@kya inb<dz8> inbVar) {
        a aVar = new a(null, inbVar);
        synchronized (this.a) {
            this.e.add(aVar);
        }
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnSuccessListener(@kya OnSuccessListener<? super dz8> onSuccessListener) {
        return this.d.addOnSuccessListener(onSuccessListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWith(@kya Continuation<dz8, TContinuationResult> continuation) {
        return this.d.continueWith(continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@kya Continuation<dz8, Task<TContinuationResult>> continuation) {
        return this.d.continueWithTask(continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    @l1b
    public Exception getException() {
        return this.d.getException();
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isCanceled() {
        return this.d.isCanceled();
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isComplete() {
        return this.d.isComplete();
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isSuccessful() {
        return this.d.isSuccessful();
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@kya SuccessContinuation<dz8, TContinuationResult> successContinuation) {
        return this.d.onSuccessTask(successContinuation);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setException(@kya Exception exc) {
        synchronized (this.a) {
            try {
                dz8 dz8Var = new dz8(this.b.getDocumentsLoaded(), this.b.getTotalDocuments(), this.b.getBytesLoaded(), this.b.getTotalBytes(), exc, dz8.a.ERROR);
                this.b = dz8Var;
                Iterator<a> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().invokeAsync(dz8Var);
                }
                this.e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.setException(exc);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setResult(@kya dz8 dz8Var) {
        n80.hardAssert(dz8Var.getTaskState().equals(dz8.a.SUCCESS), "Expected success, but was " + dz8Var.getTaskState(), new Object[0]);
        synchronized (this.a) {
            try {
                this.b = dz8Var;
                Iterator<a> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().invokeAsync(this.b);
                }
                this.e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.setResult(dz8Var);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void updateProgress(@kya dz8 dz8Var) {
        synchronized (this.a) {
            try {
                this.b = dz8Var;
                Iterator<a> it = this.e.iterator();
                while (it.hasNext()) {
                    it.next().invokeAsync(dz8Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnCanceledListener(@kya Executor executor, @kya OnCanceledListener onCanceledListener) {
        return this.d.addOnCanceledListener(executor, onCanceledListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnCompleteListener(@kya Executor executor, @kya OnCompleteListener<dz8> onCompleteListener) {
        return this.d.addOnCompleteListener(executor, onCompleteListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnFailureListener(@kya Executor executor, @kya OnFailureListener onFailureListener) {
        return this.d.addOnFailureListener(executor, onFailureListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnSuccessListener(@kya Executor executor, @kya OnSuccessListener<? super dz8> onSuccessListener) {
        return this.d.addOnSuccessListener(executor, onSuccessListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWith(@kya Executor executor, @kya Continuation<dz8, TContinuationResult> continuation) {
        return this.d.continueWith(executor, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public <TContinuationResult> Task<TContinuationResult> continueWithTask(@kya Executor executor, @kya Continuation<dz8, Task<TContinuationResult>> continuation) {
        return this.d.continueWithTask(executor, continuation);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public <TContinuationResult> Task<TContinuationResult> onSuccessTask(@kya Executor executor, @kya SuccessContinuation<dz8, TContinuationResult> successContinuation) {
        return this.d.onSuccessTask(executor, successContinuation);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnCanceledListener(@kya Activity activity, @kya OnCanceledListener onCanceledListener) {
        return this.d.addOnCanceledListener(activity, onCanceledListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnCompleteListener(@kya Activity activity, @kya OnCompleteListener<dz8> onCompleteListener) {
        return this.d.addOnCompleteListener(activity, onCompleteListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnFailureListener(@kya Activity activity, @kya OnFailureListener onFailureListener) {
        return this.d.addOnFailureListener(activity, onFailureListener);
    }

    @Override // com.google.android.gms.tasks.Task
    @kya
    public Task<dz8> addOnSuccessListener(@kya Activity activity, @kya OnSuccessListener<? super dz8> onSuccessListener) {
        return this.d.addOnSuccessListener(activity, onSuccessListener);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.gms.tasks.Task
    @kya
    public dz8 getResult() {
        return this.d.getResult();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.gms.tasks.Task
    @kya
    public <X extends Throwable> dz8 getResult(@kya Class<X> cls) throws Throwable {
        return this.d.getResult(cls);
    }

    @kya
    public cz8 addOnProgressListener(@kya Executor executor, @kya inb<dz8> inbVar) {
        a aVar = new a(executor, inbVar);
        synchronized (this.a) {
            this.e.add(aVar);
        }
        return this;
    }

    @kya
    public cz8 addOnProgressListener(@kya Activity activity, @kya final inb<dz8> inbVar) {
        a aVar = new a(null, inbVar);
        synchronized (this.a) {
            this.e.add(aVar);
        }
        ActivityLifecycleObserver.of(activity).onStopCallOnce(new Runnable() { // from class: az8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addOnProgressListener$0(inbVar);
            }
        });
        return this;
    }
}
