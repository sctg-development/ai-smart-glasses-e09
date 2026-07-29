package defpackage;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:listSelector", method = "setSelector", type = AbsListView.class), @r01(attribute = "android:scrollingCache", method = "setScrollingCacheEnabled", type = AbsListView.class), @r01(attribute = "android:smoothScrollbar", method = "setSmoothScrollbarEnabled", type = AbsListView.class), @r01(attribute = "android:onMovedToScrapHeap", method = "setRecyclerListener", type = AbsListView.class)})
@fpd({fpd.a.LIBRARY})
public class n {

    public class a implements AbsListView.OnScrollListener {
        public final /* synthetic */ c a;
        public final /* synthetic */ b b;

        public a(c cVar, b bVar) {
            this.a = cVar;
            this.b = bVar;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
            b bVar = this.b;
            if (bVar != null) {
                bVar.onScroll(absListView, i, i2, i3);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            c cVar = this.a;
            if (cVar != null) {
                cVar.onScrollStateChanged(absListView, i);
            }
        }
    }

    public interface b {
        void onScroll(AbsListView absListView, int i, int i2, int i3);
    }

    public interface c {
        void onScrollStateChanged(AbsListView absListView, int i);
    }

    @l01(requireAll = false, value = {"android:onScroll", "android:onScrollStateChanged"})
    public static void setOnScroll(AbsListView absListView, b bVar, c cVar) {
        absListView.setOnScrollListener(new a(cVar, bVar));
    }
}
