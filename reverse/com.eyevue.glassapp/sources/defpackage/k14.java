package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import com.eyevue.glassapp.database.device.DeviceInfoBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class k14 extends RecyclerView.Adapter<c> {
    public static final String e = "DeviceHistoryListAdapter";
    public final Context a;
    public d b;
    public List<DeviceInfoBean> c;
    public String d;

    public class a implements View.OnClickListener {
        public final /* synthetic */ DeviceInfoBean a;

        public a(final DeviceInfoBean val$deviceInfoBean) {
            this.a = val$deviceInfoBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            d dVar = k14.this.b;
            if (dVar != null) {
                dVar.click(this.a);
            }
        }
    }

    public class b implements View.OnLongClickListener {
        public final /* synthetic */ DeviceInfoBean a;

        public b(final DeviceInfoBean val$deviceInfoBean) {
            this.a = val$deviceInfoBean;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            d dVar = k14.this.b;
            if (dVar == null) {
                return false;
            }
            dVar.onLongClick(this.a);
            return false;
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public e38 a;

        public c(e38 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public interface d {
        void click(DeviceInfoBean deviceInfoBean);

        void onLongClick(DeviceInfoBean deviceInfoBean);
    }

    public k14(Context context, List<DeviceInfoBean> deviceList) {
        new ArrayList();
        this.d = "";
        this.a = context;
        this.c = deviceList;
    }

    public void clear() {
        this.c.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DeviceInfoBean> list = this.c;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.c.size();
    }

    public void setConnectingAddress(String connectingAddress) {
        this.d = connectingAddress;
        notifyDataSetChanged();
    }

    public void setDeviceList(List<DeviceInfoBean> deviceList) {
        this.c = deviceList;
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(d onItemClickListener) {
        this.b = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya c holder, int position) {
        try {
            e38 e38Var = holder.a;
            DeviceInfoBean deviceInfoBean = this.c.get(holder.getLayoutPosition());
            if (!TextUtils.isEmpty(deviceInfoBean.getName())) {
                e38Var.m.setText(deviceInfoBean.getName());
            }
            if (this.d.equals(deviceInfoBean.getMac())) {
                e38Var.d.setVisibility(0);
                com.bumptech.glide.a.with(this.a).asGif().load(Integer.valueOf(R.drawable.gif_reconnect)).diskCacheStrategy(q74.d).into(e38Var.d);
            } else {
                e38Var.d.setVisibility(8);
            }
            if (hv6.b.equals(deviceInfoBean.getMac())) {
                e38Var.c.setBackgroundResource(R.drawable.bg_card_base_green_shape);
                e38Var.f.setText(this.a.getString(R.string.eyevue_status_connected));
                e38Var.b.setVisibility(8);
            } else {
                e38Var.c.setBackgroundResource(R.drawable.bg_card_base_red_shape);
                e38Var.f.setText(this.a.getString(R.string.eyevue_status_disconnect));
                e38Var.b.setVisibility(0);
            }
            holder.itemView.setOnClickListener(new a(deviceInfoBean));
            holder.itemView.setOnLongClickListener(new b(deviceInfoBean));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public c onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new c(e38.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
