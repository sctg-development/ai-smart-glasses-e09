package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.bean.RepeatBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class dm extends RecyclerView.Adapter<c> {
    public static final String e = "AlarmRepeatSelectAdapter";
    public final Context a;
    public b b;
    public List<RepeatBean> c;
    public int d = -1;

    public class a implements View.OnClickListener {
        public final /* synthetic */ RepeatBean a;
        public final /* synthetic */ int b;

        public a(final RepeatBean val$repeatBean, final int val$position) {
            this.a = val$repeatBean;
            this.b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            b bVar = dm.this.b;
            if (bVar != null) {
                bVar.click(this.a);
            }
            dm.this.setmSelectedPosition(this.b);
        }
    }

    public interface b {
        void click(RepeatBean repeatBean);
    }

    public static class c extends RecyclerView.ViewHolder {
        public b38 a;

        public c(b38 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public dm(Context context) {
        this.a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.c.size();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<RepeatBean> mData) {
        this.c = mData;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(b onItemClickListener) {
        this.b = onItemClickListener;
    }

    public void setmSelectedPosition(int mSelectedPosition) {
        this.d = mSelectedPosition;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya c holder, int position) {
        try {
            b38 b38Var = holder.a;
            RepeatBean repeatBean = this.c.get(position);
            b38Var.c.setText(repeatBean.getRepeatStr());
            if (position == this.d) {
                b38Var.b.setVisibility(0);
            } else {
                b38Var.b.setVisibility(8);
            }
            holder.itemView.setOnClickListener(new a(repeatBean, position));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public c onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new c(b38.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
