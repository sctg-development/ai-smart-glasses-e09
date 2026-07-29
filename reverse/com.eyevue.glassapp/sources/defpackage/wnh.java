package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public class wnh extends RecyclerView.Adapter<a> {
    public static final String b = "VpPositionAdapter";
    public int a = 0;

    public static class a extends RecyclerView.ViewHolder {
        public z38 a;

        public a(z38 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 3;
    }

    public void setSelectPosition(int selectPosition) {
        this.a = selectPosition;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya a holder, int position) {
        if (position == this.a % 3) {
            holder.a.b.setBackgroundResource(R.drawable.bg_d9d9d9_999);
        } else {
            holder.a.b.setBackgroundResource(R.drawable.bg_d9d9d9_70_999);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public a onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new a(z38.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
