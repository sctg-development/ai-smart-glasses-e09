package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class my8 {

    /* JADX INFO: Add missing generic type declarations: [In] */
    public class a<In> implements xgb<In> {
        public Out a = null;
        public final /* synthetic */ pyf b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ vn6 d;
        public final /* synthetic */ x9a e;

        /* JADX INFO: renamed from: my8$a$a, reason: collision with other inner class name */
        public class RunnableC0546a implements Runnable {
            public final /* synthetic */ Object a;

            public RunnableC0546a(final Object val$input) {
                this.a = val$input;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v3, types: [Out, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                synchronized (a.this.c) {
                    try {
                        ?? Apply = a.this.d.apply(this.a);
                        a aVar = a.this;
                        Out out = aVar.a;
                        if (out == 0 && Apply != 0) {
                            aVar.a = Apply;
                            aVar.e.postValue(Apply);
                        } else if (out != 0 && !out.equals(Apply)) {
                            a aVar2 = a.this;
                            aVar2.a = Apply;
                            aVar2.e.postValue(Apply);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public a(final pyf val$workTaskExecutor, final Object val$lock, final vn6 val$mappingMethod, final x9a val$outputLiveData) {
            this.b = val$workTaskExecutor;
            this.c = val$lock;
            this.d = val$mappingMethod;
            this.e = val$outputLiveData;
        }

        @Override // defpackage.xgb
        public void onChanged(@l1b final In input) {
            this.b.executeOnBackgroundThread(new RunnableC0546a(input));
        }
    }

    private my8() {
    }

    public static <In, Out> q<Out> dedupedMappedLiveDataFor(@kya q<In> inputLiveData, @kya final vn6<In, Out> mappingMethod, @kya final pyf workTaskExecutor) {
        Object obj = new Object();
        x9a x9aVar = new x9a();
        x9aVar.addSource(inputLiveData, new a(workTaskExecutor, obj, mappingMethod, x9aVar));
        return x9aVar;
    }
}
