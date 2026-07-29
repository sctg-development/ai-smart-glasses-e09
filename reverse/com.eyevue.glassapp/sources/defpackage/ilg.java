package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class ilg extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context a;
    public a c;
    public jlg d;
    public boolean e;
    public List<nkg> b = new ArrayList();
    public boolean f = false;

    public interface a {
        void click(boolean isAllSelect);

        void onItemClick(tkg record);

        void onShareClick(tkg record);
    }

    public static class b extends RecyclerView.ViewHolder {
        public jlg a;

        public b(@kya View itemView) {
            super(itemView);
        }

        public jlg getBinding() {
            return this.a;
        }

        public void setBinding(jlg binding) {
            this.a = binding;
        }
    }

    public ilg(Context context) {
        this.a = context;
    }

    public String formatLongToDate(long timestamp) {
        return new SimpleDateFormat("MM月dd日 HH:mm", Locale.getDefault()).format(new Date(timestamp));
    }

    public String formatLongToTime(long timestamp) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d:%02d", Long.valueOf(timeUnit.toHours(timestamp)), Long.valueOf(timeUnit.toMinutes(timestamp) % 60), Long.valueOf(timeUnit.toSeconds(timestamp) % 60));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @nrf({"RecyclerView"})
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        jlg jlgVar = ((b) holder).a;
        nkg nkgVar = this.b.get(position);
        jlgVar.d.setText(nkgVar.getSourceLanguage());
        jlgVar.f.setText(nkgVar.getTransLanguage());
        jlgVar.c.setText(nkgVar.getSourceLanguage());
        jlgVar.m.setText(nkgVar.getTransResult());
        jlgVar.e.setText(nkgVar.getResult());
        if (position == 0) {
            jlgVar.b.setVisibility(0);
        } else if (nkgVar.isLanguageChange()) {
            jlgVar.b.setVisibility(0);
        } else {
            jlgVar.b.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        this.d = jlg.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        b bVar = new b(this.d.getRoot());
        bVar.setBinding(this.d);
        return bVar;
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<nkg> list) {
        this.b.clear();
        this.b.addAll(list);
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(a listener) {
        this.c = listener;
    }
}
