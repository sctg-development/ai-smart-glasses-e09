package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class lh8 extends RecyclerView.Adapter<b> {
    public static final String d = "LanguageSelectAdapter";
    public int[] a;
    public final Context b;
    public c c;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(final int val$position) {
            this.a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            lh8.this.c.click(this.a);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public rce a;

        public b(rce binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public interface c {
        void click(int position);
    }

    public lh8(Context context) {
        this.b = context;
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

    public void setOnItemClickListener(c onItemClickListener) {
        this.c = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya b holder, int position) {
        try {
            rce rceVar = holder.a;
            rceVar.d.setText(this.a[position]);
            int[] iArr = new int[ih8.values().length];
            for (int i = 0; i < ih8.values().length; i++) {
                iArr[i] = ih8.values()[i].getStringDefaultResId();
            }
            rceVar.d.setText(this.a[position]);
            if (position == 0) {
                rceVar.e.setText("");
            } else {
                rceVar.e.setText(iArr[position]);
            }
            String string = kxd.getInstance().getString("CURRENT_LANGUAGE");
            if (TextUtils.isEmpty(string)) {
                if (ih8.getLanguageString(this.b.getResources().getString(R.string.is_follow_system), this.b).equals(rceVar.d.getText())) {
                    rceVar.b.setBackgroundResource(R.drawable.ic_checkbox);
                } else {
                    rceVar.b.setBackgroundResource(R.drawable.ic_unchecked);
                }
            } else if (ih8.getLanguageString(string, this.b).equals(rceVar.d.getText())) {
                rceVar.b.setBackgroundResource(R.drawable.ic_checkbox);
            } else {
                rceVar.b.setBackgroundResource(R.drawable.ic_unchecked);
            }
            holder.itemView.setOnClickListener(new a(position));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public b onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new b(rce.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
