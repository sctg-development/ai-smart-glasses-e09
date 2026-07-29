package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.callvideo.bean.CallTransMessage;

/* JADX INFO: loaded from: classes5.dex */
public class uw8 {
    public static Integer a = null;
    public static float b = 0.0f;
    public static boolean c = false;

    public class a implements View.OnTouchListener {
        public final /* synthetic */ RecyclerView a;

        public a(RecyclerView recyclerView) {
            this.a = recyclerView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                float unused = uw8.b = motionEvent.getY();
                return false;
            }
            if (action != 1) {
                if (action == 2) {
                    boolean unused2 = uw8.c = Math.abs(motionEvent.getY() - uw8.b) < ((float) uw8.a.intValue());
                }
            } else if (uw8.c) {
                uw8.changeListVisible(this.a, "RecyclerView.ACTION_UP");
            }
            return false;
        }
    }

    public class b implements gm1.a {
        public final /* synthetic */ RecyclerView a;

        public b(RecyclerView recyclerView) {
            this.a = recyclerView;
        }

        @Override // gm1.a
        public void onItemLongClick(View view, int i, CallTransMessage callTransMessage, boolean z) {
            uw8.changeListVisible(this.a, "Adapter.setOnItemClickListener");
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ RecyclerView a;

        public c(RecyclerView recyclerView) {
            this.a = recyclerView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            uw8.changeListVisible(this.a, "touchView.setOnClickListener");
        }
    }

    @nrf({"ClickableViewAccessibility"})
    public static void bindingRecyclerView(RecyclerView recyclerView, View view) {
        if (a == null) {
            a = Integer.valueOf(ViewConfiguration.get(recyclerView.getContext()).getScaledEdgeSlop());
        }
        recyclerView.setOnTouchListener(new a(recyclerView));
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof gm1) {
            ((gm1) adapter).setOnItemClickListener(new b(recyclerView));
        }
        recyclerView.getParent();
        view.setOnClickListener(new c(recyclerView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void changeListVisible(RecyclerView recyclerView, String str) {
        recyclerView.setVisibility(recyclerView.getVisibility() != 0 ? 0 : 8);
    }
}
