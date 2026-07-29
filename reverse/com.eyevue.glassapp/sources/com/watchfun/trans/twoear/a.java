package com.watchfun.trans.twoear;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.amg;
import defpackage.kya;
import defpackage.nrf;
import defpackage.qc2;
import defpackage.qjg;
import defpackage.wjg;
import defpackage.xlg;
import defpackage.zlg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String s = "AiTransTwoEarAdapter";
    public final Context a;
    public g c;
    public RecyclerView d;
    public wjg e;
    public qjg f;
    public String g;
    public xlg i;
    public String j;
    public zlg k;
    public int l;
    public int m;
    public boolean n;
    public ArrayList<amg> b = new ArrayList<>();
    public int h = -1;
    public int o = 1;
    public int p = 2;
    public boolean q = false;
    public int r = -1;

    /* JADX INFO: renamed from: com.watchfun.trans.twoear.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0286a implements View.OnClickListener {
        public final /* synthetic */ amg a;
        public final /* synthetic */ int b;

        public ViewOnClickListenerC0286a(final amg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!a.this.n) {
                if (TranslateWebSocketManager.getInstance().isAsring()) {
                    return;
                }
                a.this.k = this.a.getXfTransTwoEarMessage();
                a.this.c.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
                return;
            }
            a.this.q = false;
            amg amgVar = this.a;
            amgVar.setSelect(!amgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.q);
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
            aVar.setEditMode(!aVar.n);
            a aVar2 = a.this;
            aVar2.c.onItemLongClick(v, this.a, aVar2.k, a.this.n);
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ amg a;
        public final /* synthetic */ int b;

        public c(final amg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.q = false;
            amg amgVar = this.a;
            amgVar.setSelect(!amgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.q);
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ amg a;
        public final /* synthetic */ int b;

        public d(final amg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!a.this.n) {
                if (TranslateWebSocketManager.getInstance().isAsring()) {
                    return;
                }
                a.this.k = this.a.getXfTransTwoEarMessage();
                a.this.c.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
                return;
            }
            a.this.q = false;
            amg amgVar = this.a;
            amgVar.setSelect(!amgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.q);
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
            aVar.setEditMode(!aVar.n);
            a aVar2 = a.this;
            aVar2.c.onItemLongClick(v, this.a, aVar2.k, a.this.n);
            return false;
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ amg a;
        public final /* synthetic */ int b;

        public f(final amg val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.q = false;
            amg amgVar = this.a;
            amgVar.setSelect(!amgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.q);
        }
    }

    public interface g {
        void click(boolean isAllSelect);

        void onItemChatPlayVoice(View v, int postion, zlg xfAiMessage);

        void onItemLongClick(View v, int postion, zlg xfAiMessage, boolean isEditMode);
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
        public wjg a;

        public i(View itemView) {
            super(itemView);
        }

        public wjg getBinding() {
            return this.a;
        }

        public void setBinding(wjg binding) {
            this.a = binding;
        }
    }

    public a(Context context, RecyclerView recyclerView, xlg xfMessageDao) {
        this.a = context;
        this.i = xfMessageDao;
        this.d = recyclerView;
    }

    public void addData(zlg message) {
        if (message != null) {
            this.b.add(new amg(false, message));
            notifyItemInserted(this.b.size() - 1);
        }
    }

    public ArrayList<amg> getData() {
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
            zlg xfTransTwoEarMessage = this.b.get(position).getXfTransTwoEarMessage();
            this.l = xfTransTwoEarMessage.getType();
            this.m = xfTransTwoEarMessage.getMultipleOptions();
        }
        return this.l == 1 ? this.o : this.p;
    }

    public List<zlg> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<amg> arrayList2 = this.b;
        if (arrayList2 != null) {
            for (amg amgVar : arrayList2) {
                if (amgVar.isSelect()) {
                    arrayList.add(amgVar.getXfTransTwoEarMessage());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        amg amgVar = this.b.get(position);
        zlg xfTransTwoEarMessage = amgVar.getXfTransTwoEarMessage();
        this.k = xfTransTwoEarMessage;
        if (holder instanceof i) {
            wjg wjgVar = ((i) holder).a;
            this.e = wjgVar;
            wjgVar.m.setText(xfTransTwoEarMessage.getResult());
            this.e.f.setText(this.k.getTransResult());
            if (this.n) {
                this.e.e.setVisibility(0);
                if (amgVar.isSelect()) {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.e.e.setVisibility(8);
            }
            this.e.d.setOnClickListener(new ViewOnClickListenerC0286a(amgVar, position));
            this.e.d.setOnLongClickListener(new b(position));
            this.e.e.setOnClickListener(new c(amgVar, position));
            return;
        }
        if (holder instanceof h) {
            qjg qjgVar = ((h) holder).a;
            this.f = qjgVar;
            qjgVar.c.setText(xfTransTwoEarMessage.getResult());
            this.f.b.setText(this.k.getTransResult());
            if (this.n) {
                this.f.m.setVisibility(0);
                if (amgVar.isSelect()) {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.f.m.setVisibility(8);
            }
            this.f.f.setOnClickListener(new d(amgVar, position));
            this.f.f.setOnLongClickListener(new e(position));
            this.f.m.setOnClickListener(new f(amgVar, position));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == this.o) {
            this.e = wjg.inflate(layoutInflaterFrom, parent, false);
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
        ArrayList<amg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<amg> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isSelect()) {
                    it.remove();
                }
            }
            notifyDataSetChanged();
        }
    }

    public void setAllSelectState(boolean isSelect) {
        this.q = isSelect;
        ArrayList<amg> arrayList = this.b;
        if (arrayList != null) {
            Iterator<amg> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelect(isSelect);
            }
        }
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<zlg> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<zlg> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new amg(false, it.next()));
        }
        this.b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void setEditMode(boolean editMode) {
        this.n = editMode;
        if (!editMode) {
            setAllSelectState(false);
        }
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(g onItemClickListener) {
        this.c = onItemClickListener;
    }

    public void setScrollToPosition(int position) {
        this.r = position;
    }

    public void updateChangedItemBean(zlg bean, int position) {
        this.b.set(position, new amg(false, bean));
        notifyItemChanged(position);
    }

    public void updateMessage(zlg message, int position) {
        ArrayList<amg> arrayList = this.b;
        arrayList.remove(arrayList.get(position));
        this.b.add(new amg(false, message));
        notifyItemChanged(position);
    }
}
