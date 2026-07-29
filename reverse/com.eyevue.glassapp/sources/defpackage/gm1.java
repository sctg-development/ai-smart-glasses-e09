package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.callvideo.bean.CallTransMessage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class gm1 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String h = "CallVideoAdapter";
    public static final int i = 0;
    public static final int j = 1;
    public final Context a;
    public a c;
    public CallTransMessage e;
    public big f;
    public dig g;
    public ArrayList<CallTransMessage> b = new ArrayList<>();
    public int d = -1;

    public interface a {
        void onItemLongClick(View view, int i, CallTransMessage callTransMessage, boolean z);
    }

    public static class b extends RecyclerView.ViewHolder {
        public big a;

        public b(@kya View view) {
            super(view);
        }

        public big getBinding() {
            return this.a;
        }

        public void setBinding(big bigVar) {
            this.a = bigVar;
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public dig a;

        public c(@kya View view) {
            super(view);
        }

        public dig getBinding() {
            return this.a;
        }

        public void setBinding(dig digVar) {
            this.a = digVar;
        }
    }

    public gm1(Context context) {
        this.a = context;
    }

    public void addData(CallTransMessage callTransMessage) {
        if (callTransMessage != null) {
            this.b.add(callTransMessage);
            notifyItemInserted(this.b.size() - 1);
        }
    }

    public ArrayList<CallTransMessage> getData() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        if (qc2.isEmpty(this.b)) {
            return 0;
        }
        return this.b.get(i2).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder viewHolder, int i2) {
        CallTransMessage callTransMessage = this.b.get(i2);
        this.e = callTransMessage;
        if (viewHolder instanceof c) {
            dig digVar = ((c) viewHolder).a;
            this.g = digVar;
            digVar.e.setText(callTransMessage.getResult());
            this.g.f.setText(this.e.getTransResult());
            return;
        }
        if (viewHolder instanceof b) {
            big bigVar = ((b) viewHolder).a;
            this.f = bigVar;
            bigVar.e.setText(callTransMessage.getResult());
            this.f.f.setText(this.e.getTransResult());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup viewGroup, int i2) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i2 == 0) {
            this.g = dig.inflate(layoutInflaterFrom, viewGroup, false);
            c cVar = new c(this.g.getRoot());
            cVar.setBinding(this.g);
            return cVar;
        }
        this.f = big.inflate(layoutInflaterFrom, viewGroup, false);
        b bVar = new b(this.f.getRoot());
        bVar.setBinding(this.f);
        return bVar;
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<CallTransMessage> list) {
        this.b.addAll(list);
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(a aVar) {
        this.c = aVar;
    }

    public void updateMessage(CallTransMessage callTransMessage, int i2) {
        ArrayList<CallTransMessage> arrayList = this.b;
        arrayList.remove(arrayList.get(i2));
        this.b.add(i2, callTransMessage);
        notifyItemChanged(i2);
    }
}
