package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.transcommon.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class eqg extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String q = "TranslationMachinePublicAdapter";
    public final Context a;
    public c c;
    public String d;
    public rkg e;
    public int f;
    public b g;
    public int h;
    public mkg i;
    public boolean j;
    public boolean n;
    public ArrayList<skg> b = new ArrayList<>();
    public int k = 1;
    public int l = 2;
    public boolean m = false;
    public boolean o = false;
    public int p = -1;

    public class a implements View.OnClickListener {
        public final /* synthetic */ skg a;
        public final /* synthetic */ int b;

        public a(final skg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            eqg.this.m = false;
            skg skgVar = this.a;
            skgVar.setSelect(!skgVar.isSelect());
            eqg.this.notifyItemChanged(this.b);
            eqg.this.g.click(eqg.this.m);
        }
    }

    public interface b {
        void click(boolean isAllSelect);

        void onItemChatPlayVoice(View v, int postion, rkg xfAiMessage);

        void onItemLongClick(View v, int postion, rkg xfAiMessage, boolean isEditMode);
    }

    public interface c {
        void click(int position);
    }

    public static class d extends RecyclerView.ViewHolder {
        public mkg a;

        public d(View itemView) {
            super(itemView);
        }

        public mkg getBinding() {
            return this.a;
        }

        public void setBinding(mkg binding) {
            this.a = binding;
        }
    }

    public eqg(Context context, RecyclerView recyclerView, pkg xfMessageDao, boolean isTopList) {
        this.a = context;
        this.n = isTopList;
    }

    public void addData(rkg message) {
        if (message != null) {
            this.o = false;
            this.b.add(new skg(false, message));
            if (this.b.size() > 1) {
                notifyItemChanged(this.b.size() - 2);
            }
            notifyItemInserted(this.b.size() - 1);
        }
    }

    public void clearData() {
        this.b.clear();
        notifyDataSetChanged();
    }

    public ArrayList<skg> getData() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (!qc2.isEmpty(this.b)) {
            rkg xfTransFreelyMessage = this.b.get(position).getXfTransFreelyMessage();
            this.f = xfTransFreelyMessage.getType();
            this.h = xfTransFreelyMessage.getMultipleOptions();
        }
        return this.f == 1 ? this.k : this.l;
    }

    public List<rkg> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<skg> arrayList2 = this.b;
        if (arrayList2 != null) {
            for (skg skgVar : arrayList2) {
                if (skgVar.isSelect()) {
                    arrayList.add(skgVar.getXfTransFreelyMessage());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, @nrf({"RecyclerView"}) int position) {
        skg skgVar = this.b.get(position);
        rkg xfTransFreelyMessage = skgVar.getXfTransFreelyMessage();
        this.e = xfTransFreelyMessage;
        mkg mkgVar = ((d) holder).a;
        this.i = mkgVar;
        if (this.n) {
            mkgVar.e.setText(xfTransFreelyMessage.getResult());
            this.i.e.setTextColor(Color.parseColor("#999999"));
        } else {
            mkgVar.e.setText(xfTransFreelyMessage.getTransResult());
            this.i.e.setTextColor(Color.parseColor("#FFFFFF"));
        }
        this.i.e.setTypeface(Typeface.DEFAULT);
        this.i.e.setAlpha(1.0f);
        if (this.j) {
            this.i.c.setVisibility(0);
            if (skgVar.isSelect()) {
                this.i.c.setBackgroundResource(R.drawable.ic_edit_select);
            } else {
                this.i.c.setBackgroundResource(R.drawable.ic_edit_unselect);
            }
        } else {
            this.i.c.setVisibility(8);
        }
        this.i.c.setOnClickListener(new a(skgVar, position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        this.i = mkg.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        d dVar = new d(this.i.getRoot());
        dVar.setBinding(this.i);
        return dVar;
    }

    public void removeSelectData() {
        ArrayList<skg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<skg> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isSelect()) {
                    it.remove();
                }
            }
            notifyDataSetChanged();
        }
    }

    public void setAllSelectState(boolean isSelect) {
        this.m = isSelect;
        ArrayList<skg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<skg> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelect(isSelect);
            }
        }
        notifyDataSetChanged();
    }

    public void setBeginning(boolean beginning) {
        this.o = beginning;
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<rkg> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<rkg> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new skg(false, it.next()));
        }
        this.b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void setEditMode(boolean editMode) {
        this.j = editMode;
        if (!editMode) {
            setAllSelectState(false);
        }
        notifyDataSetChanged();
    }

    public void setItemClickListener(b myItemClickListener) {
        this.g = myItemClickListener;
    }

    public void setLightMode(boolean isTopList) {
        this.n = isTopList;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(c onItemClickListener) {
        this.c = onItemClickListener;
    }

    public void setScrollToPosition(int position) {
        this.p = position;
    }

    public void updateChangedItemBean(rkg bean, int position) {
        this.b.set(position, new skg(false, bean));
        notifyItemChanged(position);
    }

    public void updateMessage(rkg message, int position) {
        ArrayList<skg> arrayList = this.b;
        arrayList.remove(arrayList.get(position));
        this.b.add(getItemCount() - 1, new skg(false, message));
        notifyItemChanged(position);
    }

    public void addData(int position, rkg message) {
        if (message != null) {
            this.o = false;
            this.b.add(position, new skg(false, message));
            if (this.b.size() > 1) {
                notifyItemChanged(this.b.size() - 2);
            }
            notifyItemInserted(this.b.size() - 1);
        }
    }
}
