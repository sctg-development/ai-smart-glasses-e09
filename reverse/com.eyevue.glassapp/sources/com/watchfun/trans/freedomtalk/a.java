package com.watchfun.trans.freedomtalk;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.kya;
import defpackage.nrf;
import defpackage.qjg;
import defpackage.rk6;
import defpackage.tk6;
import defpackage.uk6;
import defpackage.wjg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String s = "AiFreedomTalkAdapter";
    public final Context a;
    public g c;
    public RecyclerView d;
    public wjg e;
    public qjg f;
    public String g;
    public rk6 i;
    public String j;
    public tk6 k;
    public int l;
    public boolean m;
    public int n;
    public ArrayList<uk6> b = new ArrayList<>();
    public int h = -1;
    public int o = 1;
    public int p = 2;
    public boolean q = false;
    public int r = -1;

    /* JADX INFO: renamed from: com.watchfun.trans.freedomtalk.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0280a implements View.OnClickListener {
        public final /* synthetic */ uk6 a;
        public final /* synthetic */ int b;

        public ViewOnClickListenerC0280a(final uk6 val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!a.this.m) {
                a.this.k = this.a.getFreedomTalkMessage();
                a.this.c.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
            } else {
                a.this.q = false;
                uk6 uk6Var = this.a;
                uk6Var.setSelect(!uk6Var.isSelect());
                a.this.notifyItemChanged(this.b);
                a aVar = a.this;
                aVar.c.click(aVar.q);
            }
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
        public final /* synthetic */ uk6 a;
        public final /* synthetic */ int b;

        public c(final uk6 val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.q = false;
            uk6 uk6Var = this.a;
            uk6Var.setSelect(!uk6Var.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.q);
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ uk6 a;
        public final /* synthetic */ int b;

        public d(final uk6 val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!a.this.m) {
                a.this.k = this.a.getFreedomTalkMessage();
                a.this.c.onItemChatPlayVoice(v.findViewById(R.id.receive_img_voice_btn), this.b, a.this.k);
            } else {
                a.this.q = false;
                uk6 uk6Var = this.a;
                uk6Var.setSelect(!uk6Var.isSelect());
                a.this.notifyItemChanged(this.b);
                a aVar = a.this;
                aVar.c.click(aVar.q);
            }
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
        public final /* synthetic */ uk6 a;
        public final /* synthetic */ int b;

        public f(final uk6 val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.q = false;
            uk6 uk6Var = this.a;
            uk6Var.setSelect(!uk6Var.isSelect());
            a.this.notifyItemChanged(this.b);
            a aVar = a.this;
            aVar.c.click(aVar.q);
        }
    }

    public interface g {
        void click(boolean isAllSelect);

        void onItemChatPlayVoice(View v, int postion, tk6 xfAiMessage);

        void onItemLongClick(View v, int postion, tk6 xfAiMessage, boolean isEditMode);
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

    public a(Context context, RecyclerView recyclerView, rk6 xfMessageDao) {
        this.a = context;
        this.i = xfMessageDao;
        this.d = recyclerView;
    }

    public void addData(tk6 message) {
        if (message != null) {
            this.b.add(new uk6(false, message));
            notifyItemInserted(this.b.size() - 1);
        }
    }

    public ArrayList<uk6> getData() {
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
            tk6 freedomTalkMessage = this.b.get(position).getFreedomTalkMessage();
            this.l = freedomTalkMessage.getType();
            this.n = freedomTalkMessage.getMultipleOptions();
        }
        return this.l == 1 ? this.o : this.p;
    }

    public List<tk6> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<uk6> arrayList2 = this.b;
        if (arrayList2 != null) {
            for (uk6 uk6Var : arrayList2) {
                if (uk6Var.isSelect()) {
                    arrayList.add(uk6Var.getFreedomTalkMessage());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        uk6 uk6Var = this.b.get(position);
        tk6 freedomTalkMessage = uk6Var.getFreedomTalkMessage();
        this.k = freedomTalkMessage;
        if (holder instanceof i) {
            wjg wjgVar = ((i) holder).a;
            this.e = wjgVar;
            wjgVar.m.setText(freedomTalkMessage.getResult());
            this.e.f.setText(this.k.getTransResult());
            if (this.m) {
                this.e.e.setVisibility(0);
                if (uk6Var.isSelect()) {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.e.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.e.e.setVisibility(8);
            }
            this.e.d.setOnClickListener(new ViewOnClickListenerC0280a(uk6Var, position));
            this.e.d.setOnLongClickListener(new b(position));
            this.e.e.setOnClickListener(new c(uk6Var, position));
            return;
        }
        if (holder instanceof h) {
            qjg qjgVar = ((h) holder).a;
            this.f = qjgVar;
            qjgVar.c.setText(freedomTalkMessage.getResult());
            this.f.b.setText(this.k.getTransResult());
            if (this.m) {
                this.f.m.setVisibility(0);
                if (uk6Var.isSelect()) {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
                } else {
                    this.f.m.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
                }
            } else {
                this.f.m.setVisibility(8);
            }
            this.f.f.setOnClickListener(new d(uk6Var, position));
            this.f.f.setOnLongClickListener(new e(position));
            this.f.m.setOnClickListener(new f(uk6Var, position));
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
        ArrayList<uk6> arrayList = this.b;
        if (arrayList != null) {
            Iterator<uk6> it = arrayList.iterator();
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
        ArrayList<uk6> arrayList = this.b;
        if (arrayList != null) {
            Iterator<uk6> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelect(isSelect);
            }
        }
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<tk6> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<tk6> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new uk6(false, it.next()));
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
        this.r = position;
    }

    public void updateChangedItemBean(tk6 bean, int position) {
        this.b.set(position, new uk6(false, bean));
        notifyItemChanged(position);
    }

    public void updateMessage(tk6 message, int position) {
        ArrayList<uk6> arrayList = this.b;
        arrayList.remove(arrayList.get(position));
        this.b.add(position, new uk6(false, message));
        notifyItemChanged(position);
    }
}
