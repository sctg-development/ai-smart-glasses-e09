package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.AnimationDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.aichat.R;
import com.watchfun.transcommon.manager.ai.MarkDownHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class dw6 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String v = "GptChatAiAdapter";
    public final Context a;
    public j b;
    public k d;
    public fv1 e;
    public iv1 f;
    public kv1 g;
    public int h;
    public hv1 i;
    public boolean j;
    public boolean k;
    public int l;
    public RecyclerView m;
    public AnimationDrawable n;
    public boolean o;
    public sp6 p;
    public String r;
    public boolean t;
    public boolean u;
    public int q = -1;
    public int s = 5;
    public ArrayList<tp6> c = new ArrayList<>();

    public class a implements View.OnClickListener {
        public final /* synthetic */ tp6 a;
        public final /* synthetic */ int b;

        public a(tp6 tp6Var, int i) {
            this.a = tp6Var;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dw6.this.u = false;
            tp6 tp6Var = this.a;
            tp6Var.setSelect(!tp6Var.isSelect());
            dw6.this.notifyItemChanged(this.b);
            dw6.this.b.click(dw6.this.u);
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ sp6 b;

        public b(int i, sp6 sp6Var) {
            this.a = i;
            this.b = sp6Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dw6.this.b.onItemChatPlayVoice(view.findViewById(R.id.receive_img_voice_btn), this.a, this.b);
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ sp6 b;

        public c(int i, sp6 sp6Var) {
            this.a = i;
            this.b = sp6Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dw6.this.b.onItemTranslate(this.a, this.b);
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ tp6 a;
        public final /* synthetic */ int b;

        public d(tp6 tp6Var, int i) {
            this.a = tp6Var;
            this.b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dw6.this.u = false;
            tp6 tp6Var = this.a;
            tp6Var.setSelect(!tp6Var.isSelect());
            dw6.this.notifyItemChanged(this.b);
            dw6.this.b.click(dw6.this.u);
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ sp6 b;

        public e(int i, sp6 sp6Var) {
            this.a = i;
            this.b = sp6Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dw6.this.b.onItemChatVoice(dw6.this.g.b, this.a, this.b.getVoicePath());
        }
    }

    public static class f extends RecyclerView.ViewHolder {
        public fv1 a;
        public j b;

        public f(View view, j jVar) {
            super(view);
            this.b = jVar;
        }

        public fv1 getBinding() {
            return this.a;
        }

        public void setBinding(fv1 fv1Var) {
            this.a = fv1Var;
        }
    }

    public static class g extends RecyclerView.ViewHolder implements View.OnClickListener {
        public final j a;
        public hv1 b;

        public g(View view, j jVar) {
            super(view);
            this.a = jVar;
            view.findViewById(R.id.tv_name).setOnClickListener(this);
        }

        public hv1 getBinding() {
            return this.b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a != null) {
                view.getId();
            }
        }

        public void setBinding(hv1 hv1Var) {
            this.b = hv1Var;
        }
    }

    public static class h extends RecyclerView.ViewHolder {
        public iv1 a;
        public j b;

        public h(View view, j jVar) {
            super(view);
            this.b = jVar;
        }

        public iv1 getBinding() {
            return this.a;
        }

        public void setBinding(iv1 iv1Var) {
            this.a = iv1Var;
        }
    }

    public static class i extends RecyclerView.ViewHolder implements View.OnClickListener {
        public final j a;
        public kv1 b;

        public i(View view, j jVar) {
            super(view);
            this.a = jVar;
            view.findViewById(R.id.ic_voice).setOnClickListener(this);
        }

        public kv1 getBinding() {
            return this.b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a != null) {
                view.getId();
            }
        }

        public void setBinding(kv1 kv1Var) {
            this.b = kv1Var;
        }
    }

    public interface j {
        void click(boolean z);

        void onItemChatPlayVoice(View view, int i, sp6 sp6Var);

        void onItemChatVoice(View view, int i, String str);

        void onItemLongClick(boolean z, boolean z2);

        void onItemTranslate(int i, sp6 sp6Var);
    }

    public interface k {
        void click(int i);
    }

    public dw6(Context context, RecyclerView recyclerView) {
        this.a = context;
        this.m = recyclerView;
        recyclerView.setAdapter(this);
    }

    private int getSafeDefaultColor(Context context) {
        try {
            return gx2.getColor(context, com.watchfun.transcommon.R.color.base_purple);
        } catch (Resources.NotFoundException unused) {
            Log.e("ThemeColor", "默认颜色资源缺失，使用系统黑色");
            return -16777216;
        }
    }

    private int handleColorFallback(Context context, TypedValue typedValue) {
        int i2 = typedValue.type;
        return (i2 < 28 || i2 > 31) ? getSafeDefaultColor(context) : typedValue.data;
    }

    private int resolveThemeColor(Context context, @qb0 int i2) {
        try {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
                return getSafeDefaultColor(context);
            }
            int i3 = typedValue.resourceId;
            if (i3 == 0) {
                return handleColorFallback(context, typedValue);
            }
            try {
                return gx2.getColor(context, i3);
            } catch (Resources.NotFoundException unused) {
                return handleColorFallback(context, typedValue);
            }
        } catch (Exception e2) {
            Log.w("ThemeColor", "解析主题颜色失败，使用默认值", e2);
            return getSafeDefaultColor(context);
        }
    }

    private void updateRecyclerViewScrollPosition(TextView textView, int i2) {
        int height = textView.getHeight();
        int measuredHeight = this.m.getMeasuredHeight() / this.m.getLayoutManager().getItemCount();
        this.m.smoothScrollToPosition((height != 0 ? (i2 * measuredHeight) / height : (i2 * measuredHeight) / 10) + 200);
    }

    public String getCurrentPlayingMsgId() {
        return this.r;
    }

    public List<c.b> getHistoryRecentMSg() {
        ArrayList<tp6> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.c.size() >= 10) {
            ArrayList<tp6> arrayList3 = this.c;
            arrayList.addAll(arrayList3.subList(arrayList3.size() - 10, this.c.size()));
        } else {
            arrayList.addAll(this.c);
        }
        for (tp6 tp6Var : arrayList) {
            c.b bVar = new c.b();
            if (tp6Var.getGptAiMessage().getType() == 2) {
                bVar.setRole("user");
                bVar.setContent(tp6Var.getGptAiMessage().getDefaultCharacters());
            } else {
                bVar.setRole("assistant");
                bVar.setContent(tp6Var.getGptAiMessage().getResult());
            }
            arrayList2.add(bVar);
        }
        return arrayList2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<tp6> arrayList = this.c;
        if (arrayList == null || arrayList.size() <= 0) {
            return 0;
        }
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        if (!qc2.isEmpty(this.c)) {
            sp6 gptAiMessage = this.c.get(i2).getGptAiMessage();
            this.h = gptAiMessage.getType();
            this.l = gptAiMessage.getMultipleOptions();
        }
        int i3 = this.h;
        if (i3 == 2) {
            int i4 = this.l;
            if (i4 == 1) {
                return 1;
            }
            if (i4 == 2) {
                return 3;
            }
        } else if (i3 == 1) {
            int i5 = this.l;
            if (i5 == 1) {
                return 2;
            }
            if (i5 == 2) {
                return 4;
            }
        }
        return super.getItemViewType(i2);
    }

    public List<sp6> getSelectData() {
        ArrayList arrayList = new ArrayList();
        ArrayList<tp6> arrayList2 = this.c;
        if (arrayList2 != null) {
            for (tp6 tp6Var : arrayList2) {
                if (tp6Var.isSelect()) {
                    arrayList.add(tp6Var.getGptAiMessage());
                }
            }
        }
        return arrayList;
    }

    public boolean isWorking() {
        return this.o;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya RecyclerView.ViewHolder viewHolder, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        try {
            tp6 tp6Var = this.c.get(i2);
            sp6 gptAiMessage = tp6Var.getGptAiMessage();
            cy2 cy2Var = new cy2(this.a, kxd.getInstance().getInt(kxd.b.o1, u7g.a));
            if (viewHolder instanceof f) {
                this.e = ((f) viewHolder).a;
                this.e.f.setBackground(r20.getDrawable(cy2Var, R.drawable.btn_ai_light_blue).mutate());
                this.e.f.postInvalidate();
                this.e.H.setVisibility(8);
                this.e.L.setText(gptAiMessage.getDefaultCharacters().trim());
                if (i2 > 1) {
                    long messageTime = this.c.get(i2 - 1).getGptAiMessage().getMessageTime();
                    long messageTime2 = gptAiMessage.getMessageTime();
                    if (messageTime > 0 && messageTime2 - messageTime > 360000) {
                        this.e.H.setVisibility(0);
                        this.e.H.setText(pbg.stampToDate(messageTime2));
                    }
                } else {
                    long messageTime3 = gptAiMessage.getMessageTime();
                    this.e.H.setVisibility(0);
                    this.e.H.setText(pbg.stampToDate(messageTime3));
                }
                if (this.k && i2 == getItemCount() - 1) {
                    this.e.m.setVisibility(0);
                    AnimationDrawable animationDrawable = (AnimationDrawable) this.e.b.getDrawable();
                    this.n = animationDrawable;
                    animationDrawable.start();
                } else {
                    this.e.m.setVisibility(8);
                }
                if (this.t) {
                    this.e.C.setVisibility(0);
                    int iResolveThemeColor = resolveThemeColor(cy2Var, R.attr.imgbg);
                    if (tp6Var.isSelect()) {
                        this.e.C.setBackgroundResource(R.drawable.ic_edit_select);
                    } else {
                        this.e.C.setBackgroundResource(R.drawable.ic_edit_unselect);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("isEditMode =========");
                    sb.append(this.t);
                    a8g.applyVectorColorTint(this.e.C, iResolveThemeColor);
                } else {
                    this.e.C.setVisibility(8);
                }
                this.e.C.setOnClickListener(new a(tp6Var, i2));
                return;
            }
            if (!(viewHolder instanceof h)) {
                if (!(viewHolder instanceof i)) {
                    if (viewHolder instanceof g) {
                        hv1 hv1Var = ((g) viewHolder).b;
                        this.i = hv1Var;
                        hv1Var.c.setText(gptAiMessage.getResult());
                        return;
                    }
                    return;
                }
                this.g = ((i) viewHolder).b;
                if (gptAiMessage.getVoiceTime() != 0) {
                    long voiceTime = gptAiMessage.getVoiceTime();
                    this.g.e.setText(String.valueOf(voiceTime));
                    int i3 = (int) voiceTime;
                    if (i3 == 2) {
                        layoutParams = new RelativeLayout.LayoutParams(i3 * 80, -1);
                    } else if (3 > i3 || i3 > 4) {
                        layoutParams = (5 > i3 || i3 <= 8) ? new RelativeLayout.LayoutParams(i3 * 50, -1) : new RelativeLayout.LayoutParams(i3 * 50, -1);
                    } else {
                        layoutParams = new RelativeLayout.LayoutParams(i3 * 60, -1);
                    }
                    this.g.c.setLayoutParams(layoutParams);
                    this.g.d.setGravity(py6.c);
                    this.g.c.setGravity(17);
                }
                this.g.b.setBackgroundResource(R.drawable.ic_voice_playback);
                this.g.c.setOnClickListener(new e(i2, gptAiMessage));
                return;
            }
            this.f = ((h) viewHolder).a;
            int iResolveThemeColor2 = resolveThemeColor(cy2Var, R.attr.imgbg);
            a8g.applyTintToBackground(this.f.e, iResolveThemeColor2);
            if (this.j && i2 == getItemCount() - 1) {
                this.j = false;
                this.f.m.setVisibility(8);
                this.f.H.setVisibility(8);
            } else {
                this.f.m.setVisibility(0);
                this.f.f.setBackgroundResource(R.drawable.ic_ai_play);
                if (TextUtils.isEmpty(gptAiMessage.getResult())) {
                    this.f.H.setVisibility(8);
                } else {
                    this.f.H.setVisibility(0);
                    MarkDownHelper.getInstance().setText(gptAiMessage.getResult(), this.f.H);
                    if (TextUtils.isEmpty(this.r) || !TextUtils.equals(this.r, gptAiMessage.getMsgId())) {
                        this.f.f.setBackgroundResource(R.drawable.ic_ai_play);
                    } else {
                        this.f.f.setBackgroundResource(R.drawable.ic_ai_pause);
                    }
                }
                if (TextUtils.isEmpty(gptAiMessage.getReasoningResult())) {
                    this.f.c.setVisibility(8);
                } else {
                    this.f.c.setVisibility(0);
                    MarkDownHelper.getInstance().setText(gptAiMessage.getReasoningResult(), this.f.F);
                    if (TextUtils.isEmpty(this.r) || !TextUtils.equals(this.r, gptAiMessage.getMsgId())) {
                        this.f.f.setBackgroundResource(R.drawable.ic_ai_play);
                    } else {
                        this.f.f.setBackgroundResource(R.drawable.ic_ai_pause);
                    }
                }
                this.f.H.setLineSpacing(1.2f, 1.3f);
                this.f.F.setLineSpacing(1.2f, 1.3f);
            }
            this.f.m.setOnClickListener(new b(i2, gptAiMessage));
            this.f.L.setOnClickListener(new c(i2, gptAiMessage));
            if (this.t) {
                this.f.b.setVisibility(0);
                if (tp6Var.isSelect()) {
                    this.f.b.setBackgroundResource(R.drawable.ic_edit_select);
                } else {
                    this.f.b.setBackgroundResource(R.drawable.ic_edit_unselect);
                }
                a8g.applyVectorColorTint(this.f.b, iResolveThemeColor2);
            } else {
                this.f.b.setVisibility(8);
            }
            this.f.b.setOnClickListener(new d(tp6Var, i2));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public RecyclerView.ViewHolder onCreateViewHolder(@kya ViewGroup viewGroup, int i2) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i2 == 1) {
            this.e = fv1.inflate(layoutInflaterFrom, viewGroup, false);
            f fVar = new f(this.e.getRoot(), this.b);
            fVar.setBinding(this.e);
            return fVar;
        }
        if (i2 == 3) {
            this.g = kv1.inflate(layoutInflaterFrom, viewGroup, false);
            i iVar = new i(this.g.getRoot(), this.b);
            iVar.setBinding(this.g);
            return iVar;
        }
        if (i2 == 2) {
            this.f = iv1.inflate(layoutInflaterFrom, viewGroup, false);
            h hVar = new h(this.f.getRoot(), this.b);
            hVar.setBinding(this.f);
            return hVar;
        }
        this.i = hv1.inflate(layoutInflaterFrom, viewGroup, false);
        g gVar = new g(this.i.getRoot(), this.b);
        gVar.setBinding(this.i);
        return gVar;
    }

    @nrf({"NotifyDataSetChanged"})
    public void refreshData(sp6 sp6Var, boolean z, boolean z2) {
        this.j = z;
        this.k = z2;
        for (tp6 tp6Var : this.c) {
            if (TextUtils.equals(tp6Var.getGptAiMessage().getMsgId(), sp6Var.getMsgId())) {
                if (!TextUtils.isEmpty(sp6Var.getResult())) {
                    tp6Var.getGptAiMessage().setResult(sp6Var.getResult());
                }
                if (!TextUtils.isEmpty(sp6Var.getReasoningResult())) {
                    tp6Var.getGptAiMessage().setReasoningResult(sp6Var.getReasoningResult());
                }
                notifyDataSetChanged();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tp6(false, sp6Var));
        this.c.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void removeSelectData() {
        ArrayList<tp6> arrayList = this.c;
        if (arrayList != null) {
            Iterator<tp6> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().isSelect()) {
                    it.remove();
                }
            }
            notifyDataSetChanged();
        }
    }

    public void setAllSelectState(boolean z) {
        this.u = z;
        ArrayList<tp6> arrayList = this.c;
        if (arrayList != null) {
            Iterator<tp6> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelect(z);
            }
        }
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setCurrentPlayingMsgId(String str) {
        this.r = str;
        StringBuilder sb = new StringBuilder();
        sb.append("setCurrentPlayingMsgId: ");
        sb.append(str);
        notifyDataSetChanged();
    }

    @nrf({"NotifyDataSetChanged"})
    public void setData(List<sp6> list, boolean z, boolean z2) {
        this.j = z;
        this.k = z2;
        ArrayList arrayList = new ArrayList();
        Iterator<sp6> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new tp6(false, it.next()));
        }
        this.c.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void setEditMode(boolean z) {
        this.t = z;
        if (!z) {
            setAllSelectState(false);
        }
        notifyDataSetChanged();
    }

    public void setItemClickListener(j jVar) {
        this.b = jVar;
    }

    public void setOnItemClickListener(k kVar) {
        this.d = kVar;
    }

    public void setWorking(boolean z) {
        this.o = z;
    }

    public void updateMessage(sp6 sp6Var, int i2) {
        this.p = sp6Var;
        this.q = i2;
        notifyDataSetChanged();
    }

    public void updateUI(int i2) {
        notifyItemChanged(i2);
    }
}
