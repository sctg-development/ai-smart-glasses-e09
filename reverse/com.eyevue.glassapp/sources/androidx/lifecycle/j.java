package androidx.lifecycle;

import androidx.lifecycle.j;
import defpackage.be9;
import defpackage.dza;
import defpackage.eff;
import defpackage.fpd;
import defpackage.gff;
import defpackage.is8;
import defpackage.js8;
import defpackage.k1b;
import defpackage.kqa;
import defpackage.lb8;
import defpackage.mv5;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.t08;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Lifecycle.kt\nandroidx/lifecycle/Lifecycle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,390:1\n1#2:391\n*E\n"})
public abstract class j {

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public AtomicReference<Object> a = new AtomicReference<>(null);

    public enum a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;


        @dza
        public static final C0134a Companion = new C0134a(null);

        /* JADX INFO: renamed from: androidx.lifecycle.j$a$a, reason: collision with other inner class name */
        public static final class C0134a {

            /* JADX INFO: renamed from: androidx.lifecycle.j$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0135a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.CREATED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.STARTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.RESUMED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.DESTROYED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.INITIALIZED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    a = iArr;
                }
            }

            public /* synthetic */ C0134a(oo3 oo3Var) {
                this();
            }

            @lb8
            @k1b
            public final a downFrom(@dza b bVar) {
                t08.checkNotNullParameter(bVar, androidx.media3.exoplayer.offline.a.n);
                int i = C0135a.a[bVar.ordinal()];
                if (i == 1) {
                    return a.ON_DESTROY;
                }
                if (i == 2) {
                    return a.ON_STOP;
                }
                if (i != 3) {
                    return null;
                }
                return a.ON_PAUSE;
            }

            @lb8
            @k1b
            public final a downTo(@dza b bVar) {
                t08.checkNotNullParameter(bVar, androidx.media3.exoplayer.offline.a.n);
                int i = C0135a.a[bVar.ordinal()];
                if (i == 1) {
                    return a.ON_STOP;
                }
                if (i == 2) {
                    return a.ON_PAUSE;
                }
                if (i != 4) {
                    return null;
                }
                return a.ON_DESTROY;
            }

            @lb8
            @k1b
            public final a upFrom(@dza b bVar) {
                t08.checkNotNullParameter(bVar, androidx.media3.exoplayer.offline.a.n);
                int i = C0135a.a[bVar.ordinal()];
                if (i == 1) {
                    return a.ON_START;
                }
                if (i == 2) {
                    return a.ON_RESUME;
                }
                if (i != 5) {
                    return null;
                }
                return a.ON_CREATE;
            }

            @lb8
            @k1b
            public final a upTo(@dza b bVar) {
                t08.checkNotNullParameter(bVar, androidx.media3.exoplayer.offline.a.n);
                int i = C0135a.a[bVar.ordinal()];
                if (i == 1) {
                    return a.ON_CREATE;
                }
                if (i == 2) {
                    return a.ON_START;
                }
                if (i != 3) {
                    return null;
                }
                return a.ON_RESUME;
            }

            private C0134a() {
            }
        }

        public /* synthetic */ class b {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                a = iArr;
            }
        }

        @lb8
        @k1b
        public static final a downFrom(@dza b bVar) {
            return Companion.downFrom(bVar);
        }

        @lb8
        @k1b
        public static final a downTo(@dza b bVar) {
            return Companion.downTo(bVar);
        }

        @lb8
        @k1b
        public static final a upFrom(@dza b bVar) {
            return Companion.upFrom(bVar);
        }

        @lb8
        @k1b
        public static final a upTo(@dza b bVar) {
            return Companion.upTo(bVar);
        }

        @dza
        public final b getTargetState() {
            switch (b.a[ordinal()]) {
                case 1:
                case 2:
                    return b.CREATED;
                case 3:
                case 4:
                    return b.STARTED;
                case 5:
                    return b.RESUMED;
                case 6:
                    return b.DESTROYED;
                default:
                    throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }

    public enum b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public final boolean isAtLeast(@dza b bVar) {
            t08.checkNotNullParameter(bVar, androidx.media3.exoplayer.offline.a.n);
            return compareTo(bVar) >= 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _get_currentStateFlow_$lambda$0(kqa kqaVar, js8 js8Var, a aVar) {
        t08.checkNotNullParameter(kqaVar, "$mutableStateFlow");
        t08.checkNotNullParameter(js8Var, "<anonymous parameter 0>");
        t08.checkNotNullParameter(aVar, "event");
        kqaVar.setValue(aVar.getTargetState());
    }

    @be9
    public abstract void addObserver(@dza is8 is8Var);

    @be9
    @dza
    public abstract b getCurrentState();

    @dza
    public eff<b> getCurrentStateFlow() {
        final kqa kqaVarMutableStateFlow = gff.MutableStateFlow(getCurrentState());
        addObserver(new n() { // from class: wr8
            @Override // androidx.lifecycle.n
            public final void onStateChanged(js8 js8Var, j.a aVar) {
                j._get_currentStateFlow_$lambda$0(kqaVarMutableStateFlow, js8Var, aVar);
            }
        });
        return mv5.asStateFlow(kqaVarMutableStateFlow);
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public final AtomicReference<Object> getInternalScopeRef() {
        return this.a;
    }

    @be9
    public abstract void removeObserver(@dza is8 is8Var);

    @fpd({fpd.a.LIBRARY_GROUP})
    public final void setInternalScopeRef(@dza AtomicReference<Object> atomicReference) {
        t08.checkNotNullParameter(atomicReference, "<set-?>");
        this.a = atomicReference;
    }
}
