package androidx.lifecycle;

import defpackage.dza;
import defpackage.js8;
import defpackage.k1b;
import defpackage.t08;
import defpackage.uq3;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements n {

    @dza
    public final uq3 a;

    @k1b
    public final n b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j.a.values().length];
            try {
                iArr[j.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[j.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[j.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[j.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public d(@dza uq3 uq3Var, @k1b n nVar) {
        t08.checkNotNullParameter(uq3Var, "defaultLifecycleObserver");
        this.a = uq3Var;
        this.b = nVar;
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        switch (a.a[aVar.ordinal()]) {
            case 1:
                this.a.onCreate(js8Var);
                break;
            case 2:
                this.a.onStart(js8Var);
                break;
            case 3:
                this.a.onResume(js8Var);
                break;
            case 4:
                this.a.onPause(js8Var);
                break;
            case 5:
                this.a.onStop(js8Var);
                break;
            case 6:
                this.a.onDestroy(js8Var);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        n nVar = this.b;
        if (nVar != null) {
            nVar.onStateChanged(js8Var, aVar);
        }
    }
}
