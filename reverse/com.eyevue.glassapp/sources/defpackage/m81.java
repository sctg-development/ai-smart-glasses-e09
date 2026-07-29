package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.ItemsParams;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class m81 extends ListView implements b48 {
    public BaseAdapter a;
    public DialogParams b;
    public ItemsParams c;
    public int d;
    public int e;

    public static class a<T> extends BaseAdapter {
        public Context a;
        public List<T> b;
        public ItemsParams c;

        /* JADX INFO: renamed from: m81$a$a, reason: collision with other inner class name */
        public class C0540a {
            public TextView a;

            public C0540a() {
            }
        }

        public a(Context context, ItemsParams itemsParams) {
            this.a = context;
            this.c = itemsParams;
            Object obj = itemsParams.a;
            if (obj != null && (obj instanceof Iterable)) {
                this.b = (List) obj;
            } else {
                if (obj == null || !obj.getClass().isArray()) {
                    throw new IllegalArgumentException("entity must be an Array or an Iterable.");
                }
                this.b = Arrays.asList((Object[]) obj);
            }
        }

        private void bindView(int i, a<T>.C0540a c0540a) {
            T item = getItem(i);
            c0540a.a.setText(String.valueOf(item instanceof sx1 ? ((sx1) item).getItemLabel() : item.toString()));
            tx1 tx1Var = this.c.Y;
            if (tx1Var != null) {
                tx1Var.onBinder(c0540a.a, item, i);
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<T> list = this.b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public T getItem(int i) {
            List<T> list = this.b;
            if (list != null) {
                return list.get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2;
            a<T>.C0540a c0540a;
            if (view == null) {
                c0540a = new C0540a();
                TextView textView = new TextView(this.a);
                textView.setGravity(17);
                textView.setTextSize(this.c.m);
                textView.setTextColor(this.c.f);
                textView.setHeight(com.mylhyl.circledialog.a.dp2px(this.a, this.c.b));
                int[] iArr = this.c.d;
                if (iArr != null) {
                    textView.setPadding(com.mylhyl.circledialog.a.dp2px(this.a, iArr[0]), com.mylhyl.circledialog.a.dp2px(this.a, this.c.d[1]), com.mylhyl.circledialog.a.dp2px(this.a, this.c.d[2]), com.mylhyl.circledialog.a.dp2px(this.a, this.c.d[3]));
                }
                int i2 = this.c.X;
                if (i2 != 0) {
                    textView.setGravity(i2);
                }
                c0540a.a = textView;
                textView.setTag(c0540a);
                view2 = textView;
            } else {
                view2 = view;
                c0540a = (C0540a) view.getTag();
            }
            bindView(i, c0540a);
            return view2;
        }
    }

    public m81(Context context, DialogParams dialogParams, ItemsParams itemsParams) {
        super(context);
        this.b = dialogParams;
        this.c = itemsParams;
        init();
    }

    private void init() {
        ItemsParams itemsParams = this.c;
        int i = itemsParams.e;
        if (i == 0) {
            i = this.b.H;
        }
        this.d = i;
        int i2 = itemsParams.C;
        if (i2 == 0) {
            i2 = this.b.Q;
        }
        this.e = i2;
        setBackgroundColor(i);
        setSelector(new qx1(0, this.e));
        setDivider(new ColorDrawable(lx1.k));
        setDividerHeight(com.mylhyl.circledialog.a.dp2px(getContext(), this.c.c));
        BaseAdapter baseAdapter = this.c.F;
        this.a = baseAdapter;
        if (baseAdapter == null) {
            this.a = new a(getContext(), this.c);
        }
        setAdapter((ListAdapter) this.a);
    }

    @Override // defpackage.b48
    public View getView() {
        return this;
    }

    @Override // defpackage.b48
    public void refreshItems() {
        this.a.notifyDataSetChanged();
    }

    @Override // defpackage.b48
    public void regOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        setOnItemClickListener(onItemClickListener);
    }

    @Override // defpackage.b48
    public void regOnItemClickListener(qnb qnbVar) {
    }
}
