package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class vnh extends RecyclerView.Adapter<a> {
    public static final String b = "VpAdapter";
    public List<Integer> a = Arrays.asList(Integer.valueOf(R.drawable.img_add_glasses_0), Integer.valueOf(R.drawable.img_add_glasses_1), Integer.valueOf(R.drawable.img_add_glasses_2));

    public static class a extends RecyclerView.ViewHolder {
        public y38 a;

        public a(y38 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 999;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya a holder, int position) {
        ImageView imageView = holder.a.b;
        List<Integer> list = this.a;
        imageView.setBackgroundResource(list.get(position % list.size()).intValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public a onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new a(y38.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
