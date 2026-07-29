package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.common.bean.AITransBean;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class h extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public List<AITransBean> a;
    public e b;
    public Context c;
    public int d = -1;

    public class a implements View.OnClickListener {
        public final /* synthetic */ c a;

        public a(final c val$headHolder) {
            this.a = val$headHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (ModUtils.bleCore.isConnected()) {
                this.a.a.d.setBackgroundResource(R.drawable.ic_horizontal);
                this.a.a.e.setBackgroundResource(R.drawable.ic_vertical_un);
                ModUtils.sendViaBle().setCameraDirection(Command.Param.CAMERA_HORIZONTAL);
                ToastUtils.showShort(h.this.c.getString(R.string.string_setting_success));
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ c a;

        public b(final c val$headHolder) {
            this.a = val$headHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (ModUtils.bleCore.isConnected()) {
                this.a.a.d.setBackgroundResource(R.drawable.ic_horizontal_un);
                this.a.a.e.setBackgroundResource(R.drawable.ic_vertical);
                ModUtils.sendViaBle().setCameraDirection(Command.Param.CAMERA_VERTICAL);
                ToastUtils.showShort(h.this.c.getString(R.string.string_setting_success));
            }
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public ckg a;

        public c(ckg binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public static class d extends RecyclerView.ViewHolder {
        public dkg a;

        public d(dkg binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public interface e {
        void onItemClick(AITransBean tool);
    }

    public static class f extends RecyclerView.ViewHolder {
        public bkg a;

        public f(bkg binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public h(List<AITransBean> aiToolList, Context context) {
        this.a = aiToolList;
        this.c = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(AITransBean aITransBean, View view) {
        e eVar = this.b;
        if (eVar != null) {
            eVar.onItemClick(aITransBean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(AITransBean aITransBean, View view) {
        e eVar = this.b;
        if (eVar != null) {
            eVar.onItemClick(aITransBean);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof c) {
            c cVar = (c) holder;
            int i = this.d;
            if (i == Command.Param.CAMERA_VERTICAL) {
                cVar.a.d.setBackgroundResource(R.drawable.ic_horizontal_un);
                cVar.a.e.setBackgroundResource(R.drawable.ic_vertical);
            } else if (i == Command.Param.CAMERA_HORIZONTAL) {
                cVar.a.d.setBackgroundResource(R.drawable.ic_horizontal);
                cVar.a.e.setBackgroundResource(R.drawable.ic_vertical_un);
            } else {
                cVar.a.d.setBackgroundResource(R.drawable.ic_horizontal_un);
                cVar.a.e.setBackgroundResource(R.drawable.ic_vertical_un);
            }
            cVar.a.b.setOnClickListener(new a(cVar));
            cVar.a.c.setOnClickListener(new b(cVar));
            return;
        }
        if (holder instanceof d) {
            d dVar = (d) holder;
            final AITransBean aITransBean = this.a.get(position);
            AITransBean aITransBean2 = this.a.get(position);
            dVar.a.d.setText(holder.itemView.getContext().getString(aITransBean2.getText()));
            dVar.a.b.setBackgroundResource(aITransBean2.getIconResId());
            dVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$0(aITransBean, view);
                }
            });
            return;
        }
        if (holder instanceof f) {
            f fVar = (f) holder;
            final AITransBean aITransBean3 = this.a.get(position);
            AITransBean aITransBean4 = this.a.get(position);
            fVar.a.d.setText(holder.itemView.getContext().getString(aITransBean4.getText()));
            fVar.a.b.setBackgroundResource(aITransBean4.getIconResId());
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$onBindViewHolder$1(aITransBean3, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            return new c(ckg.inflate(layoutInflaterFrom, parent, false));
        }
        return viewType == 1 ? new d(dkg.inflate(layoutInflaterFrom, parent, false)) : new f(bkg.inflate(layoutInflaterFrom, parent, false));
    }

    public void setDirection(int direction) {
        this.d = direction;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(e listener) {
        this.b = listener;
    }

    public void updateData(List<AITransBean> newAiToolList) {
        this.a = newAiToolList;
        notifyDataSetChanged();
    }
}
