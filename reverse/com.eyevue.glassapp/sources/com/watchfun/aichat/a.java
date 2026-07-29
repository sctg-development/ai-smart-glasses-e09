package com.watchfun.aichat;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.transcommon.bean.ai.AiModelBean;
import defpackage.p5f;
import defpackage.vk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends PopupWindow {
    public RecyclerView a;
    public View b;
    public vk c;
    public View d;
    public int e;
    public c f;
    public List<AiModelBean> g = new ArrayList();

    /* JADX INFO: renamed from: com.watchfun.aichat.a$a, reason: collision with other inner class name */
    public class C0278a implements PopupWindow.OnDismissListener {
        public final /* synthetic */ ViewGroup a;

        public C0278a(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a.this.removeMaskView(this.a);
        }
    }

    public class b implements c {
        public b() {
        }

        @Override // com.watchfun.aichat.a.c
        public void onItemClick(int i, AiModelBean aiModelBean) {
            Iterator it = a.this.g.iterator();
            while (it.hasNext()) {
                ((AiModelBean) it.next()).setSelected(false);
            }
            aiModelBean.setSelected(true);
            a.this.dismiss();
            if (a.this.f != null) {
                a.this.f.onItemClick(i, aiModelBean);
            }
        }
    }

    public interface c {
        void onItemClick(int i, AiModelBean aiModelBean);
    }

    public a(Context context, ViewGroup viewGroup) {
        this.b = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.pop_window_ai_model, (ViewGroup) null);
        int width = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth() - (p5f.dp2px(110.0f) * 2);
        this.e = width;
        setWidth(width);
        setHeight(-2);
        setContentView(this.b);
        setBackgroundDrawable(new ColorDrawable(0));
        setOutsideTouchable(true);
        setFocusable(true);
        setOnDismissListener(new C0278a(viewGroup));
        initView(context);
    }

    private void addMaskView(Context context, ViewGroup viewGroup) {
        this.d = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = p5f.dp2px(150.0f);
        this.d.setLayoutParams(layoutParams);
        this.d.setBackgroundColor(Color.parseColor("#aa000000"));
        if (viewGroup != null) {
            viewGroup.addView(this.d);
        }
    }

    private void initView(Context context) {
        RecyclerView recyclerView = (RecyclerView) this.b.findViewById(R.id.rv_ai_model);
        this.a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        vk vkVar = new vk(new b());
        this.c = vkVar;
        this.a.setAdapter(vkVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMaskView(ViewGroup viewGroup) {
        View view = this.d;
        if (view == null || viewGroup == null) {
            return;
        }
        viewGroup.removeView(view);
        this.d = null;
    }

    public int getXOffset(Context context) {
        return (((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth() - this.e) / 2;
    }

    public void setData(List<AiModelBean> list) {
        this.g.clear();
        if (list != null) {
            this.g.addAll(list);
        }
        this.c.setDatas(list);
    }

    public void setListener(c cVar) {
        this.f = cVar;
    }
}
