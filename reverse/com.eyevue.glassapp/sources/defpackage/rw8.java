package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import com.bumptech.glide.RequestBuilder;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
public class rw8<T> implements AbsListView.OnScrollListener {
    public final int a;
    public final d b;
    public final zld c;
    public final a<T> d;
    public final b<T> e;
    public int f;
    public int g;
    public int i;
    public int h = -1;
    public boolean j = true;

    public interface a<U> {
        @kya
        List<U> getPreloadItems(int i);

        @l1b
        RequestBuilder<?> getPreloadRequestBuilder(@kya U u);
    }

    public interface b<T> {
        @l1b
        int[] getPreloadSize(@kya T t, int i, int i2);
    }

    public static final class c implements kxf<Object> {
        public int a;
        public int b;

        @l1b
        public jld c;

        @Override // defpackage.kxf
        @l1b
        public jld getRequest() {
            return this.c;
        }

        @Override // defpackage.kxf
        public void getSize(@kya e4f e4fVar) {
            e4fVar.onSizeReady(this.b, this.a);
        }

        @Override // defpackage.hs8
        public void onDestroy() {
        }

        @Override // defpackage.kxf
        public void onLoadCleared(@l1b Drawable drawable) {
        }

        @Override // defpackage.kxf
        public void onLoadFailed(@l1b Drawable drawable) {
        }

        @Override // defpackage.kxf
        public void onLoadStarted(@l1b Drawable drawable) {
        }

        @Override // defpackage.kxf
        public void onResourceReady(@kya Object obj, @l1b jog<? super Object> jogVar) {
        }

        @Override // defpackage.hs8
        public void onStart() {
        }

        @Override // defpackage.hs8
        public void onStop() {
        }

        @Override // defpackage.kxf
        public void removeCallback(@kya e4f e4fVar) {
        }

        @Override // defpackage.kxf
        public void setRequest(@l1b jld jldVar) {
            this.c = jldVar;
        }
    }

    public static final class d {
        public final Queue<c> a;

        public d(int i) {
            this.a = z8h.createQueue(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.a.offer(new c());
            }
        }

        public c next(int i, int i2) {
            c cVarPoll = this.a.poll();
            this.a.offer(cVarPoll);
            cVarPoll.b = i;
            cVarPoll.a = i2;
            return cVarPoll;
        }
    }

    public rw8(@kya zld zldVar, @kya a<T> aVar, @kya b<T> bVar, int i) {
        this.c = zldVar;
        this.d = aVar;
        this.e = bVar;
        this.a = i;
        this.b = new d(i + 1);
    }

    private void cancelAll() {
        for (int i = 0; i < this.b.a.size(); i++) {
            this.c.clear(this.b.next(0, 0));
        }
    }

    private void preload(int i, boolean z) {
        if (this.j != z) {
            this.j = z;
            cancelAll();
        }
        preload(i, (z ? this.a : -this.a) + i);
    }

    private void preloadAdapterPosition(List<T> list, int i, boolean z) {
        int size = list.size();
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                preloadItem(list.get(i2), i, i2);
            }
            return;
        }
        for (int i3 = size - 1; i3 >= 0; i3--) {
            preloadItem(list.get(i3), i, i3);
        }
    }

    private void preloadItem(@l1b T t, int i, int i2) {
        int[] preloadSize;
        RequestBuilder<?> preloadRequestBuilder;
        if (t == null || (preloadSize = this.e.getPreloadSize(t, i, i2)) == null || (preloadRequestBuilder = this.d.getPreloadRequestBuilder(t)) == null) {
            return;
        }
        preloadRequestBuilder.into(this.b.next(preloadSize[0], preloadSize[1]));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        this.i = i3;
        int i4 = this.h;
        if (i > i4) {
            preload(i2 + i, true);
        } else if (i < i4) {
            preload(i, false);
        }
        this.h = i;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
    }

    private void preload(int i, int i2) {
        int iMin;
        int iMax;
        if (i < i2) {
            iMax = Math.max(this.f, i);
            iMin = i2;
        } else {
            iMin = Math.min(this.g, i);
            iMax = i2;
        }
        int iMin2 = Math.min(this.i, iMin);
        int iMin3 = Math.min(this.i, Math.max(0, iMax));
        if (i < i2) {
            for (int i3 = iMin3; i3 < iMin2; i3++) {
                preloadAdapterPosition(this.d.getPreloadItems(i3), i3, true);
            }
        } else {
            for (int i4 = iMin2 - 1; i4 >= iMin3; i4--) {
                preloadAdapterPosition(this.d.getPreloadItems(i4), i4, false);
            }
        }
        this.g = iMin3;
        this.f = iMin2;
    }
}
