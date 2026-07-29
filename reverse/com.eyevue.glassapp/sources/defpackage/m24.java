package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import com.eyevue.common.bean.DeviceSettingBean;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class m24 extends RecyclerView.Adapter<b> {
    public static final String e = "DeviceListAdapter";
    public Context a;
    public c b;
    public List<DeviceSettingBean> c;
    public int d;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public a(final int val$position, final int val$value) {
            this.a = val$position;
            this.b = val$value;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            m24 m24Var = m24.this;
            c cVar = m24Var.b;
            if (cVar != null) {
                cVar.click(((DeviceSettingBean) m24Var.c.get(this.a)).getSettingValue());
            }
            m24.this.d = this.b;
            m24.this.notifyDataSetChanged();
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public g38 a;

        public b(g38 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public interface c {
        void click(int value);
    }

    public m24(Context context, List<DeviceSettingBean> list, int intValue) {
        this.c = list;
        this.a = context;
        this.d = intValue;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DeviceSettingBean> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setOnItemClickListener(c onItemClickListener) {
        this.b = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya b holder, int position) {
        try {
            g38 g38Var = holder.a;
            g38Var.d.setText(this.c.get(position).getSettingName());
            int intValue = this.c.get(position).getIntValue();
            f.d("DeviceListAdapter", "intValue: " + this.d + "  getIntValue(): " + intValue);
            if (this.d == intValue) {
                g38Var.b.setBackgroundResource(R.drawable.ic_device_setting_select);
            } else {
                g38Var.b.setBackgroundColor(this.a.getColor(R.color.transparent));
            }
            if (intValue == 600 || intValue == 420) {
                g38Var.c.setVisibility(0);
            } else {
                g38Var.c.setVisibility(8);
            }
            holder.itemView.setOnClickListener(new a(position, intValue));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public b onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new b(g38.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
