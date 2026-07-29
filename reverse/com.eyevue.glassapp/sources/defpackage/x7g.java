package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class x7g extends RecyclerView.Adapter<a> {
    public static final String d = "ThemeSelectAdapter";
    public int[] a;
    public final Context b;
    public b c;

    public static class a extends RecyclerView.ViewHolder {
        public tce a;

        public a(tce binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public interface b {
        void click(int position);
    }

    public x7g(Context context) {
        this.b = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(int i, View view) {
        this.c.click(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.length;
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(int[] country) {
        this.a = country;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(b onItemClickListener) {
        this.c = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya a holder, final int position) {
        String string;
        try {
            tce tceVar = holder.a;
            tceVar.c.setText(this.a[position]);
            String string2 = kxd.getInstance().getString("THEMES");
            if (!TextUtils.isEmpty(string2)) {
                if (string2.equals(ToastUtils.f.u0)) {
                    string = this.b.getString(R.string.eyevue_theme_light);
                    kxd.getInstance().putBoolean("THEME_DARK", false);
                } else {
                    string = this.b.getString(R.string.eyevue_theme_dark);
                    kxd.getInstance().putBoolean("THEME_DARK", true);
                }
                if (string.equals(tceVar.c.getText())) {
                    tceVar.b.setVisibility(0);
                    tceVar.b.setBackgroundResource(R.drawable.ic_checkbox);
                }
            } else if (tceVar.c.getText().equals(this.b.getString(R.string.eyevue_theme_light))) {
                tceVar.b.setVisibility(0);
                tceVar.b.setBackgroundResource(R.drawable.ic_checkbox);
                kxd.getInstance().putBoolean("THEME_DARK", false);
            }
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: w7g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(position, view);
                }
            });
            tceVar.d.setVisibility(position == this.a.length - 1 ? 8 : 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public a onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new a(tce.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
