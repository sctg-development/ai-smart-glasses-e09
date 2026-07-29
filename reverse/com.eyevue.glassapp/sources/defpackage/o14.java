package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class o14 extends RecyclerView.Adapter<b> {
    public static final String d = "DeviceListAdapter";
    public final Context a;
    public c b;
    public List<BluetoothDevice> c = new ArrayList();

    public class a implements View.OnClickListener {
        public final /* synthetic */ b a;

        public a(final b val$holder) {
            this.a = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            o14 o14Var = o14.this;
            c cVar = o14Var.b;
            if (cVar != null) {
                cVar.click((BluetoothDevice) o14Var.c.get(this.a.getLayoutPosition()));
            }
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public f38 a;

        public b(f38 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public interface c {
        void click(BluetoothDevice bluetoothDevice);
    }

    public o14(Context context) {
        this.a = context;
    }

    public void addData(BluetoothDevice device) {
        this.c.add(device);
        notifyDataSetChanged();
    }

    public void clear() {
        this.c.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<BluetoothDevice> list = this.c;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.c.size();
    }

    public void setOnItemClickListener(c onItemClickListener) {
        this.b = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya b holder, int position) {
        try {
            f38 f38Var = holder.a;
            if (!TextUtils.isEmpty(this.c.get(holder.getLayoutPosition()).getName())) {
                f38Var.c.setText(this.c.get(holder.getLayoutPosition()).getName());
            }
            holder.itemView.setOnClickListener(new a(holder));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public b onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        return new b(f38.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
}
