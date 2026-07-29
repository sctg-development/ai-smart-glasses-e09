package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class kgh {

    public static final class a implements yfe<View> {
        public final /* synthetic */ ViewGroup a;

        public a(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        @Override // defpackage.yfe
        @dza
        public Iterator<View> iterator() {
            return kgh.iterator(this.a);
        }
    }

    public static final class b extends ah8 implements gm6<View, Iterator<? extends View>> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Iterator<View> invoke(@dza View view) {
            yfe<View> children;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (children = kgh.getChildren(viewGroup)) == null) {
                return null;
            }
            return children.iterator();
        }
    }

    public static final class c implements Iterator<View>, fc8 {
        public int a;
        public final /* synthetic */ ViewGroup b;

        public c(ViewGroup viewGroup) {
            this.b = viewGroup;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.b;
            int i = this.a - 1;
            this.a = i;
            viewGroup.removeViewAt(i);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        @dza
        public View next() {
            ViewGroup viewGroup = this.b;
            int i = this.a;
            this.a = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,680:1\n127#2:681\n*E\n"})
    public static final class d implements yfe<View> {
        public final /* synthetic */ ViewGroup a;

        public d(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        @Override // defpackage.yfe
        @dza
        public Iterator<View> iterator() {
            return new jrg(kgh.getChildren(this.a).iterator(), b.a);
        }
    }

    public static final boolean contains(@dza ViewGroup viewGroup, @dza View view) {
        return viewGroup.indexOfChild(view) != -1;
    }

    public static final void forEach(@dza ViewGroup viewGroup, @dza gm6<? super View, u1h> gm6Var) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            gm6Var.invoke(viewGroup.getChildAt(i));
        }
    }

    public static final void forEachIndexed(@dza ViewGroup viewGroup, @dza wm6<? super Integer, ? super View, u1h> wm6Var) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            wm6Var.invoke(Integer.valueOf(i), viewGroup.getChildAt(i));
        }
    }

    @dza
    public static final View get(@dza ViewGroup viewGroup, int i) {
        View childAt = viewGroup.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + viewGroup.getChildCount());
    }

    @dza
    public static final yfe<View> getChildren(@dza ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    @dza
    public static final yfe<View> getDescendants(@dza ViewGroup viewGroup) {
        return new d(viewGroup);
    }

    @dza
    public static final lu7 getIndices(@dza ViewGroup viewGroup) {
        return y6d.until(0, viewGroup.getChildCount());
    }

    public static final int getSize(@dza ViewGroup viewGroup) {
        return viewGroup.getChildCount();
    }

    public static final boolean isEmpty(@dza ViewGroup viewGroup) {
        return viewGroup.getChildCount() == 0;
    }

    public static final boolean isNotEmpty(@dza ViewGroup viewGroup) {
        return viewGroup.getChildCount() != 0;
    }

    @dza
    public static final Iterator<View> iterator(@dza ViewGroup viewGroup) {
        return new c(viewGroup);
    }

    public static final void minusAssign(@dza ViewGroup viewGroup, @dza View view) {
        viewGroup.removeView(view);
    }

    public static final void plusAssign(@dza ViewGroup viewGroup, @dza View view) {
        viewGroup.addView(view);
    }

    public static final void setMargins(@dza ViewGroup.MarginLayoutParams marginLayoutParams, @v1d int i) {
        marginLayoutParams.setMargins(i, i, i, i);
    }

    public static final void updateMargins(@dza ViewGroup.MarginLayoutParams marginLayoutParams, @v1d int i, @v1d int i2, @v1d int i3, @v1d int i4) {
        marginLayoutParams.setMargins(i, i2, i3, i4);
    }

    public static /* synthetic */ void updateMargins$default(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = marginLayoutParams.leftMargin;
        }
        if ((i5 & 2) != 0) {
            i2 = marginLayoutParams.topMargin;
        }
        if ((i5 & 4) != 0) {
            i3 = marginLayoutParams.rightMargin;
        }
        if ((i5 & 8) != 0) {
            i4 = marginLayoutParams.bottomMargin;
        }
        marginLayoutParams.setMargins(i, i2, i3, i4);
    }

    public static final void updateMarginsRelative(@dza ViewGroup.MarginLayoutParams marginLayoutParams, @v1d int i, @v1d int i2, @v1d int i3, @v1d int i4) {
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.setMarginEnd(i3);
        marginLayoutParams.bottomMargin = i4;
    }

    public static /* synthetic */ void updateMarginsRelative$default(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = marginLayoutParams.getMarginStart();
        }
        if ((i5 & 2) != 0) {
            i2 = marginLayoutParams.topMargin;
        }
        if ((i5 & 4) != 0) {
            i3 = marginLayoutParams.getMarginEnd();
        }
        if ((i5 & 8) != 0) {
            i4 = marginLayoutParams.bottomMargin;
        }
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.setMarginEnd(i3);
        marginLayoutParams.bottomMargin = i4;
    }
}
