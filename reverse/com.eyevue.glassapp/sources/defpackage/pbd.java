package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.voicenotes.R;
import com.watchfun.voicenotes.bean.RecordRvBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class pbd extends RecyclerView.Adapter<a> {
    public List<RecordRvBean> a = new ArrayList();
    public Context b;

    public class a extends RecyclerView.ViewHolder {
        public TextView a;
        public TextView b;
        public TextView c;

        public a(View view) {
            super(view);
            this.b = (TextView) view.findViewById(R.id.tv_content);
            this.a = (TextView) view.findViewById(R.id.tv_speaker);
            this.c = (TextView) view.findViewById(R.id.tv_duration);
        }
    }

    public pbd(Context context, List<RecordRvBean> list) {
        this.b = context;
        setData(list);
    }

    private int getSpeakerTxtColor(String str) {
        int[] iArr = {R.color.color_beff8d, R.color.color_5089B6, R.color.color_d07A43, R.color.color_ff9efa, R.color.color_fff672};
        int i = iArr[0];
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        String strSubstring = str.substring(str.length() - 1, str.length());
        strSubstring.hashCode();
        switch (strSubstring) {
            case "2":
                return iArr[1];
            case "3":
                return iArr[2];
            case "4":
                return iArr[3];
            case "5":
                return iArr[4];
            default:
                return iArr[0];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public void setData(List<RecordRvBean> list) {
        this.a.clear();
        this.a.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya a aVar, int i) {
        RecordRvBean recordRvBean = this.a.get(i);
        long startTime = recordRvBean.getStartTime();
        aVar.c.setText(String.format(Locale.ENGLISH, "%02d:%02d:%02d", Long.valueOf(startTime / 3600), Long.valueOf((startTime % 3600) / 60), Long.valueOf(startTime % 60)));
        aVar.a.setText(recordRvBean.getSpeaker());
        aVar.a.setTextColor(this.b.getColor(getSpeakerTxtColor(recordRvBean.getSpeaker())));
        aVar.b.setText(recordRvBean.getContent());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public a onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(this.b).inflate(R.layout.rv_item_record, (ViewGroup) null));
    }
}
