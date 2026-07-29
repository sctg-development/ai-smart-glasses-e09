package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao;
import com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageSelect;
import com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageTb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class v9d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String q = "TranslationMachineAdapter";
    public final Context a;
    public c c;
    public String d;
    public RealTimeMessageTb e;
    public int f;
    public b g;
    public int h;
    public v38 i;
    public boolean j;
    public boolean n;
    public ArrayList<RealTimeMessageSelect> b = new ArrayList<>();
    public int k = 1;
    public int l = 2;
    public boolean m = false;
    public boolean o = false;
    public int p = -1;

    public class a implements View.OnClickListener {
        public final /* synthetic */ RealTimeMessageSelect a;
        public final /* synthetic */ int b;

        public a(final RealTimeMessageSelect val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            v9d.this.m = false;
            RealTimeMessageSelect realTimeMessageSelect = this.a;
            realTimeMessageSelect.setSelect(!realTimeMessageSelect.isSelect());
            v9d.this.notifyItemChanged(this.b);
            v9d.this.g.click(v9d.this.m);
        }
    }

    public interface b {
        void click(boolean isAllSelect);

        void onItemChatPlayVoice(View v, int postion, RealTimeMessageTb xfAiMessage);

        void onItemLongClick(View v, int postion, RealTimeMessageTb xfAiMessage, boolean isEditMode);
    }

    public interface c {
        void click(int position);
    }

    public static class d extends RecyclerView.ViewHolder {
        public v38 a;

        public d(View itemView) {
            super(itemView);
        }

        public v38 getBinding() {
            return this.a;
        }

        public void setBinding(v38 binding) {
            this.a = binding;
        }
    }

    public v9d(Context context, RecyclerView recyclerView, RealTimeMessageDao xfMessageDao, boolean isTopList) {
        this.a = context;
        this.n = isTopList;
    }

    public void addData(RealTimeMessageTb message) {
        if (message != null) {
            this.o = false;
            this.b.add(new RealTimeMessageSelect(false, message));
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

    public ArrayList<RealTimeMessageSelect> getData() {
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
        if (!rc2.isEmpty(this.b)) {
            RealTimeMessageTb xfTransFreelyMessage = this.b.get(position).getXfTransFreelyMessage();
            this.f = xfTransFreelyMessage.getType();
            this.h = xfTransFreelyMessage.getMultipleOptions();
        }
        int i = this.f;
        int i2 = this.k;
        return i == i2 ? i2 : this.l;
    }

    public List<RealTimeMessageTb> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<RealTimeMessageSelect> arrayList2 = this.b;
        if (arrayList2 != null) {
            for (RealTimeMessageSelect realTimeMessageSelect : arrayList2) {
                if (realTimeMessageSelect.isSelect()) {
                    arrayList.add(realTimeMessageSelect.getXfTransFreelyMessage());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, @nrf({"RecyclerView"}) int position) {
        RealTimeMessageSelect realTimeMessageSelect = this.b.get(position);
        RealTimeMessageTb xfTransFreelyMessage = realTimeMessageSelect.getXfTransFreelyMessage();
        this.e = xfTransFreelyMessage;
        v38 v38Var = ((d) holder).a;
        this.i = v38Var;
        if (this.n) {
            v38Var.e.setText(xfTransFreelyMessage.getResult());
            this.i.e.setTextColor(Color.parseColor("#9EA7A8"));
        } else {
            v38Var.e.setText(xfTransFreelyMessage.getTransResult());
            this.i.e.setTextColor(Color.parseColor("#E6EEEF"));
        }
        this.i.e.setTypeface(Typeface.DEFAULT);
        this.i.e.setAlpha(1.0f);
        this.i.c.setOnClickListener(new a(realTimeMessageSelect, position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        this.i = v38.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        d dVar = new d(this.i.getRoot());
        dVar.setBinding(this.i);
        return dVar;
    }

    public void removeSelectData() {
        ArrayList<RealTimeMessageSelect> arrayList = this.b;
        if (arrayList != null) {
            Iterator<RealTimeMessageSelect> it = arrayList.iterator();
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
        ArrayList<RealTimeMessageSelect> arrayList = this.b;
        if (arrayList != null) {
            Iterator<RealTimeMessageSelect> it = arrayList.iterator();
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
    public void setData(List<RealTimeMessageTb> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<RealTimeMessageTb> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new RealTimeMessageSelect(false, it.next()));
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

    public void updateChangedItemBean(RealTimeMessageTb bean, int position) {
        this.b.set(position, new RealTimeMessageSelect(false, bean));
        notifyItemChanged(position);
    }

    public void updateMessage(RealTimeMessageTb message, int position) {
        ArrayList<RealTimeMessageSelect> arrayList = this.b;
        arrayList.remove(arrayList.get(position));
        this.b.add(getItemCount() - 1, new RealTimeMessageSelect(false, message));
        notifyItemChanged(position);
    }

    public void addData(int position, RealTimeMessageTb message) {
        if (message != null) {
            this.o = false;
            this.b.add(position, new RealTimeMessageSelect(false, message));
            if (this.b.size() > 1) {
                notifyItemChanged(this.b.size() - 2);
            }
            notifyItemInserted(this.b.size() - 1);
        }
    }
}
