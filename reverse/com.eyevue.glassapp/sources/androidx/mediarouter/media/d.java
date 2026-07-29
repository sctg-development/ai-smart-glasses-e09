package androidx.mediarouter.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import defpackage.d7a;
import defpackage.fpd;
import defpackage.k07;
import defpackage.kya;
import defpackage.l1b;
import defpackage.w3b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    public static final int F = 1;
    public static final int H = 2;
    public boolean C;
    public final Context a;
    public final C0169d b;
    public final c c;
    public a d;
    public d7a e;
    public boolean f;
    public androidx.mediarouter.media.e m;

    public static abstract class a {
        public void onDescriptorChanged(@kya d dVar, @l1b androidx.mediarouter.media.e eVar) {
        }
    }

    public final class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                d.this.a();
            } else {
                if (i != 2) {
                    return;
                }
                d.this.b();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.media.d$d, reason: collision with other inner class name */
    public static final class C0169d {
        public final ComponentName a;

        public C0169d(ComponentName componentName) {
            if (componentName == null) {
                throw new IllegalArgumentException("componentName must not be null");
            }
            this.a = componentName;
        }

        public ComponentName getComponentName() {
            return this.a;
        }

        public String getPackageName() {
            return this.a.getPackageName();
        }

        public String toString() {
            return "ProviderMetadata{ componentName=" + this.a.flattenToShortString() + " }";
        }
    }

    public static abstract class e {
        public boolean onControlRequest(Intent intent, @l1b g.d dVar) {
            return false;
        }

        public void onRelease() {
        }

        public void onSelect() {
        }

        public void onSetVolume(int i) {
        }

        @Deprecated
        public void onUnselect() {
        }

        public void onUpdateVolume(int i) {
        }

        public void onUnselect(int i) {
            onUnselect();
        }
    }

    public d(@kya Context context) {
        this(context, null);
    }

    public void a() {
        this.C = false;
        a aVar = this.d;
        if (aVar != null) {
            aVar.onDescriptorChanged(this, this.m);
        }
    }

    public void b() {
        this.f = false;
        onDiscoveryRequestChanged(this.e);
    }

    public final void c(@l1b d7a d7aVar) {
        this.e = d7aVar;
        if (this.f) {
            return;
        }
        this.f = true;
        this.c.sendEmptyMessage(2);
    }

    public final Context getContext() {
        return this.a;
    }

    @l1b
    public final androidx.mediarouter.media.e getDescriptor() {
        return this.m;
    }

    @l1b
    public final d7a getDiscoveryRequest() {
        return this.e;
    }

    public final Handler getHandler() {
        return this.c;
    }

    public final C0169d getMetadata() {
        return this.b;
    }

    @l1b
    public b onCreateDynamicGroupRouteController(@kya String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    @l1b
    public e onCreateRouteController(@kya String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    public void onDiscoveryRequestChanged(@l1b d7a d7aVar) {
    }

    public final void setCallback(@l1b a aVar) {
        g.a();
        this.d = aVar;
    }

    public final void setDescriptor(@l1b androidx.mediarouter.media.e eVar) {
        g.a();
        if (this.m != eVar) {
            this.m = eVar;
            if (this.C) {
                return;
            }
            this.C = true;
            this.c.sendEmptyMessage(1);
        }
    }

    public final void setDiscoveryRequest(d7a d7aVar) {
        g.a();
        if (w3b.equals(this.e, d7aVar)) {
            return;
        }
        c(d7aVar);
    }

    public d(Context context, C0169d c0169d) {
        this.c = new c();
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.a = context;
        if (c0169d == null) {
            this.b = new C0169d(new ComponentName(context, getClass()));
        } else {
            this.b = c0169d;
        }
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public e onCreateRouteController(@kya String str, @kya String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return onCreateRouteController(str);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    public static abstract class b extends e {
        public final Object a = new Object();

        @k07("mLock")
        public Executor b;

        @k07("mLock")
        public e c;

        @k07("mLock")
        public androidx.mediarouter.media.c d;

        @k07("mLock")
        public Collection<C0167d> e;

        public class a implements Runnable {
            public final /* synthetic */ e a;
            public final /* synthetic */ androidx.mediarouter.media.c b;
            public final /* synthetic */ Collection c;

            public a(e eVar, androidx.mediarouter.media.c cVar, Collection collection) {
                this.a = eVar;
                this.b = cVar;
                this.c = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.onRoutesChanged(b.this, this.b, this.c);
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.media.d$b$b, reason: collision with other inner class name */
        public class RunnableC0166b implements Runnable {
            public final /* synthetic */ e a;
            public final /* synthetic */ Collection b;

            public RunnableC0166b(e eVar, Collection collection) {
                this.a = eVar;
                this.b = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.onRoutesChanged(b.this, null, this.b);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ e a;
            public final /* synthetic */ androidx.mediarouter.media.c b;
            public final /* synthetic */ Collection c;

            public c(e eVar, androidx.mediarouter.media.c cVar, Collection collection) {
                this.a = eVar;
                this.b = cVar;
                this.c = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.onRoutesChanged(b.this, this.b, this.c);
            }
        }

        public interface e {
            void onRoutesChanged(b bVar, androidx.mediarouter.media.c cVar, Collection<C0167d> collection);
        }

        public void a(@kya Executor executor, @kya e eVar) {
            synchronized (this.a) {
                try {
                    if (executor == null) {
                        throw new NullPointerException("Executor shouldn't be null");
                    }
                    if (eVar == null) {
                        throw new NullPointerException("Listener shouldn't be null");
                    }
                    this.b = executor;
                    this.c = eVar;
                    Collection<C0167d> collection = this.e;
                    if (collection != null && !collection.isEmpty()) {
                        androidx.mediarouter.media.c cVar = this.d;
                        Collection<C0167d> collection2 = this.e;
                        this.d = null;
                        this.e = null;
                        this.b.execute(new a(eVar, cVar, collection2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @l1b
        public String getGroupableSelectionTitle() {
            return null;
        }

        @l1b
        public String getTransferableSectionTitle() {
            return null;
        }

        @Deprecated
        public final void notifyDynamicRoutesChanged(Collection<C0167d> collection) {
            synchronized (this.a) {
                try {
                    Executor executor = this.b;
                    if (executor != null) {
                        executor.execute(new RunnableC0166b(this.c, collection));
                    } else {
                        this.e = new ArrayList(collection);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public abstract void onAddMemberRoute(@kya String str);

        public abstract void onRemoveMemberRoute(String str);

        public abstract void onUpdateMemberRoutes(@l1b List<String> list);

        /* JADX INFO: renamed from: androidx.mediarouter.media.d$b$d, reason: collision with other inner class name */
        public static final class C0167d {
            public static final String g = "mrDescriptor";
            public static final String h = "selectionState";
            public static final String i = "isUnselectable";
            public static final String j = "isGroupable";
            public static final String k = "isTransferable";
            public static final int l = 0;
            public static final int m = 1;
            public static final int n = 2;
            public static final int o = 3;
            public final androidx.mediarouter.media.c a;
            public final int b;
            public final boolean c;
            public final boolean d;
            public final boolean e;
            public Bundle f;

            /* JADX INFO: renamed from: androidx.mediarouter.media.d$b$d$b, reason: collision with other inner class name */
            @fpd({fpd.a.LIBRARY})
            @Retention(RetentionPolicy.SOURCE)
            public @interface InterfaceC0168b {
            }

            public C0167d(androidx.mediarouter.media.c cVar, int i2, boolean z, boolean z2, boolean z3) {
                this.a = cVar;
                this.b = i2;
                this.c = z;
                this.d = z2;
                this.e = z3;
            }

            public static C0167d a(Bundle bundle) {
                if (bundle == null) {
                    return null;
                }
                return new C0167d(androidx.mediarouter.media.c.fromBundle(bundle.getBundle(g)), bundle.getInt(h, 1), bundle.getBoolean(i, false), bundle.getBoolean(j, false), bundle.getBoolean(k, false));
            }

            public Bundle b() {
                if (this.f == null) {
                    Bundle bundle = new Bundle();
                    this.f = bundle;
                    bundle.putBundle(g, this.a.asBundle());
                    this.f.putInt(h, this.b);
                    this.f.putBoolean(i, this.c);
                    this.f.putBoolean(j, this.d);
                    this.f.putBoolean(k, this.e);
                }
                return this.f;
            }

            @kya
            public androidx.mediarouter.media.c getRouteDescriptor() {
                return this.a;
            }

            public int getSelectionState() {
                return this.b;
            }

            public boolean isGroupable() {
                return this.d;
            }

            public boolean isTransferable() {
                return this.e;
            }

            public boolean isUnselectable() {
                return this.c;
            }

            /* JADX INFO: renamed from: androidx.mediarouter.media.d$b$d$a */
            public static final class a {
                public final androidx.mediarouter.media.c a;
                public int b;
                public boolean c;
                public boolean d;
                public boolean e;

                public a(androidx.mediarouter.media.c cVar) {
                    this.b = 1;
                    this.c = false;
                    this.d = false;
                    this.e = false;
                    this.a = cVar;
                }

                public C0167d build() {
                    return new C0167d(this.a, this.b, this.c, this.d, this.e);
                }

                public a setIsGroupable(boolean z) {
                    this.d = z;
                    return this;
                }

                public a setIsTransferable(boolean z) {
                    this.e = z;
                    return this;
                }

                public a setIsUnselectable(boolean z) {
                    this.c = z;
                    return this;
                }

                public a setSelectionState(int i) {
                    this.b = i;
                    return this;
                }

                public a(C0167d c0167d) {
                    this.b = 1;
                    this.c = false;
                    this.d = false;
                    this.e = false;
                    this.a = c0167d.getRouteDescriptor();
                    this.b = c0167d.getSelectionState();
                    this.c = c0167d.isUnselectable();
                    this.d = c0167d.isGroupable();
                    this.e = c0167d.isTransferable();
                }
            }
        }

        public final void notifyDynamicRoutesChanged(@kya androidx.mediarouter.media.c cVar, @kya Collection<C0167d> collection) {
            if (cVar == null) {
                throw new NullPointerException("groupRoute must not be null");
            }
            if (collection != null) {
                synchronized (this.a) {
                    try {
                        Executor executor = this.b;
                        if (executor != null) {
                            executor.execute(new c(this.c, cVar, collection));
                        } else {
                            this.d = cVar;
                            this.e = new ArrayList(collection);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            throw new NullPointerException("dynamicRoutes must not be null");
        }
    }
}
