package androidx.mediarouter.media;

import android.content.Context;
import defpackage.l1b;
import defpackage.smd;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    public final Context a;
    public final Object b;
    public d c;

    @smd(16)
    public static class a extends o {
        public final Object d;
        public final Object e;
        public final Object f;
        public boolean g;

        /* JADX INFO: renamed from: androidx.mediarouter.media.o$a$a, reason: collision with other inner class name */
        public static final class C0176a implements j.i {
            public final WeakReference<a> a;

            public C0176a(a aVar) {
                this.a = new WeakReference<>(aVar);
            }

            @Override // androidx.mediarouter.media.j.i
            public void onVolumeSetRequest(Object obj, int i) {
                d dVar;
                a aVar = this.a.get();
                if (aVar == null || (dVar = aVar.c) == null) {
                    return;
                }
                dVar.onVolumeSetRequest(i);
            }

            @Override // androidx.mediarouter.media.j.i
            public void onVolumeUpdateRequest(Object obj, int i) {
                d dVar;
                a aVar = this.a.get();
                if (aVar == null || (dVar = aVar.c) == null) {
                    return;
                }
                dVar.onVolumeUpdateRequest(i);
            }
        }

        public a(Context context, Object obj) {
            super(context, obj);
            Object mediaRouter = j.getMediaRouter(context);
            this.d = mediaRouter;
            Object objCreateRouteCategory = j.createRouteCategory(mediaRouter, "", false);
            this.e = objCreateRouteCategory;
            this.f = j.createUserRoute(mediaRouter, objCreateRouteCategory);
        }

        @Override // androidx.mediarouter.media.o
        public void setPlaybackInfo(c cVar) {
            j.h.setVolume(this.f, cVar.a);
            j.h.setVolumeMax(this.f, cVar.b);
            j.h.setVolumeHandling(this.f, cVar.c);
            j.h.setPlaybackStream(this.f, cVar.d);
            j.h.setPlaybackType(this.f, cVar.e);
            if (this.g) {
                return;
            }
            this.g = true;
            j.h.setVolumeCallback(this.f, j.createVolumeCallback(new C0176a(this)));
            j.h.setRemoteControlClient(this.f, this.b);
        }
    }

    public static class b extends o {
        public b(Context context, Object obj) {
            super(context, obj);
        }
    }

    public static final class c {
        public int a;
        public int b;
        public int c = 0;
        public int d = 3;
        public int e = 1;

        @l1b
        public String f;
    }

    public interface d {
        void onVolumeSetRequest(int i);

        void onVolumeUpdateRequest(int i);
    }

    public o(Context context, Object obj) {
        this.a = context;
        this.b = obj;
    }

    public static o obtain(Context context, Object obj) {
        return new a(context, obj);
    }

    public Object getRemoteControlClient() {
        return this.b;
    }

    public void setPlaybackInfo(c cVar) {
    }

    public void setVolumeCallback(d dVar) {
        this.c = dVar;
    }
}
