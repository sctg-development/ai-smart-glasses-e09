package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AiLangUtil;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ncc extends RecyclerView.Adapter<a> {
    public static final String e = "PhotoLanguageAdapter";
    public List<TransLanguageData> a;
    public final Context b;
    public int c = -1;
    public b d;

    public static class a extends RecyclerView.ViewHolder {
        public u38 a;

        public a(u38 u38Var) {
            super(u38Var.getRoot());
            this.a = u38Var;
        }
    }

    public interface b {
        void click(int i, TransLanguageData transLanguageData);
    }

    public ncc(Context context) {
        this.b = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public List<TransLanguageData> getLanguages() {
        return this.a;
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<TransLanguageData> list) {
        this.a = list;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(b bVar) {
        this.d = bVar;
    }

    public void setSelectPos(int i) {
        this.c = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya a aVar, @nrf({"RecyclerView"}) int i) {
        u38 u38Var = aVar.a;
        TransLanguageData transLanguageData = this.a.get(i);
        if (i == 0 || i == this.a.size() - 1) {
            u38Var.b.setText("");
        } else {
            u38Var.b.setText(AiLangUtil.getValue(this.b, transLanguageData.getKeyName()));
        }
        if (this.c == i) {
            u38Var.b.setTextColor(-1);
        } else {
            u38Var.b.setTextColor(this.b.getColor(R.color.color_b4));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public a onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        u38 u38VarInflate = u38.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        int height = viewGroup.getHeight();
        a aVar = new a(u38VarInflate);
        aVar.itemView.getLayoutParams().height = height / 3;
        return aVar;
    }
}
