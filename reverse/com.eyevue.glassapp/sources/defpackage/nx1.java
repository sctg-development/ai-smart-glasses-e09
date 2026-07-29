package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.BaseAdapter;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mylhyl.circledialog.BaseCircleDialog;
import com.mylhyl.circledialog.CircleParams;
import com.mylhyl.circledialog.params.AdParams;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.CloseParams;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.InputParams;
import com.mylhyl.circledialog.params.ItemsParams;
import com.mylhyl.circledialog.params.LottieParams;
import com.mylhyl.circledialog.params.PopupParams;
import com.mylhyl.circledialog.params.ProgressParams;
import com.mylhyl.circledialog.params.SubTitleParams;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.params.TitleParams;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class nx1 {
    public BaseCircleDialog a;

    public static class b {
        public nx1 a;
        public CircleParams b;

        public b() {
            CircleParams circleParams = new CircleParams();
            this.b = circleParams;
            circleParams.H = new DialogParams();
        }

        private void newAdParams() {
            CircleParams circleParams = this.b;
            if (circleParams.w1 == null) {
                circleParams.w1 = new AdParams();
            }
        }

        private void newCloseParams() {
            CircleParams circleParams = this.b;
            if (circleParams.v1 == null) {
                circleParams.v1 = new CloseParams();
            }
        }

        private void newInputParams() {
            CircleParams circleParams = this.b;
            if (circleParams.h1 == null) {
                circleParams.h1 = new InputParams();
            }
        }

        private void newItemsParams() {
            CircleParams circleParams = this.b;
            if (circleParams.Y == null) {
                circleParams.Y = new ItemsParams();
            }
        }

        private void newLottieParams() {
            CircleParams circleParams = this.b;
            if (circleParams.g1 == null) {
                circleParams.g1 = new LottieParams();
            }
        }

        private void newNegativeParams() {
            CircleParams circleParams = this.b;
            if (circleParams.Q == null) {
                circleParams.Q = new ButtonParams();
                this.b.Q.b = lx1.i;
            }
        }

        private void newNeutralParams() {
            CircleParams circleParams = this.b;
            if (circleParams.i1 == null) {
                circleParams.i1 = new ButtonParams();
            }
        }

        private void newPopupParams() {
            CircleParams circleParams = this.b;
            if (circleParams.t1 == null) {
                circleParams.t1 = new PopupParams();
            }
        }

        private void newPositiveParams() {
            CircleParams circleParams = this.b;
            if (circleParams.X == null) {
                circleParams.X = new ButtonParams();
            }
        }

        private void newProgressParams() {
            CircleParams circleParams = this.b;
            if (circleParams.Z == null) {
                circleParams.Z = new ProgressParams();
            }
        }

        private void newSubTitleParams() {
            CircleParams circleParams = this.b;
            if (circleParams.M == null) {
                circleParams.M = new SubTitleParams();
            }
        }

        private void newTextParams() {
            CircleParams circleParams = this.b;
            if (circleParams.N == null) {
                circleParams.N = new TextParams();
            }
        }

        private void newTitleParams() {
            CircleParams circleParams = this.b;
            if (circleParams.L == null) {
                circleParams.L = new TitleParams();
            }
        }

        public b bottomFull() {
            DialogParams dialogParams = this.b.H;
            dialogParams.a = 80;
            dialogParams.L = 0;
            dialogParams.e = 1.0f;
            dialogParams.N = 0;
            return this;
        }

        public b configDialog(@kya jq2 jq2Var) {
            jq2Var.onConfig(this.b.H);
            return this;
        }

        public b configInput(@kya kq2 kq2Var) {
            newInputParams();
            kq2Var.onConfig(this.b.h1);
            return this;
        }

        public b configItems(@kya lq2 lq2Var) {
            newItemsParams();
            lq2Var.onConfig(this.b.Y);
            return this;
        }

        public b configLottie(@kya mq2 mq2Var) {
            newLottieParams();
            mq2Var.onConfig(this.b.g1);
            return this;
        }

        public b configNegative(@kya fq2 fq2Var) {
            newNegativeParams();
            fq2Var.onConfig(this.b.Q);
            return this;
        }

        public b configNeutral(@kya fq2 fq2Var) {
            newNeutralParams();
            fq2Var.onConfig(this.b.i1);
            return this;
        }

        public b configPopup(@kya nq2 nq2Var) {
            newPopupParams();
            nq2Var.onConfig(this.b.t1);
            return this;
        }

        public b configPositive(@kya fq2 fq2Var) {
            newPositiveParams();
            fq2Var.onConfig(this.b.X);
            return this;
        }

        public b configProgress(@kya oq2 oq2Var) {
            newProgressParams();
            oq2Var.onConfig(this.b.Z);
            return this;
        }

        public b configSubTitle(@kya pq2 pq2Var) {
            newSubTitleParams();
            pq2Var.onConfig(this.b.M);
            return this;
        }

        public b configText(@kya qq2 qq2Var) {
            newTextParams();
            qq2Var.onConfig(this.b.N);
            return this;
        }

        public b configTitle(@kya rq2 rq2Var) {
            newTitleParams();
            rq2Var.onConfig(this.b.L);
            return this;
        }

        public BaseCircleDialog create() {
            if (this.a == null) {
                this.a = new nx1();
            }
            return this.a.create(this.b);
        }

        public b playLottieAnimation() {
            newLottieParams();
            this.b.g1.C = true;
            return this;
        }

        public void refresh() {
            nx1 nx1Var = this.a;
            if (nx1Var != null) {
                nx1Var.refresh();
            }
        }

        public b setAdIndicator(boolean z) {
            newAdParams();
            this.b.w1.c = z;
            return this;
        }

        public b setAdIndicatorPoint(@ui4 int i) {
            newAdParams();
            this.b.w1.d = i;
            return this;
        }

        public b setAdResId(@ui4 int i, okb okbVar) {
            newAdParams();
            return setAdResId(new int[]{i}, okbVar);
        }

        public b setAdUrl(String str, okb okbVar) {
            return setAdUrl(new String[]{str}, okbVar);
        }

        public b setBodyView(@zj8 int i, elb elbVar) {
            CircleParams circleParams = this.b;
            circleParams.j1 = i;
            circleParams.l1 = elbVar;
            return this;
        }

        public b setCancelable(boolean z) {
            this.b.H.c = z;
            return this;
        }

        public b setCanceledOnTouchOutside(boolean z) {
            this.b.H.b = z;
            return this;
        }

        public b setCloseConnector(int i, int i2) {
            newCloseParams();
            CloseParams closeParams = this.b.v1;
            closeParams.e = i;
            closeParams.f = i2;
            return this;
        }

        public b setCloseGravity(int i) {
            newCloseParams();
            this.b.v1.d = i;
            return this;
        }

        public b setClosePadding(int[] iArr) {
            newCloseParams();
            this.b.v1.c = iArr;
            return this;
        }

        public b setCloseResId(@ui4 int i) {
            setCloseResId(i, 0);
            return this;
        }

        public b setGravity(int i) {
            this.b.H.a = i;
            return this;
        }

        public b setImageLoadEngine(qi7 qi7Var) {
            this.b.x1 = qi7Var;
            return this;
        }

        public b setInputCounter(int i) {
            newInputParams();
            this.b.h1.Z = i;
            return this;
        }

        public b setInputCounterColor(@m92 int i) {
            newInputParams();
            this.b.h1.h1 = i;
            return this;
        }

        public b setInputEmoji(boolean z) {
            newInputParams();
            this.b.h1.j1 = z;
            return this;
        }

        public b setInputHeight(int i) {
            newInputParams();
            this.b.h1.b = i;
            return this;
        }

        public b setInputHint(@kya String str) {
            newInputParams();
            this.b.h1.c = str;
            return this;
        }

        public b setInputShowKeyboard(boolean z) {
            newInputParams();
            this.b.h1.i1 = z;
            return this;
        }

        public b setInputText(@kya String str) {
            newInputParams();
            this.b.h1.Q = str;
            return this;
        }

        public b setItems(@kya Object obj, tmb tmbVar) {
            newItemsParams();
            CircleParams circleParams = this.b;
            circleParams.u1 = true;
            circleParams.Y.a = obj;
            circleParams.f = tmbVar;
            return this;
        }

        public b setItemsViewBinder(tx1 tx1Var) {
            newItemsParams();
            this.b.Y.Y = tx1Var;
            return this;
        }

        public b setLottieAnimation(String str) {
            newLottieParams();
            this.b.g1.m = str;
            return this;
        }

        public b setLottieLoop(boolean z) {
            newLottieParams();
            this.b.g1.F = z;
            return this;
        }

        public b setLottieSize(int i, int i2) {
            newLottieParams();
            LottieParams lottieParams = this.b.g1;
            lottieParams.e = i;
            lottieParams.d = i2;
            return this;
        }

        public b setLottieText(String str) {
            newLottieParams();
            this.b.g1.H = str;
            return this;
        }

        public b setMaxHeight(@it5(from = 0.0d, to = 1.0d) float f) {
            this.b.H.X = f;
            return this;
        }

        public b setNegative(@kya String str, View.OnClickListener onClickListener) {
            newNegativeParams();
            CircleParams circleParams = this.b;
            circleParams.Q.f = str;
            circleParams.c = onClickListener;
            return this;
        }

        public b setNeutral(@kya String str, View.OnClickListener onClickListener) {
            newNeutralParams();
            CircleParams circleParams = this.b;
            circleParams.i1.f = str;
            circleParams.b = onClickListener;
            return this;
        }

        public b setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.b.C = onCancelListener;
            return this;
        }

        public b setOnCreateButtonListener(flb flbVar) {
            this.b.r1 = flbVar;
            return this;
        }

        public b setOnCreateInputListener(glb glbVar) {
            this.b.q1 = glbVar;
            return this;
        }

        public b setOnCreateLottieListener(hlb hlbVar) {
            this.b.n1 = hlbVar;
            return this;
        }

        public b setOnCreateProgressListener(ilb ilbVar) {
            this.b.m1 = ilbVar;
            return this;
        }

        public b setOnCreateTextListener(jlb jlbVar) {
            this.b.p1 = jlbVar;
            return this;
        }

        public b setOnCreateTitleListener(@kya klb klbVar) {
            this.b.o1 = klbVar;
            return this;
        }

        public b setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.b.m = onDismissListener;
            return this;
        }

        public b setOnShowListener(DialogInterface.OnShowListener onShowListener) {
            this.b.F = onShowListener;
            return this;
        }

        public b setPopup(View view, int i) {
            newPopupParams();
            PopupParams popupParams = this.b.t1;
            popupParams.j1 = view;
            popupParams.Z = i;
            return this;
        }

        public b setPopupItems(@kya Object obj, qnb qnbVar) {
            newPopupParams();
            CircleParams circleParams = this.b;
            circleParams.t1.a = obj;
            circleParams.e = qnbVar;
            return this;
        }

        public b setPopupTriangleShow(boolean z) {
            newPopupParams();
            this.b.t1.i1 = z;
            return this;
        }

        public b setPopupTriangleSize(int i, int i2) {
            newPopupParams();
            this.b.t1.h1 = new int[]{i, i2};
            return this;
        }

        public b setPositive(@kya String str, View.OnClickListener onClickListener) {
            newPositiveParams();
            CircleParams circleParams = this.b;
            circleParams.X.f = str;
            circleParams.a = onClickListener;
            return this;
        }

        public b setPositiveInput(@kya String str, bmb bmbVar) {
            newPositiveParams();
            CircleParams circleParams = this.b;
            circleParams.X.f = str;
            circleParams.d = bmbVar;
            return this;
        }

        public b setProgress(int i, int i2) {
            newProgressParams();
            ProgressParams progressParams = this.b.Z;
            progressParams.f = i;
            progressParams.m = i2;
            return this;
        }

        public b setProgressDrawable(@ui4 int i) {
            newProgressParams();
            this.b.Z.d = i;
            return this;
        }

        public b setProgressHeight(int i) {
            newProgressParams();
            this.b.Z.e = i;
            return this;
        }

        public b setProgressStyle(int i) {
            newProgressParams();
            this.b.Z.a = i;
            return this;
        }

        public b setProgressText(@kya String str) {
            newProgressParams();
            this.b.Z.C = str;
            return this;
        }

        public b setRadius(int i) {
            this.b.H.L = i;
            return this;
        }

        public b setSubTitle(@kya String str) {
            newSubTitleParams();
            this.b.M.a = str;
            return this;
        }

        public b setSubTitleColor(@m92 int i) {
            newSubTitleParams();
            this.b.M.e = i;
            return this;
        }

        public b setText(@kya String str) {
            newTextParams();
            this.b.N.b = str;
            return this;
        }

        public b setTextColor(@m92 int i) {
            newTextParams();
            this.b.N.e = i;
            return this;
        }

        public b setTitle(@kya String str) {
            newTitleParams();
            this.b.L.a = str;
            return this;
        }

        public b setTitleColor(@m92 int i) {
            newTitleParams();
            this.b.L.e = i;
            return this;
        }

        public b setTitleIcon(@ui4 int i) {
            newTitleParams();
            this.b.L.F = i;
            return this;
        }

        public b setWidth(@it5(from = 0.0d, to = 1.0d) float f) {
            this.b.H.e = f;
            return this;
        }

        public b setYoff(int i) {
            this.b.H.N = i;
            return this;
        }

        public BaseCircleDialog show(FragmentManager fragmentManager) {
            BaseCircleDialog baseCircleDialogCreate = create();
            this.a.show(fragmentManager);
            return baseCircleDialogCreate;
        }

        public b setAdUrl(String[] strArr, okb okbVar) {
            newAdParams();
            CircleParams circleParams = this.b;
            circleParams.w1.b = strArr;
            circleParams.y1 = okbVar;
            return this;
        }

        public b setCloseResId(@ui4 int i, int i2) {
            newCloseParams();
            CloseParams closeParams = this.b.v1;
            closeParams.a = i;
            closeParams.b = i2;
            return this;
        }

        public b setAdResId(@ui4 int[] iArr, okb okbVar) {
            newAdParams();
            CircleParams circleParams = this.b;
            circleParams.w1.a = iArr;
            circleParams.y1 = okbVar;
            return this;
        }

        public b setBodyView(View view, elb elbVar) {
            CircleParams circleParams = this.b;
            circleParams.k1 = view;
            circleParams.l1 = elbVar;
            return this;
        }

        public b setInputCounter(int i, cmb cmbVar) {
            newInputParams();
            CircleParams circleParams = this.b;
            circleParams.h1.Z = i;
            circleParams.s1 = cmbVar;
            return this;
        }

        public b setInputText(@kya String str, @kya String str2) {
            newInputParams();
            InputParams inputParams = this.b.h1;
            inputParams.Q = str;
            inputParams.c = str2;
            return this;
        }

        public b setLottieAnimation(int i) {
            newLottieParams();
            this.b.g1.f = i;
            return this;
        }

        public b setCloseConnector(int i, int i2, int i3) {
            newCloseParams();
            CloseParams closeParams = this.b.v1;
            closeParams.e = i;
            closeParams.f = i2;
            closeParams.m = i3;
            return this;
        }

        public b setPopupItems(@kya Object obj, RecyclerView.LayoutManager layoutManager, qnb qnbVar) {
            newPopupParams();
            CircleParams circleParams = this.b;
            PopupParams popupParams = circleParams.t1;
            popupParams.a = obj;
            popupParams.L = layoutManager;
            circleParams.e = qnbVar;
            return this;
        }

        public b setAdUrl(List<String> list, okb okbVar) {
            return setAdUrl((String[]) list.toArray(new String[list.size()]), okbVar);
        }

        public b setItems(@kya BaseAdapter baseAdapter, tmb tmbVar) {
            newItemsParams();
            CircleParams circleParams = this.b;
            circleParams.u1 = true;
            circleParams.Y.F = baseAdapter;
            circleParams.f = tmbVar;
            return this;
        }

        public b setPopupItems(@kya RecyclerView.Adapter adapter, RecyclerView.LayoutManager layoutManager) {
            newPopupParams();
            PopupParams popupParams = this.b.t1;
            popupParams.L = layoutManager;
            popupParams.H = adapter;
            return this;
        }

        public b setItems(@kya Object obj, @kya qnb qnbVar) {
            newItemsParams();
            CircleParams circleParams = this.b;
            circleParams.u1 = false;
            circleParams.Y.a = obj;
            circleParams.e = qnbVar;
            return this;
        }

        public b setPopupItems(@kya RecyclerView.Adapter adapter, RecyclerView.LayoutManager layoutManager, RecyclerView.ItemDecoration itemDecoration) {
            newPopupParams();
            PopupParams popupParams = this.b.t1;
            popupParams.L = layoutManager;
            popupParams.N = itemDecoration;
            popupParams.H = adapter;
            return this;
        }

        public b setItems(@kya Object obj, RecyclerView.LayoutManager layoutManager, @kya qnb qnbVar) {
            newItemsParams();
            CircleParams circleParams = this.b;
            circleParams.u1 = false;
            ItemsParams itemsParams = circleParams.Y;
            itemsParams.a = obj;
            itemsParams.L = layoutManager;
            circleParams.e = qnbVar;
            return this;
        }

        public b setItems(@kya RecyclerView.Adapter adapter, @kya RecyclerView.LayoutManager layoutManager) {
            newItemsParams();
            CircleParams circleParams = this.b;
            circleParams.u1 = false;
            ItemsParams itemsParams = circleParams.Y;
            itemsParams.L = layoutManager;
            itemsParams.H = adapter;
            return this;
        }

        public b setItems(@kya RecyclerView.Adapter adapter, @kya RecyclerView.LayoutManager layoutManager, @kya RecyclerView.ItemDecoration itemDecoration) {
            newItemsParams();
            CircleParams circleParams = this.b;
            circleParams.u1 = false;
            ItemsParams itemsParams = circleParams.Y;
            itemsParams.L = layoutManager;
            itemsParams.N = itemDecoration;
            itemsParams.H = adapter;
            return this;
        }
    }

    public BaseCircleDialog create(CircleParams circleParams) {
        BaseCircleDialog baseCircleDialogNewAbsCircleDialog = BaseCircleDialog.newAbsCircleDialog(circleParams);
        this.a = baseCircleDialogNewAbsCircleDialog;
        return baseCircleDialogNewAbsCircleDialog;
    }

    public void refresh() {
        Dialog dialog;
        BaseCircleDialog baseCircleDialog = this.a;
        if (baseCircleDialog == null || (dialog = baseCircleDialog.getDialog()) == null || !dialog.isShowing()) {
            return;
        }
        this.a.refreshView();
    }

    public void show(FragmentManager fragmentManager) {
        this.a.show(fragmentManager, "circleDialog");
    }

    private nx1() {
    }
}
