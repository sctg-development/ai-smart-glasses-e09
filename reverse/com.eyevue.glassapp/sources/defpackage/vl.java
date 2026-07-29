package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.database.alarmclock.AlarmClockMessage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class vl extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int c = 0;
    public static final int d = 1;
    public f a;
    public List<Object> b = new ArrayList();

    public class a implements View.OnClickListener {
        public final /* synthetic */ AlarmClockMessage a;
        public final /* synthetic */ z28 b;
        public final /* synthetic */ RecyclerView.ViewHolder c;

        public a(final AlarmClockMessage val$alarmClockMessage, final z28 val$binding, final RecyclerView.ViewHolder val$holder) {
            this.a = val$alarmClockMessage;
            this.b = val$binding;
            this.c = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            boolean z = !this.a.isOpen();
            this.b.c.setSelected(z);
            this.a.setOpen(z);
            vl.this.notifyItemChanged(this.c.getLayoutPosition());
            if (vl.this.a != null) {
                vl.this.a.onSwitchClick(this.a, this.c.getLayoutPosition());
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ AlarmClockMessage a;
        public final /* synthetic */ RecyclerView.ViewHolder b;

        public b(final AlarmClockMessage val$alarmClockMessage, final RecyclerView.ViewHolder val$holder) {
            this.a = val$alarmClockMessage;
            this.b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (vl.this.a != null) {
                vl.this.a.onMoreClick(this.a, this.b.getLayoutPosition());
            }
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ AlarmClockMessage a;

        public c(final AlarmClockMessage val$alarmClockMessage) {
            this.a = val$alarmClockMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (vl.this.a != null) {
                vl.this.a.click(this.a);
            }
        }
    }

    public static class d extends RecyclerView.ViewHolder {
        public z28 a;

        public d(z28 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public static class e extends RecyclerView.ViewHolder {
        public a38 a;

        public e(a38 binding) {
            super(binding.getRoot());
            this.a = binding;
        }
    }

    public interface f {
        void click(AlarmClockMessage alarmClockMessage);

        void onMoreClick(AlarmClockMessage alarmClockMessage, int position);

        void onSwitchClick(AlarmClockMessage alarmClockMessage, int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object obj = this.b.get(position);
        if (obj instanceof String) {
            return 0;
        }
        if (obj instanceof AlarmClockMessage) {
            return 1;
        }
        return super.getItemViewType(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder holder, int position) {
        int itemViewType = getItemViewType(position);
        Object obj = this.b.get(position);
        if (itemViewType == 0 && (holder instanceof e)) {
            ((e) holder).a.b.setText((String) obj);
            return;
        }
        if (itemViewType == 1 && (holder instanceof d)) {
            AlarmClockMessage alarmClockMessage = (AlarmClockMessage) obj;
            z28 z28Var = ((d) holder).a;
            z28Var.d.setText(alarmClockMessage.getAlarmDescription());
            z28Var.f.setText(xl1.convertTimestampToOnlyHour(alarmClockMessage.getAlarmTime()));
            z28Var.c.setSelected(alarmClockMessage.isOpen());
            z28Var.c.setVisibility(alarmClockMessage.isOutOfTime() ? 8 : 0);
            z28Var.e.setVisibility(alarmClockMessage.isOutOfTime() ? 0 : 8);
            z28Var.c.setOnClickListener(new a(alarmClockMessage, z28Var, holder));
            z28Var.b.setOnClickListener(new b(alarmClockMessage, holder));
            holder.itemView.setOnClickListener(new c(alarmClockMessage));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup parent, int viewType) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        return viewType == 0 ? new e(a38.inflate(layoutInflaterFrom, parent, false)) : new d(z28.inflate(layoutInflaterFrom, parent, false));
    }

    public void setData(List<Object> groupedDataList) {
        this.b = groupedDataList;
        notifyDataSetChanged();
    }

    public void setDataAlarm(List<AlarmClockMessage> dataList) {
        this.b.clear();
        this.b.addAll(dataList);
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(f onItemClickListener) {
        this.a = onItemClickListener;
    }
}
