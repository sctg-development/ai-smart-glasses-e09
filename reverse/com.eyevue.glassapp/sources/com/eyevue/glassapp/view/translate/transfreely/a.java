package com.eyevue.glassapp.view.translate.transfreely;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.djg;
import defpackage.fjg;
import defpackage.hjg;
import defpackage.jjg;
import defpackage.kjg;
import defpackage.kya;
import defpackage.nrf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String t = "AiTransFreelyAdapter";
    public final Context a;
    public h c;
    public RecyclerView d;
    public fjg e;
    public hjg f;
    public String g;
    public djg i;
    public String j;
    public jjg k;
    public int l;
    public g m;
    public int n;
    public boolean o;
    public ArrayList<kjg> b = new ArrayList<>();
    public int h = -1;
    public int p = 1;
    public int q = 2;
    public boolean r = false;
    public int s = -1;

    /* JADX INFO: renamed from: com.eyevue.glassapp.view.translate.transfreely.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0242a implements View.OnClickListener {
        public final /* synthetic */ kjg a;
        public final /* synthetic */ int b;

        public ViewOnClickListenerC0242a(final kjg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (a.this.o) {
                a.this.r = false;
                kjg kjgVar = this.a;
                kjgVar.setSelect(!kjgVar.isSelect());
                a.this.notifyItemChanged(this.b);
                a.this.m.click(a.this.r);
                return;
            }
            if (TranslateWebSocketManager.getInstance().isAsring()) {
                return;
            }
            a.this.k = this.a.getXfTransFreelyMessage();
            a.this.m.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
        }
    }

    public class b implements View.OnLongClickListener {
        public final /* synthetic */ int a;

        public b(final int val$position) {
            this.a = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            if (TranslateWebSocketManager.getInstance().isAsring()) {
                return false;
            }
            a aVar = a.this;
            aVar.setEditMode(!aVar.o);
            a.this.m.onItemLongClick(v, this.a, a.this.k, a.this.o);
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ kjg a;
        public final /* synthetic */ int b;

        public c(final kjg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.r = false;
            kjg kjgVar = this.a;
            kjgVar.setSelect(!kjgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a.this.m.click(a.this.r);
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ kjg a;
        public final /* synthetic */ int b;

        public d(final kjg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (a.this.o) {
                a.this.r = false;
                kjg kjgVar = this.a;
                kjgVar.setSelect(!kjgVar.isSelect());
                a.this.notifyItemChanged(this.b);
                a.this.m.click(a.this.r);
                return;
            }
            if (TranslateWebSocketManager.getInstance().isAsring()) {
                return;
            }
            a.this.k = this.a.getXfTransFreelyMessage();
            a.this.m.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
        }
    }

    public class e implements View.OnLongClickListener {
        public final /* synthetic */ int a;

        public e(final int val$position) {
            this.a = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            if (TranslateWebSocketManager.getInstance().isAsring()) {
                return false;
            }
            a aVar = a.this;
            aVar.setEditMode(!aVar.o);
            a.this.m.onItemLongClick(v, this.a, a.this.k, a.this.o);
            return false;
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ kjg a;
        public final /* synthetic */ int b;

        public f(final kjg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.r = false;
            kjg kjgVar = this.a;
            kjgVar.setSelect(!kjgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a.this.m.click(a.this.r);
        }
    }

    public interface g {
        void click(boolean isAllSelect);

        void onItemChatPlayVoice(View v, int postion, jjg xfAiMessage);

        void onItemLongClick(View v, int postion, jjg xfAiMessage, boolean isEditMode);
    }

    public interface h {
        void click(int position);
    }

    public static class i extends RecyclerView.ViewHolder {
        public hjg a;

        public i(View itemView) {
            super(itemView);
        }

        public hjg getBinding() {
            return this.a;
        }

        public void setBinding(hjg binding) {
            this.a = binding;
        }
    }

    public static class j extends RecyclerView.ViewHolder {
        public fjg a;

        public j(View itemView) {
            super(itemView);
        }

        public fjg getBinding() {
            return this.a;
        }

        public void setBinding(fjg binding) {
            this.a = binding;
        }
    }

    public a(Context context, RecyclerView recyclerView, djg xfMessageDao) {
        this.a = context;
        this.i = xfMessageDao;
        this.d = recyclerView;
    }

    public void addData(jjg message) {
        if (message != null) {
            this.b.add(new kjg(false, message));
            notifyItemInserted(this.b.size() - 1);
        }
    }

    public ArrayList<kjg> getData() {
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
        if (!AppUtils.isEmpty(this.b)) {
            jjg xfTransFreelyMessage = this.b.get(position).getXfTransFreelyMessage();
            this.l = xfTransFreelyMessage.getType();
            this.n = xfTransFreelyMessage.getMultipleOptions();
        }
        return this.l == 1 ? this.p : this.q;
    }

    public List<jjg> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<kjg> arrayList2 = this.b;
        if (arrayList2 != null) {
            for (kjg kjgVar : arrayList2) {
                if (kjgVar.isSelect()) {
                    arrayList.add(kjgVar.getXfTransFreelyMessage());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        kjg kjgVar = this.b.get(position);
        jjg xfTransFreelyMessage = kjgVar.getXfTransFreelyMessage();
        this.k = xfTransFreelyMessage;
        if (holder instanceof j) {
            fjg fjgVar = ((j) holder).a;
            this.e = fjgVar;
            fjgVar.m.setText(xfTransFreelyMessage.getResult());
            this.e.f.setText(this.k.getTransResult());
            if (this.o) {
                this.e.e.setVisibility(0);
                if (kjgVar.isSelect()) {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.e.e.setVisibility(8);
            }
            this.e.d.setOnClickListener(new ViewOnClickListenerC0242a(kjgVar, position));
            this.e.d.setOnLongClickListener(new b(position));
            this.e.e.setOnClickListener(new c(kjgVar, position));
            return;
        }
        if (holder instanceof i) {
            hjg hjgVar = ((i) holder).a;
            this.f = hjgVar;
            hjgVar.c.setText(xfTransFreelyMessage.getResult());
            this.f.b.setText(this.k.getTransResult());
            if (this.o) {
                this.f.m.setVisibility(0);
                if (kjgVar.isSelect()) {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.f.m.setVisibility(8);
            }
            this.f.f.setOnClickListener(new d(kjgVar, position));
            this.f.f.setOnLongClickListener(new e(position));
            this.f.m.setOnClickListener(new f(kjgVar, position));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == this.p) {
            this.e = fjg.inflate(layoutInflaterFrom, parent, false);
            j jVar = new j(this.e.getRoot());
            jVar.setBinding(this.e);
            return jVar;
        }
        this.f = hjg.inflate(layoutInflaterFrom, parent, false);
        i iVar = new i(this.f.getRoot());
        iVar.setBinding(this.f);
        return iVar;
    }

    public void removeSelectData() {
        ArrayList<kjg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<kjg> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isSelect()) {
                    it.remove();
                }
            }
            notifyDataSetChanged();
        }
    }

    public void setAllSelectState(boolean isSelect) {
        this.r = isSelect;
        ArrayList<kjg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<kjg> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelect(isSelect);
            }
        }
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<jjg> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<jjg> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new kjg(false, it.next()));
        }
        this.b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void setEditMode(boolean editMode) {
        this.o = editMode;
        if (!editMode) {
            setAllSelectState(false);
        }
        notifyDataSetChanged();
    }

    public void setItemClickListener(g myItemClickListener) {
        this.m = myItemClickListener;
    }

    public void setOnItemClickListener(h onItemClickListener) {
        this.c = onItemClickListener;
    }

    public void setScrollToPosition(int position) {
        this.s = position;
    }

    public void updateChangedItemBean(jjg bean, int position) {
        this.b.set(position, new kjg(false, bean));
        notifyItemChanged(position);
    }

    public void updateMessage(jjg message, int position) {
        ArrayList<kjg> arrayList = this.b;
        arrayList.remove(arrayList.get(position));
        this.b.add(new kjg(false, message));
        notifyItemChanged(position);
    }
}
