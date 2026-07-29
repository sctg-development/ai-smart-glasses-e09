package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.platon.offlinesdk.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class mbf extends BaseAdapter {
    public List<qyb> a;
    public Context b;
    public b c;

    public static class a extends RecyclerView.Adapter {
        public List<d> a;
        public c b;

        /* JADX INFO: renamed from: mbf$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0541a implements View.OnClickListener {
            public final /* synthetic */ int a;

            public ViewOnClickListenerC0541a(int i) {
                this.a = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.b != null) {
                    a.this.b.onItemClicked(((d) a.this.a.get(this.a)).a);
                }
            }
        }

        public class b extends RecyclerView.ViewHolder {
            public TextView a;

            public b(View view) {
                super(view);
                this.a = (TextView) view.findViewById(R.id.textView);
            }
        }

        public interface c {
            void onItemClicked(i iVar);
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            arrayList.add(new d(i.SDK_INIT, "SDK初始化"));
            this.a.add(new d(i.XTTS, "XTTS SDK（e09712bcb）"));
            this.a.add(new d(i.RECOGNIZE, "RECOGNIZE SDK（e0e26945b)"));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@kya @dza RecyclerView.ViewHolder viewHolder, @nrf({"RecyclerView"}) int i) {
            b bVar = (b) viewHolder;
            bVar.a.setText(this.a.get(i).b);
            bVar.a.setOnClickListener(new ViewOnClickListenerC0541a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @kya
        @dza
        public RecyclerView.ViewHolder onCreateViewHolder(@kya @dza ViewGroup viewGroup, int i) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ai_list_item, viewGroup, false));
        }

        public void setListener(c cVar) {
            this.b = cVar;
        }
    }

    public interface b {
        void onItemClicked(qyb qybVar);
    }

    public mbf(Context context, List<qyb> list) {
        this.a = list;
        this.b = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.a.size();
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
        if (view == null) {
            view = LayoutInflater.from(this.b).inflate(R.layout.item_drop, (ViewGroup) null);
        }
        ((TextView) view.findViewById(R.id.text)).setText(this.a.get(i).a);
        return view;
    }

    public void setListener(b bVar) {
        this.c = bVar;
    }
}
