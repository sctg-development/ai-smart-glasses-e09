package com.watchfun.trans.translation;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.gx2;
import defpackage.klg;
import defpackage.kya;
import defpackage.llg;
import defpackage.nrf;
import defpackage.tkg;
import defpackage.vbg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context a;
    public b c;
    public klg d;
    public boolean e;
    public tkg g;
    public List<llg> b = new ArrayList();
    public boolean f = false;

    /* JADX INFO: renamed from: com.watchfun.trans.translation.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0285a implements View.OnClickListener {
        public final /* synthetic */ llg a;
        public final /* synthetic */ int b;

        public ViewOnClickListenerC0285a(final llg val$transMachineRecordSelect, final int val$position) {
            this.a = val$transMachineRecordSelect;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            a.this.f = false;
            llg llgVar = this.a;
            llgVar.setSelect(!llgVar.isSelect());
            a.this.notifyItemChanged(this.b);
            a.this.c.click(a.this.f);
        }
    }

    public interface b {
        void click(boolean isAllSelect);

        void onItemClick(tkg record);

        void onShareClick(tkg record);
    }

    public static class c extends RecyclerView.ViewHolder {
        public klg a;

        public c(@kya View itemView) {
            super(itemView);
        }

        public klg getBinding() {
            return this.a;
        }

        public void setBinding(klg binding) {
            this.a = binding;
        }
    }

    public a(Context context) {
        this.a = context;
    }

    private float dpToPx(int dp) {
        return dp * this.a.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(llg llgVar, int i, tkg tkgVar, View view) {
        if (this.e) {
            this.f = false;
            llgVar.setSelect(!llgVar.isSelect());
            notifyItemChanged(i);
            this.c.click(this.f);
            return;
        }
        b bVar = this.c;
        if (bVar != null) {
            bVar.onItemClick(tkgVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(llg llgVar, int i, tkg tkgVar, View view) {
        if (this.e) {
            this.f = false;
            llgVar.setSelect(!llgVar.isSelect());
            notifyItemChanged(i);
            this.c.click(this.f);
            return;
        }
        b bVar = this.c;
        if (bVar != null) {
            bVar.onShareClick(tkgVar);
        }
    }

    private void setItemBackground(View itemView, int position) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(gx2.getColor(this.a, R.color.white));
        float fDpToPx = dpToPx(12);
        if (getItemCount() == 1) {
            gradientDrawable.setCornerRadii(new float[]{fDpToPx, fDpToPx, fDpToPx, fDpToPx, fDpToPx, fDpToPx, fDpToPx, fDpToPx});
        } else if (position == 0) {
            gradientDrawable.setCornerRadii(new float[]{fDpToPx, fDpToPx, fDpToPx, fDpToPx, 0.0f, 0.0f, 0.0f, 0.0f});
        } else if (position == getItemCount() - 1) {
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDpToPx, fDpToPx, fDpToPx, fDpToPx});
        } else {
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        }
        itemView.setBackground(gradientDrawable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    public List<tkg> getSelectData() {
        ArrayList arrayList = new ArrayList();
        List<llg> list = this.b;
        if (list != null) {
            for (llg llgVar : list) {
                if (llgVar.isSelect()) {
                    arrayList.add(llgVar.getTransMachineRecord());
                }
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @nrf({"RecyclerView"})
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, final int position) {
        klg klgVar = ((c) holder).a;
        final llg llgVar = this.b.get(position);
        final tkg transMachineRecord = llgVar.getTransMachineRecord();
        klgVar.m.setText(transMachineRecord.getName());
        klgVar.f.setText(vbg.formatLongToDate(transMachineRecord.getTime()));
        klgVar.C.setText(vbg.formatLongToTime(transMachineRecord.getDuration()));
        Log.e("testtest", "onBindViewHolder ---> " + transMachineRecord.getSourceVoicePath());
        if (TextUtils.isEmpty(transMachineRecord.getSourceVoicePath())) {
            klgVar.c.setVisibility(0);
            com.bumptech.glide.a.with(this.a).asGif().load(Integer.valueOf(com.watchfun.trans.R.drawable.ic_loading_gif)).into(klgVar.c);
            klgVar.m.setTextColor(this.a.getResources().getColor(com.watchfun.trans.R.color.color_gray_aeaeb2));
            klgVar.f.setTextColor(this.a.getResources().getColor(com.watchfun.trans.R.color.color_gray_aeaeb2));
            klgVar.C.setTextColor(this.a.getResources().getColor(com.watchfun.trans.R.color.color_gray_aeaeb2));
        } else {
            klgVar.c.setVisibility(8);
            klgVar.m.setTextColor(this.a.getResources().getColor(com.watchfun.trans.R.color.color_black_33));
            klgVar.f.setTextColor(this.a.getResources().getColor(com.watchfun.trans.R.color.color_black_33));
            klgVar.C.setTextColor(this.a.getResources().getColor(com.watchfun.trans.R.color.color_black_33));
        }
        if (this.e) {
            klgVar.e.setVisibility(0);
            if (llgVar.isSelect()) {
                klgVar.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_select);
            } else {
                klgVar.e.setBackgroundResource(com.watchfun.transcommon.R.drawable.ic_edit_unselect);
            }
        } else {
            klgVar.e.setVisibility(8);
        }
        setItemBackground(holder.itemView, position);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: xkg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onBindViewHolder$0(llgVar, position, transMachineRecord, view);
            }
        });
        klgVar.d.setOnClickListener(new View.OnClickListener() { // from class: ykg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onBindViewHolder$1(llgVar, position, transMachineRecord, view);
            }
        });
        klgVar.e.setOnClickListener(new ViewOnClickListenerC0285a(llgVar, position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        this.d = klg.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        c cVar = new c(this.d.getRoot());
        cVar.setBinding(this.d);
        return cVar;
    }

    public void removeSelectData() {
        List<llg> list = this.b;
        if (list != null) {
            Iterator<llg> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().isSelect()) {
                    it.remove();
                }
            }
            notifyDataSetChanged();
        }
    }

    public void setAllSelectState(boolean isSelect) {
        this.f = isSelect;
        List<llg> list = this.b;
        if (list != null) {
            Iterator<llg> it = list.iterator();
            while (it.hasNext()) {
                it.next().setSelect(isSelect);
            }
        }
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<tkg> list) {
        this.b.clear();
        ArrayList arrayList = new ArrayList();
        Iterator<tkg> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new llg(false, it.next()));
        }
        this.b.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void setEditMode(boolean editMode) {
        this.e = editMode;
        if (!editMode) {
            setAllSelectState(false);
        }
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(b listener) {
        this.c = listener;
    }
}
