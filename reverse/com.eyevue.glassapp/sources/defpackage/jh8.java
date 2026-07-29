package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.platon.offlinesdk.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class jh8 extends RecyclerView.Adapter<c> {
    public static final String d = "LanguageDownloadAdapter";
    public List<ce4> a = new ArrayList();
    public Context b;
    public b c;

    public class a implements View.OnClickListener {
        public final /* synthetic */ ce4 a;
        public final /* synthetic */ int b;

        public a(ce4 ce4Var, int i) {
            this.a = ce4Var;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (jh8.this.c != null) {
                jh8.this.c.onClick(this.a, this.b);
            }
        }
    }

    public interface b {
        void onClick(ce4 ce4Var, int i);
    }

    public class c extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public TextView c;

        public c(View view) {
            super(view);
            this.a = (TextView) view.findViewById(R.id.tv_name);
            this.b = (TextView) view.findViewById(R.id.tv_status);
            this.c = (TextView) view.findViewById(R.id.tv_progress);
        }
    }

    public jh8(Context context, List<ce4> list) {
        this.b = context;
        setData(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public void setData(List<ce4> list) {
        this.a.clear();
        this.a.addAll(list);
        notifyDataSetChanged();
    }

    public void setListener(b bVar) {
        this.c = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@kya RecyclerView.ViewHolder viewHolder, int i, @kya List list) {
        onBindViewHolder((c) viewHolder, i, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public c onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        return new c(LayoutInflater.from(this.b).inflate(R.layout.rv_language_download, viewGroup, false));
    }

    public void onBindViewHolder(@kya c cVar, int i, @kya List<Object> list) {
        super.onBindViewHolder(cVar, i, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya c cVar, int i) {
        ce4 ce4Var = this.a.get(i);
        cVar.a.setText(ce4Var.getName());
        cVar.c.setText(ce4Var.getProgress() + bj7.a);
        if (ce4Var.getDownloadStatus() == of4.DOWNLOADING) {
            cVar.b.setText(this.b.getString(R.string.download_status_downloading));
        } else if (ce4Var.getDownloadStatus() == of4.SUCCESS) {
            cVar.b.setText(this.b.getString(R.string.download_status_success));
        } else if (ce4Var.getDownloadStatus() == of4.FAILED) {
            cVar.b.setText(this.b.getString(R.string.download_status_fail));
        } else if (ce4Var.getDownloadStatus() == of4.UNZIPING) {
            cVar.b.setText(this.b.getString(R.string.download_status_unziping));
        } else {
            cVar.b.setText(this.b.getString(R.string.download_status_not_start));
        }
        cVar.b.setOnClickListener(new a(ce4Var, i));
    }
}
