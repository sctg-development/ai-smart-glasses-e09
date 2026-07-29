package defpackage;

import android.os.FileObserver;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nMulticastFileObserver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MulticastFileObserver.android.kt\nandroidx/datastore/core/MulticastFileObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n1855#2,2:146\n*S KotlinDebug\n*F\n+ 1 MulticastFileObserver.android.kt\nandroidx/datastore/core/MulticastFileObserver\n*L\n50#1:146,2\n*E\n"})
public final class ana extends FileObserver {

    @dza
    public static final a c = new a(null);

    @dza
    public static final Object d = new Object();

    @dza
    public static final Map<String, ana> e = new LinkedHashMap();

    @dza
    public final String a;

    @dza
    public final CopyOnWriteArrayList<gm6<String, u1h>> b;

    @p9f({"SMAP\nMulticastFileObserver.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MulticastFileObserver.android.kt\nandroidx/datastore/core/MulticastFileObserver$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n372#2,7:146\n1855#3,2:153\n*S KotlinDebug\n*F\n+ 1 MulticastFileObserver.android.kt\nandroidx/datastore/core/MulticastFileObserver$Companion\n*L\n103#1:146,7\n137#1:153,2\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: ana$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.datastore.core.MulticastFileObserver$Companion$observe$1", f = "MulticastFileObserver.android.kt", i = {0, 0}, l = {84, 85}, m = "invokeSuspend", n = {"$this$channelFlow", "disposeListener"}, s = {"L$0", "L$1"})
        public static final class C0012a extends yrf implements wm6<yvc<? super u1h>, uy2<? super u1h>, Object> {
            public Object a;
            public int b;
            public /* synthetic */ Object c;
            public final /* synthetic */ File d;

            /* JADX INFO: renamed from: ana$a$a$a, reason: collision with other inner class name */
            public static final class C0013a extends ah8 implements dm6<u1h> {
                public final /* synthetic */ b94 a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0013a(b94 b94Var) {
                    super(0);
                    this.a = b94Var;
                }

                @Override // defpackage.dm6
                public /* bridge */ /* synthetic */ u1h invoke() {
                    invoke2();
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.a.dispose();
                }
            }

            /* JADX INFO: renamed from: ana$a$a$b */
            public static final class b extends ah8 implements gm6<String, u1h> {
                public final /* synthetic */ File a;
                public final /* synthetic */ yvc<u1h> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(File file, yvc<? super u1h> yvcVar) {
                    super(1);
                    this.a = file;
                    this.b = yvcVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(String str) {
                    invoke2(str);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@k1b String str) {
                    if (t08.areEqual(str, this.a.getName())) {
                        ws1.trySendBlocking(this.b, u1h.a);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0012a(File file, uy2<? super C0012a> uy2Var) {
                super(2, uy2Var);
                this.d = file;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0012a c0012a = new C0012a(this.d, uy2Var);
                c0012a.c = obj;
                return c0012a;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza yvc<? super u1h> yvcVar, @k1b uy2<? super u1h> uy2Var) {
                return ((C0012a) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                b94 b94VarObserve;
                yvc yvcVar;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.b;
                if (i != 0) {
                    if (i == 1) {
                        b94VarObserve = (b94) this.a;
                        yvcVar = (yvc) this.c;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                yvc yvcVar2 = (yvc) this.c;
                b bVar = new b(this.d, yvcVar2);
                a aVar = ana.c;
                File parentFile = this.d.getParentFile();
                t08.checkNotNull(parentFile);
                b94VarObserve = aVar.observe(parentFile, bVar);
                u1h u1hVar = u1h.a;
                this.c = yvcVar2;
                this.a = b94VarObserve;
                this.b = 1;
                if (yvcVar2.send(u1hVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                yvcVar = yvcVar2;
                C0013a c0013a = new C0013a(b94VarObserve);
                this.c = null;
                this.a = null;
                this.b = 2;
                if (uvc.awaitClose(yvcVar, c0013a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @mkh
        public static /* synthetic */ void getFileObservers$datastore_core_release$annotations() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void observe$lambda$4(String str, gm6 gm6Var) {
            t08.checkNotNullParameter(gm6Var, "$observer");
            synchronized (ana.d) {
                try {
                    a aVar = ana.c;
                    ana anaVar = aVar.getFileObservers$datastore_core_release().get(str);
                    if (anaVar != null) {
                        anaVar.b.remove(gm6Var);
                        if (anaVar.b.isEmpty()) {
                            aVar.getFileObservers$datastore_core_release().remove(str);
                            anaVar.stopWatching();
                        }
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @dza
        public final Map<String, ana> getFileObservers$datastore_core_release() {
            return ana.e;
        }

        @vv1
        @dza
        public final iu5<u1h> observe(@dza File file) {
            t08.checkNotNullParameter(file, "file");
            return mv5.channelFlow(new C0012a(file, null));
        }

        @mkh
        public final void removeAllObservers$datastore_core_release() {
            synchronized (ana.d) {
                try {
                    Iterator<T> it = ana.c.getFileObservers$datastore_core_release().values().iterator();
                    while (it.hasNext()) {
                        ((ana) it.next()).stopWatching();
                    }
                    ana.c.getFileObservers$datastore_core_release().clear();
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @vv1
        public final b94 observe(File file, final gm6<? super String, u1h> gm6Var) {
            final String path = file.getCanonicalFile().getPath();
            synchronized (ana.d) {
                try {
                    Map<String, ana> fileObservers$datastore_core_release = ana.c.getFileObservers$datastore_core_release();
                    t08.checkNotNullExpressionValue(path, "key");
                    ana anaVar = fileObservers$datastore_core_release.get(path);
                    if (anaVar == null) {
                        anaVar = new ana(path, null);
                        fileObservers$datastore_core_release.put(path, anaVar);
                    }
                    ana anaVar2 = anaVar;
                    anaVar2.b.add(gm6Var);
                    if (anaVar2.b.size() == 1) {
                        anaVar2.startWatching();
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new b94() { // from class: zma
                @Override // defpackage.b94
                public final void dispose() {
                    ana.a.observe$lambda$4(path, gm6Var);
                }
            };
        }
    }

    public /* synthetic */ ana(String str, oo3 oo3Var) {
        this(str);
    }

    @dza
    public final String getPath() {
        return this.a;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i, @k1b String str) {
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            ((gm6) it.next()).invoke(str);
        }
    }

    private ana(String str) {
        super(str, 128);
        this.a = str;
        this.b = new CopyOnWriteArrayList<>();
    }
}
