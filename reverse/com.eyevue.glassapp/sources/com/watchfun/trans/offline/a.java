package com.watchfun.trans.offline;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.trans.R;
import defpackage.bj7;
import defpackage.ce4;
import defpackage.f9h;
import defpackage.kya;
import defpackage.of4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a extends RecyclerView.Adapter<d> {
    public static final String d = "LanguageDownloadAdapter";
    public List<ce4> a = new ArrayList();
    public Context b;
    public c c;

    /* JADX INFO: renamed from: com.watchfun.trans.offline.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0283a implements View.OnClickListener {
        public final /* synthetic */ ce4 a;
        public final /* synthetic */ int b;

        public ViewOnClickListenerC0283a(final ce4 val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if ((this.a.getDownloadStatus() == null || this.a.getDownloadStatus() == of4.NOT_START || this.a.getDownloadStatus() == of4.FAILED) && a.this.c != null) {
                a.this.c.onDownload(this.a, this.b);
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ ce4 a;
        public final /* synthetic */ int b;

        public b(final ce4 val$bean, final int val$position) {
            this.a = val$bean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (a.this.c != null) {
                a.this.c.onRedownload(this.a, this.b);
            }
        }
    }

    public interface c {
        void onDownload(ce4 bean, int pos);

        void onRedownload(ce4 bean, int pos);
    }

    public class d extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public TextView c;
        public TextView d;
        public TextView e;
        public View f;
        public View m;

        public d(View itemView) {
            super(itemView);
            this.a = (TextView) itemView.findViewById(R.id.tv_name);
            this.b = (TextView) itemView.findViewById(R.id.tv_size);
            this.c = (TextView) itemView.findViewById(R.id.tv_status);
            this.d = (TextView) itemView.findViewById(R.id.tv_progress);
            this.e = (TextView) itemView.findViewById(R.id.tv_redownload);
            this.f = itemView.findViewById(R.id.divider);
            this.m = itemView.findViewById(R.id.ll_right);
        }
    }

    public a(Context context, List<ce4> languageDownloadBeans) {
        this.b = context;
        setData(languageDownloadBeans);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public void setData(List<ce4> beans) {
        this.a = beans;
        notifyDataSetChanged();
    }

    public void setListener(c listener) {
        this.c = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position, @kya List payloads) {
        onBindViewHolder((d) holder, position, (List<Object>) payloads);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public d onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new d(LayoutInflater.from(this.b).inflate(R.layout.rv_language_download, parent, false));
    }

    public void onBindViewHolder(@kya d holder, int position, @kya List<Object> payloads) {
        super.onBindViewHolder(holder, position, payloads);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya d holder, int position) {
        ce4 ce4Var = this.a.get(position);
        holder.a.setText(ce4Var.getName());
        holder.b.setText(ce4Var.getSize());
        ViewGroup.LayoutParams layoutParams = holder.c.getLayoutParams();
        layoutParams.width = -2;
        holder.c.setLayoutParams(layoutParams);
        if (ce4Var.getDownloadStatus() == of4.DOWNLOADING) {
            holder.c.setText(this.b.getString(R.string.download_status_downloading));
            holder.c.setPadding(0, 0, 0, 0);
            holder.c.setBackgroundDrawable(null);
            holder.c.setTextColor(this.b.getColor(R.color.color_black_33));
            holder.d.setVisibility(0);
            holder.d.setText(String.format(this.b.getString(R.string.download_progress), Integer.valueOf(ce4Var.getProgress())) + bj7.a);
            holder.e.setVisibility(8);
        } else if (ce4Var.getDownloadStatus() == of4.SUCCESS) {
            layoutParams.width = f9h.dip2Px(this.b, 100);
            holder.c.setLayoutParams(layoutParams);
            holder.c.setText(this.b.getString(R.string.download_status_success));
            holder.c.setPadding(f9h.dip2Px(this.b, 12), f9h.dip2Px(this.b, 9), f9h.dip2Px(this.b, 12), f9h.dip2Px(this.b, 9));
            holder.c.setBackgroundResource(R.drawable.ic_download_finish);
            holder.c.setTextColor(this.b.getColor(R.color.color_gray_d9));
            holder.d.setVisibility(8);
            holder.e.setVisibility(8);
        } else if (ce4Var.getDownloadStatus() == of4.FAILED) {
            holder.c.setText(this.b.getString(R.string.download_status_fail));
            holder.c.setPadding(0, 0, 0, 0);
            holder.c.setTextColor(this.b.getColor(R.color.color_red_ff3b30));
            holder.c.setBackgroundDrawable(null);
            holder.d.setVisibility(8);
            holder.e.setVisibility(0);
        } else if (ce4Var.getDownloadStatus() == of4.UNZIPING) {
            holder.c.setText(this.b.getString(R.string.download_status_unziping));
            holder.c.setPadding(0, 0, 0, 0);
            holder.c.setTextColor(this.b.getColor(R.color.color_black_33));
            holder.c.setBackgroundDrawable(null);
            holder.d.setVisibility(8);
            holder.e.setVisibility(8);
        } else {
            layoutParams.width = f9h.dip2Px(this.b, 100);
            holder.c.setLayoutParams(layoutParams);
            holder.c.setText(this.b.getString(R.string.download_status_not_start));
            holder.c.setPadding(f9h.dip2Px(this.b, 12), f9h.dip2Px(this.b, 9), f9h.dip2Px(this.b, 12), f9h.dip2Px(this.b, 9));
            holder.c.setBackgroundResource(R.drawable.ic_download_not_start);
            holder.c.setTextColor(this.b.getColor(R.color.color_download));
            holder.d.setVisibility(8);
            holder.e.setVisibility(8);
        }
        if (position == this.a.size() - 1) {
            holder.f.setVisibility(8);
        } else {
            holder.f.setVisibility(0);
        }
        holder.m.setOnClickListener(new ViewOnClickListenerC0283a(ce4Var, position));
        holder.e.setOnClickListener(new b(ce4Var, position));
    }
}
