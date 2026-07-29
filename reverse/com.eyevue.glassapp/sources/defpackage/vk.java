package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.ai.AiModelBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class vk extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public ovd a;
    public List<AiModelBean> b = new ArrayList();
    public com.watchfun.aichat.a.c c;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ AiModelBean b;

        public a(int i, AiModelBean aiModelBean) {
            this.a = i;
            this.b = aiModelBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (vk.this.c != null) {
                vk.this.c.onItemClick(this.a, this.b);
            }
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public ovd a;

        public b(View view) {
            super(view);
        }

        public ovd getBinding() {
            return this.a;
        }

        public void setBinding(ovd ovdVar) {
            this.a = ovdVar;
        }
    }

    public vk(com.watchfun.aichat.a.c cVar) {
        this.c = cVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof b) {
            this.a = ((b) viewHolder).a;
            AiModelBean aiModelBean = this.b.get(i);
            this.a.e.setText(aiModelBean.getEnglishName());
            this.a.getRoot().setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            if (aiModelBean.isSelected()) {
                this.a.c.setImageResource(R.mipmap.ic_ai_model_selected);
            } else {
                this.a.c.setImageDrawable(null);
            }
            this.a.getRoot().setOnClickListener(new a(i, aiModelBean));
            if (i == this.b.size() - 1) {
                this.a.b.setVisibility(8);
            } else {
                this.a.b.setVisibility(0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        this.a = ovd.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        b bVar = new b(this.a.getRoot());
        bVar.setBinding(this.a);
        return bVar;
    }

    @nrf({"NotifyDataSetChanged"})
    public void setDatas(List<AiModelBean> list) {
        this.b.clear();
        this.b.addAll(list);
        notifyDataSetChanged();
    }
}
