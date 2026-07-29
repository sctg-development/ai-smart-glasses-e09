package defpackage;

import android.content.Context;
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
public class tpg extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String q = "TranslationMachineAdapter";
    public final Context a;
    public c c;
    public String d;
    public nkg e;
    public int f;
    public b g;
    public int h;
    public lkg i;
    public boolean j;
    public boolean n;
    public ArrayList<okg> b = new ArrayList<>();
    public int k = 1;
    public int l = 2;
    public boolean m = false;
    public boolean o = false;
    public int p = -1;

    public class a implements View.OnClickListener {
        public final /* synthetic */ okg a;
        public final /* synthetic */ int b;

        public a(final okg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            tpg.this.m = false;
            okg okgVar = this.a;
            okgVar.setSelect(!okgVar.isSelect());
            tpg.this.notifyItemChanged(this.b);
            tpg.this.g.click(tpg.this.m);
        }
    }

    public interface b {
        void click(boolean isAllSelect);

        void onItemChatPlayVoice(View v, int postion, nkg xfAiMessage);

        void onItemLongClick(View v, int postion, nkg xfAiMessage, boolean isEditMode);
    }

    public interface c {
        void click(int position);
    }

    public static class d extends RecyclerView.ViewHolder {
        public lkg a;

        public d(View itemView) {
            super(itemView);
        }

        public lkg getBinding() {
            return this.a;
        }

        public void setBinding(lkg binding) {
            this.a = binding;
        }
    }

    public tpg(Context context, RecyclerView recyclerView, ekg xfMessageDao, boolean isTopList) {
        this.a = context;
        this.n = isTopList;
    }

    public void addData(nkg message) {
        if (message != null) {
            this.o = false;
            this.b.add(new okg(false, message));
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

    public ArrayList<okg> getData() {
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
            nkg xfTransFreelyMessage = this.b.get(position).getXfTransFreelyMessage();
            this.f = xfTransFreelyMessage.getType();
            this.h = xfTransFreelyMessage.getMultipleOptions();
        }
        return this.f == 1 ? this.k : this.l;
    }

    public List<nkg> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<okg> arrayList2 = this.b;
        if (arrayList2 != null) {
            for (okg okgVar : arrayList2) {
                if (okgVar.isSelect()) {
                    arrayList.add(okgVar.getXfTransFreelyMessage());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        okg okgVar = this.b.get(position);
        nkg xfTransFreelyMessage = okgVar.getXfTransFreelyMessage();
        this.e = xfTransFreelyMessage;
        lkg lkgVar = ((d) holder).a;
        this.i = lkgVar;
        if (this.n) {
            lkgVar.e.setText(xfTransFreelyMessage.getTransResult());
        } else {
            lkgVar.e.setText(xfTransFreelyMessage.getResult());
        }
        this.i.e.setTypeface(Typeface.DEFAULT);
        this.i.e.setLineSpacing(0.0f, 1.3f);
        this.i.e.setAlpha(1.0f);
        int color = gx2.getColor(this.a, R.color.text_important_color);
        this.i.e.setTextColor(za2.setAlphaComponent(color, 128));
        if (position == getItemCount() - 1 && !this.o) {
            this.i.e.setTextColor(color);
        }
        if (this.j) {
            this.i.c.setVisibility(0);
            if (okgVar.isSelect()) {
                this.i.c.setBackgroundResource(R.drawable.ic_edit_select);
            } else {
                this.i.c.setBackgroundResource(R.drawable.ic_edit_unselect);
            }
        } else {
            this.i.c.setVisibility(8);
        }
        this.i.c.setOnClickListener(new a(okgVar, position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        this.i = lkg.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        d dVar = new d(this.i.getRoot());
        dVar.setBinding(this.i);
        return dVar;
    }

    public void removeSelectData() {
        ArrayList<okg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<okg> it = arrayList.iterator();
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
        ArrayList<okg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<okg> it = arrayList.iterator();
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
    public void setData(List<nkg> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<nkg> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new okg(false, it.next()));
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

    public void updateChangedItemBean(nkg bean, int position) {
        this.b.set(position, new okg(false, bean));
        notifyItemChanged(position);
    }

    public void updateMessage(nkg message, int position) {
        ArrayList<okg> arrayList = this.b;
        arrayList.remove(arrayList.get(position));
        this.b.add(new okg(false, message));
        notifyItemChanged(position);
    }

    public void addData(int position, nkg message) {
        if (message != null) {
            this.o = false;
            this.b.add(position, new okg(false, message));
            if (this.b.size() > 1) {
                notifyItemChanged(this.b.size() - 2);
            }
            notifyItemInserted(this.b.size() - 1);
        }
    }
}
