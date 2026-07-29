package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class lab<T> extends BaseAdapter {
    public List<T> a;
    public kab.a b;
    public final Context c;
    public final int d;
    public final int e;
    public final int f;
    public final LayoutInflater m;

    public class a extends kab.a {
        public a() {
        }

        @Override // kab.a
        public void onChanged(kab kabVar) {
            lab.this.notifyDataSetChanged();
        }

        @Override // kab.a
        public void onItemRangeChanged(kab kabVar, int i, int i2) {
            lab.this.notifyDataSetChanged();
        }

        @Override // kab.a
        public void onItemRangeInserted(kab kabVar, int i, int i2) {
            lab.this.notifyDataSetChanged();
        }

        @Override // kab.a
        public void onItemRangeMoved(kab kabVar, int i, int i2, int i3) {
            lab.this.notifyDataSetChanged();
        }

        @Override // kab.a
        public void onItemRangeRemoved(kab kabVar, int i, int i2) {
            lab.this.notifyDataSetChanged();
        }
    }

    public lab(Context context, List<T> list, int i, int i2, int i3) {
        this.c = context;
        this.e = i;
        this.d = i2;
        this.f = i3;
        this.m = i == 0 ? null : (LayoutInflater) context.getSystemService("layout_inflater");
        setList(list);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        return getViewForResource(this.d, i, view, viewGroup);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        return getViewForResource(this.e, i, view, viewGroup);
    }

    public View getViewForResource(int i, int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = i == 0 ? new TextView(this.c) : this.m.inflate(i, viewGroup, false);
        }
        int i3 = this.f;
        TextView textView = (TextView) (i3 == 0 ? view : view.findViewById(i3));
        T t = this.a.get(i2);
        textView.setText(t instanceof CharSequence ? (CharSequence) t : String.valueOf(t));
        return view;
    }

    public void setList(List<T> list) {
        List<T> list2 = this.a;
        if (list2 == list) {
            return;
        }
        if (list2 instanceof kab) {
            ((kab) list2).removeOnListChangedCallback(this.b);
        }
        this.a = list;
        if (list instanceof kab) {
            if (this.b == null) {
                this.b = new a();
            }
            ((kab) this.a).addOnListChangedCallback(this.b);
        }
        notifyDataSetChanged();
    }
}
