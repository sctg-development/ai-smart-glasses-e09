package com.watchfun.trans.translation;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.R;
import com.watchfun.trans.database.transmachine.TransMachineDatabase;
import com.watchfun.transcommon.widget.BottomEditView;
import defpackage.afa;
import defpackage.ei5;
import defpackage.ekg;
import defpackage.fw8;
import defpackage.gx2;
import defpackage.j9h;
import defpackage.jd;
import defpackage.khd;
import defpackage.nkg;
import defpackage.pqe;
import defpackage.tkg;
import defpackage.vbd;
import defpackage.vbg;
import defpackage.xgb;
import defpackage.yi5;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TransMachineRecordActivity extends BaseActivity<jd> {
    public static final int H = 44100;
    public boolean C = false;
    public boolean F = false;
    public TransMachineDatabase a;
    public ekg b;
    public com.watchfun.trans.translation.a c;
    public TransMachineRecordActivity d;
    public ArrayList<tkg> e;
    public khd f;
    public vbd m;

    public class a implements xgb<List<tkg>> {
        public a() {
        }

        @Override // defpackage.xgb
        public void onChanged(List<tkg> transMachineRecords) {
            TransMachineRecordActivity.this.e.clear();
            TransMachineRecordActivity.this.e.addAll(transMachineRecords);
            TransMachineRecordActivity.this.c.setData(TransMachineRecordActivity.this.e);
        }
    }

    public class b implements com.watchfun.trans.translation.a.b {
        public b() {
        }

        @Override // com.watchfun.trans.translation.a.b
        public void click(boolean isSelect) {
            TransMachineRecordActivity.this.C = isSelect;
            ((jd) ((BaseActivity) TransMachineRecordActivity.this).binding).b.setViewSelected(TransMachineRecordActivity.this.C);
        }

        @Override // com.watchfun.trans.translation.a.b
        public void onItemClick(tkg record) {
            try {
                if (TextUtils.isEmpty(record.getSourceVoicePath())) {
                    return;
                }
                Intent intent = new Intent(TransMachineRecordActivity.this.d, (Class<?>) TransMachineRecordDetailActivity.class);
                intent.putExtra(TransMachineRecordDetailActivity.N, record.getId());
                TransMachineRecordActivity.this.startActivity(intent);
            } catch (Exception e) {
                Log.e("yujl", e.toString());
            }
        }

        @Override // com.watchfun.trans.translation.a.b
        public void onShareClick(tkg record) {
            if (TextUtils.isEmpty(record.getSourceVoicePath())) {
                return;
            }
            TransMachineRecordActivity.this.showRecordShareDialog(record);
        }
    }

    public class c implements BottomEditView.OnEditClickListener {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            for (tkg tkgVar : TransMachineRecordActivity.this.b.getAllRecord()) {
                yi5.delete(tkgVar.getSourcePcmPath());
                yi5.delete(tkgVar.getSourceVoicePath());
            }
            TransMachineRecordActivity.this.b.deleteAllRecord();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransMachineRecordActivity.this.c.setEditMode(false);
            TransMachineRecordActivity.this.updateRecyclerViewBottomMargin(false);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                k.getCachedPool().execute(new Runnable() { // from class: wkg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
                ((jd) ((BaseActivity) TransMachineRecordActivity.this).binding).b.setVisibility(8);
            } else {
                for (tkg tkgVar : TransMachineRecordActivity.this.c.getSelectData()) {
                    TransMachineRecordActivity.this.b.deleteSelectRecordData(tkgVar.getTime());
                    yi5.delete(tkgVar.getSourceVoicePath());
                }
            }
            TransMachineRecordActivity.this.c.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransMachineRecordActivity.this.c.setAllSelectState(isAllSelect);
        }
    }

    public class d implements vbd.a {
        public final /* synthetic */ tkg a;

        public d(final tkg val$record) {
            this.a = val$record;
        }

        @Override // vbd.a
        public void cancel() {
            TransMachineRecordActivity.this.m.dismiss();
            TransMachineRecordActivity.this.m = null;
        }

        @Override // vbd.a
        public void delete() {
            TransMachineRecordActivity.this.b.deleteRecordById(this.a.getId());
            TransMachineRecordActivity.this.m.dismiss();
            TransMachineRecordActivity.this.m = null;
        }

        @Override // vbd.a
        public void rename() {
            TransMachineRecordActivity.this.showRenameDialog(this.a);
            TransMachineRecordActivity.this.m.dismiss();
            TransMachineRecordActivity.this.m = null;
        }

        @Override // vbd.a
        public void shareAudio() {
            String sourceVoicePath = this.a.getSourceVoicePath();
            if (TextUtils.isEmpty(sourceVoicePath)) {
                return;
            }
            File file = new File(sourceVoicePath);
            if (file.exists()) {
                pqe.shareMp3File(TransMachineRecordActivity.this.d, file);
            }
            TransMachineRecordActivity.this.m.dismiss();
            TransMachineRecordActivity.this.m = null;
        }

        @Override // vbd.a
        public void shareText() {
            List<nkg> messageList = this.a.getMessageList();
            StringBuilder sb = new StringBuilder();
            sb.append(this.a.getName());
            sb.append(System.lineSeparator());
            sb.append(TransMachineRecordActivity.this.d.getResources().getString(R.string.duration));
            sb.append(j9h.c);
            sb.append(vbg.formatLongToTime(this.a.getDuration()));
            sb.append(fw8.c);
            sb.append(TransMachineRecordActivity.this.d.getResources().getString(R.string.time));
            sb.append(vbg.formatLongToDate(this.a.getTime()));
            sb.append(System.lineSeparator());
            for (nkg nkgVar : messageList) {
                sb.append(nkgVar.getResult());
                sb.append(System.lineSeparator());
                sb.append(nkgVar.getTransResult());
                sb.append(System.lineSeparator());
            }
            String string = sb.toString();
            pqe.shareTextFile(TransMachineRecordActivity.this.d, ei5.getTextPath(TransMachineRecordActivity.this.d, this.a.getName()), string);
            TransMachineRecordActivity.this.m.dismiss();
            TransMachineRecordActivity.this.m = null;
        }
    }

    public class e implements khd.b {
        public final /* synthetic */ tkg a;

        public e(final tkg val$record) {
            this.a = val$record;
        }

        @Override // khd.b
        public void onCancel() {
            TransMachineRecordActivity.this.f.dismiss();
            TransMachineRecordActivity.this.f = null;
        }

        @Override // khd.b
        public void onSure(String name) {
            if (TextUtils.isEmpty(name)) {
                ToastUtils.showShort(TransMachineRecordActivity.this.d.getResources().getString(R.string.title_cannot_be_empty));
            } else {
                String mP3Path = ei5.getMP3Path(TransMachineRecordActivity.this.d, vbg.formatLongToYMDHMSS(this.a.getTime()), name);
                if (ei5.renameFile(mP3Path, this.a)) {
                    TransMachineRecordActivity.this.b.reRecordNameById(this.a.getId(), name, mP3Path);
                } else {
                    ToastUtils.showShort(TransMachineRecordActivity.this.d.getResources().getString(com.watchfun.transcommon.R.string.reboot_failed));
                }
            }
            TransMachineRecordActivity.this.f.dismiss();
            TransMachineRecordActivity.this.f = null;
        }
    }

    private void initRv() {
        this.e = new ArrayList<>();
        this.b.getAllRecordLiveData().observe(this, new a());
        ((jd) this.binding).d.setLayoutManager(new LinearLayoutManager(this, 1, false));
        com.watchfun.trans.translation.a aVar = new com.watchfun.trans.translation.a(this.d);
        this.c = aVar;
        aVar.setData(this.e);
        ((jd) this.binding).d.setAdapter(this.c);
        ((jd) this.binding).d.addItemDecoration(new afa(gx2.getDrawable(this.d, R.drawable.divider_middle), 16, 16));
        this.c.setOnItemClickListener(new b());
        ((jd) this.binding).b.setOnEditClickListener(new c());
        ((jd) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: vkg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initRv$1(view);
            }
        });
    }

    private void initUI() {
        initRv();
        ((jd) this.binding).f.setOnClickListener(new View.OnClickListener() { // from class: ukg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initRv$1(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$0(View view) {
        com.watchfun.trans.translation.a aVar = this.c;
        if (aVar != null) {
            aVar.setEditMode(!this.F);
            boolean z = !this.F;
            this.F = z;
            ((jd) this.binding).b.setEditMode(z);
            updateRecyclerViewBottomMargin(this.F);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRecordShareDialog(tkg record) {
        if (this.m == null) {
            this.m = new vbd(this, new d(record));
        }
        if (this.m.isShowing()) {
            return;
        }
        this.m.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showRenameDialog(tkg record) {
        if (this.f == null) {
            this.f = new khd(this, record, new e(record));
        }
        if (this.f.isShowing()) {
            return;
        }
        this.f.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewBottomMargin(boolean isEditMode) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((jd) this.binding).d.getLayoutParams();
        layoutParams.bottomMargin = isEditMode ? (int) TypedValue.applyDimension(1, 90.0f, getResources().getDisplayMetrics()) : 0;
        ((jd) this.binding).d.setLayoutParams(layoutParams);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TransMachineDatabase database = TransMachineDatabase.getDatabase(this);
        this.a = database;
        this.b = database.messageDao();
        this.d = this;
        initUI();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        updateRecyclerViewBottomMargin(false);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public jd getViewBinding() {
        return jd.inflate(getLayoutInflater());
    }
}
