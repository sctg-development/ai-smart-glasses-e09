package com.eyevue.glassapp.view.translate.headsetmodel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.kxd;
import defpackage.kya;
import defpackage.ljg;
import defpackage.mjg;
import defpackage.nrf;
import defpackage.ojg;
import defpackage.qc2;
import defpackage.qjg;
import defpackage.yjg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String t = "AiTransAdapter";
    public final Context a;
    public g c;
    public RecyclerView d;
    public yjg e;
    public qjg f;
    public String g;
    public mjg i;
    public String j;
    public ljg k;
    public int l;
    public boolean m;
    public int n;
    public ArrayList<ojg> b = new ArrayList<>();
    public int h = -1;
    public int o = 1;
    public int p = 2;
    public boolean r = false;
    public int s = -1;
    public int q = kxd.getInstance().getInt("SP_KEY_PROJECT_TYPE", -1);

    /* JADX INFO: renamed from: com.eyevue.glassapp.view.translate.headsetmodel.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0240a implements View.OnClickListener {
        public final /* synthetic */ ojg a;
        public final /* synthetic */ int b;

        public ViewOnClickListenerC0240a(final ojg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!a.this.m) {
                if (TranslateWebSocketManager.getInstance().isAsring()) {
                    return;
                }
                a.this.k = this.a.getXfAiMessage();
                a.this.c.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
                return;
            }
            a.this.r = false;
            ojg ojgVar = this.a;
            ojgVar.setSelect(!ojgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.r);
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
            aVar.setEditMode(!aVar.m);
            a.this.c.onItemLongClick(v.findViewById(R.id.receive_img_voice_btn), this.a, a.this.k, a.this.m);
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ ojg a;
        public final /* synthetic */ int b;

        public c(final ojg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.r = false;
            ojg ojgVar = this.a;
            ojgVar.setSelect(!ojgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.r);
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ ojg a;
        public final /* synthetic */ int b;

        public d(final ojg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!a.this.m) {
                if (TranslateWebSocketManager.getInstance().isAsring()) {
                    return;
                }
                a.this.k = this.a.getXfAiMessage();
                a.this.c.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
                return;
            }
            a.this.r = false;
            ojg ojgVar = this.a;
            ojgVar.setSelect(!ojgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.r);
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
            aVar.setEditMode(!aVar.m);
            a.this.c.onItemLongClick(v.findViewById(R.id.receive_img_voice_btn), this.a, a.this.k, a.this.m);
            return false;
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ ojg a;
        public final /* synthetic */ int b;

        public f(final ojg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.r = false;
            ojg ojgVar = this.a;
            ojgVar.setSelect(!ojgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.r);
        }
    }

    public interface g {
        void click(boolean isAllSelect);

        void onItemChatPlayVoice(View v, int postion, ljg xfAiMessage);

        void onItemLongClick(View v, int postion, ljg xfAiMessage, boolean isEditMode);
    }

    public static class h extends RecyclerView.ViewHolder {
        public qjg a;

        public h(View itemView) {
            super(itemView);
        }

        public qjg getBinding() {
            return this.a;
        }

        public void setBinding(qjg binding) {
            this.a = binding;
        }
    }

    public static class i extends RecyclerView.ViewHolder {
        public yjg a;

        public i(View itemView) {
            super(itemView);
        }

        public yjg getBinding() {
            return this.a;
        }

        public void setBinding(yjg binding) {
            this.a = binding;
        }
    }

    public a(Context context, RecyclerView recyclerView, mjg xfMessageDao) {
        this.a = context;
        this.i = xfMessageDao;
        this.d = recyclerView;
    }

    public void addData(ljg message) {
        if (message != null) {
            this.b.add(new ojg(false, message));
            notifyItemInserted(this.b.size() - 1);
        }
    }

    public ArrayList<ojg> getData() {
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
            ljg xfAiMessage = this.b.get(position).getXfAiMessage();
            this.l = xfAiMessage.getType();
            this.n = xfAiMessage.getMultipleOptions();
        }
        return this.l == 1 ? this.o : this.p;
    }

    public List<ljg> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<ojg> arrayList2 = this.b;
        if (arrayList2 != null) {
            for (ojg ojgVar : arrayList2) {
                if (ojgVar.isSelect()) {
                    arrayList.add(ojgVar.getXfAiMessage());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        ojg ojgVar = this.b.get(position);
        ljg xfAiMessage = ojgVar.getXfAiMessage();
        this.k = xfAiMessage;
        if (holder instanceof i) {
            yjg yjgVar = ((i) holder).a;
            this.e = yjgVar;
            yjgVar.m.setText(xfAiMessage.getResult());
            this.e.f.setText(this.k.getTransResult());
            if (this.m) {
                this.e.e.setVisibility(0);
                if (ojgVar.isSelect()) {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.e.e.setVisibility(8);
            }
            this.e.d.setOnClickListener(new ViewOnClickListenerC0240a(ojgVar, position));
            this.e.d.setOnLongClickListener(new b(position));
            this.e.e.setOnClickListener(new c(ojgVar, position));
            return;
        }
        if (holder instanceof h) {
            qjg qjgVar = ((h) holder).a;
            this.f = qjgVar;
            if (this.q == 2) {
                qjgVar.d.setImageResource(com.watchfun.transcommon.R.drawable.ic_glasses);
            } else {
                qjgVar.d.setImageResource(com.watchfun.transcommon.R.drawable.ic_ear);
            }
            this.f.c.setText(this.k.getResult());
            this.f.b.setText(this.k.getTransResult());
            if (this.m) {
                this.f.m.setVisibility(0);
                if (ojgVar.isSelect()) {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.f.m.setVisibility(8);
            }
            this.f.f.setOnClickListener(new d(ojgVar, position));
            this.f.f.setOnLongClickListener(new e(position));
            this.f.m.setOnClickListener(new f(ojgVar, position));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == this.o) {
            this.e = yjg.inflate(layoutInflaterFrom, parent, false);
            i iVar = new i(this.e.getRoot());
            iVar.setBinding(this.e);
            return iVar;
        }
        this.f = qjg.inflate(layoutInflaterFrom, parent, false);
        h hVar = new h(this.f.getRoot());
        hVar.setBinding(this.f);
        return hVar;
    }

    public void removeSelectData() {
        ArrayList<ojg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<ojg> it = arrayList.iterator();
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
        ArrayList<ojg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<ojg> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelect(isSelect);
            }
        }
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<ljg> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ljg> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ojg(false, it.next()));
        }
        this.b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void setEditMode(boolean editMode) {
        this.m = editMode;
        if (!editMode) {
            setAllSelectState(false);
        }
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(g onItemClickListener) {
        this.c = onItemClickListener;
    }

    public void setScrollToPosition(int position) {
        this.s = position;
    }

    public void updateChangedItemBean(ljg bean, int position) {
        this.b.set(position, new ojg(false, bean));
        notifyItemChanged(position);
    }

    public void updateMessage(ljg message, int position) {
        ArrayList<ojg> arrayList = this.b;
        arrayList.remove(arrayList.get(position));
        this.b.add(new ojg(false, message));
        notifyItemChanged(position);
    }
}
