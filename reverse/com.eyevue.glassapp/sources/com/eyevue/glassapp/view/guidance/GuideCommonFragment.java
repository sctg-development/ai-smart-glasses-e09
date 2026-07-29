package com.eyevue.glassapp.view.guidance;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import com.eyevue.common.bean.guid.NewGuidBean;
import com.eyevue.glassapp.base.BaseBluetoothFragment;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AiLangUtil;
import defpackage.e0b;
import defpackage.fvf;
import defpackage.hv6;
import defpackage.ki6;
import defpackage.l1b;
import defpackage.n07;
import defpackage.p84;
import defpackage.rc4;
import defpackage.rva;
import defpackage.svg;
import defpackage.tsf;
import defpackage.vdg;
import defpackage.w69;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GuideCommonFragment extends BaseBluetoothFragment<ki6> implements n07.a, BaseBluetoothFragment.f {
    private static final String ARG_TAB_NAME_MODE = "tab_name_mode";
    List<NewGuidBean> listData = new ArrayList();
    private rva mPresenter;
    private fvf tabNameMode;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((ki6) ((BaseBluetoothFragment) GuideCommonFragment.this).binding).N.setVisibility(8);
            ((ki6) ((BaseBluetoothFragment) GuideCommonFragment.this).binding).Q.seekTo(0);
            ((ki6) ((BaseBluetoothFragment) GuideCommonFragment.this).binding).Q.start();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ fvf a;

        public b(final fvf val$tabNameMode) {
            this.a = val$tabNameMode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (this.a.getAction() != null) {
                GuideCommonFragment.this.addDevice();
                return;
            }
            if (this.a.getActivityClass() != null) {
                String str = hv6.r;
                String str2 = hv6.b;
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    vdg.showToastShort(GuideCommonFragment.this.getString(R.string.eyevue_add_device_dialog_tip));
                    return;
                }
                w69 loginSkipMode = GuideCommonFragment.this.getLoginSkipMode(this.a.getId());
                if (loginSkipMode != null) {
                    Intent intent = new Intent(GuideCommonFragment.this.getActivity(), this.a.getActivityClass());
                    if (loginSkipMode == w69.TRANSLATOR) {
                        GuideCommonFragment.this.toTrans(intent, loginSkipMode);
                        return;
                    } else {
                        GuideCommonFragment.this.startToTransView(intent, loginSkipMode);
                        return;
                    }
                }
                if (this.a.getId() == fvf.AI_DIALOG.getId()) {
                    GuideCommonFragment.this.requireActivity().finish();
                    tsf tsfVar = new tsf();
                    tsfVar.b = true;
                    e0b.defaultCenter().publish(tsfVar);
                }
                f.e("lttttt", "mode is null::" + this.a.getId());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public w69 getLoginSkipMode(int id) {
        switch (id) {
            case 3:
                return w69.FREEDOM_TALK;
            case 4:
                return w69.TRANSLATOR;
            case 5:
            default:
                return null;
            case 6:
                return w69.PHONE_HEADSET;
            case 7:
                return w69.DUAL_EAR;
            case 8:
                return w69.VOICE_NOTE;
            case 9:
                return w69.PHOTO_TRANS;
            case 10:
                return w69.VIDEO_AUDIO_CALL;
            case 11:
                return w69.REAL_TIME_TRANS;
            case 12:
                return w69.TEXT_TRANS;
        }
    }

    private NewGuidBean getNewGuidBeanById(int id) {
        if (id <= 0 || id > this.listData.size()) {
            return null;
        }
        return this.listData.get(id - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showView$0(MediaPlayer mediaPlayer) {
        mediaPlayer.setVolume(0.0f, 0.0f);
        ((ki6) ((BaseBluetoothFragment) this).binding).N.setVisibility(8);
        ((ki6) ((BaseBluetoothFragment) this).binding).Q.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showView$1(MediaPlayer mediaPlayer) {
        ((ki6) ((BaseBluetoothFragment) this).binding).N.setVisibility(0);
    }

    public static GuideCommonFragment newInstance(fvf tabNameMode) {
        GuideCommonFragment guideCommonFragment = new GuideCommonFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(ARG_TAB_NAME_MODE, tabNameMode);
        guideCommonFragment.setArguments(bundle);
        return guideCommonFragment;
    }

    private void showView(NewGuidBean newGuidBean, fvf tabNameMode) {
        String string;
        List<TransLanguageData> languageData;
        String video = newGuidBean.getVideo();
        if (video != null && !video.isEmpty()) {
            int identifier = getResources().getIdentifier(video, "raw", getActivity().getPackageName());
            if (identifier != 0) {
                ((ki6) ((BaseBluetoothFragment) this).binding).X.setVisibility(0);
                ((ki6) ((BaseBluetoothFragment) this).binding).Q.setVideoURI(Uri.parse("android.resource://" + getActivity().getPackageName() + rc4.b + identifier));
                ((ki6) ((BaseBluetoothFragment) this).binding).Q.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: o07
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer) {
                        this.a.lambda$showView$0(mediaPlayer);
                    }
                });
                ((ki6) ((BaseBluetoothFragment) this).binding).Q.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: p07
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        this.a.lambda$showView$1(mediaPlayer);
                    }
                });
                ((ki6) ((BaseBluetoothFragment) this).binding).X.setOnClickListener(new a());
            } else {
                Log.e("CommonFragment", "Resource not found for video: " + video);
            }
        }
        newGuidBean.getImage();
        String text = newGuidBean.getText();
        if (!TextUtils.isEmpty(text)) {
            int identifier2 = getResources().getIdentifier(text, svg.b.e, requireContext().getPackageName());
            if (identifier2 != 0) {
                ((ki6) ((BaseBluetoothFragment) this).binding).d.setText(identifier2);
            } else {
                Log.e("CommonFragment", "Resource not found for text: " + text);
            }
        }
        String method = newGuidBean.getMethod();
        if (!TextUtils.isEmpty(method)) {
            int identifier3 = getResources().getIdentifier(method, svg.b.e, requireContext().getPackageName());
            if (identifier3 != 0) {
                if (newGuidBean.isAiTip() || newGuidBean.isVoiceNoteTip()) {
                    List<TransLanguageData> languageChatGptData = AiLangUtil.parseLanguageChatGptData(getContext());
                    string = languageChatGptData != null ? getString(identifier3, String.valueOf(languageChatGptData.size())) : getString(identifier3);
                } else {
                    string = (!newGuidBean.isTransTip() || (languageData = AiLangUtil.parseLanguageData(getContext())) == null) ? getString(identifier3) : getString(identifier3, String.valueOf(languageData.size()));
                }
                ((ki6) ((BaseBluetoothFragment) this).binding).F.setText(string);
            } else {
                Log.e("CommonFragment", "Resource not found for text: " + method);
            }
        }
        String jump = newGuidBean.getJump();
        if (!TextUtils.isEmpty(jump)) {
            int identifier4 = getResources().getIdentifier(jump, svg.b.e, requireContext().getPackageName());
            if (identifier4 != 0) {
                ((ki6) ((BaseBluetoothFragment) this).binding).e.setText(getString(identifier4));
            } else {
                Log.e("CommonFragment", "Resource not found for text: " + method);
            }
        }
        ((ki6) ((BaseBluetoothFragment) this).binding).f.setOnClickListener(new b(tabNameMode));
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, defpackage.us0
    public void addNetDisposable(p84 disposable) {
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, defpackage.us0
    public String getPageName() {
        return "guide";
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        fvf fvfVar = this.tabNameMode;
        if (fvfVar != null) {
            int id = fvfVar.getId();
            setOnBluetoothSettingsListener(this);
            NewGuidBean newGuidBeanById = getNewGuidBeanById(id);
            if (newGuidBeanById != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("newGuidBean =");
                sb.append(newGuidBeanById.getDescription());
                showView(newGuidBeanById, this.tabNameMode);
            }
        }
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void onBondFail() {
        this.isConnectBt = false;
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void onBondSuccess(BluetoothDevice device) {
        this.isConnectBt = true;
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void onConnectA2dpFail() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.tabNameMode = (fvf) getArguments().getSerializable(ARG_TAB_NAME_MODE);
        }
        rva rvaVar = new rva(this);
        this.mPresenter = rvaVar;
        rvaVar.requestData();
    }

    @Override // n07.a
    public void onGetRecListSuccess(List<NewGuidBean> list, boolean hasMore, boolean isCache, boolean isRefresh) {
        this.listData.addAll(list);
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter != null && defaultAdapter.isEnabled() && PermissionUtil.isHasScanPermission(getActivity()) && PermissionUtil.isHasConnectPermission(getActivity())) {
            searBoundDevice();
        }
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment.f
    public void searBoundDeviceSuccess(List<BluetoothDevice> device) {
        this.isConnectBt = true;
    }

    @Override // com.eyevue.glassapp.base.BaseBluetoothFragment, com.watchfun.base.BaseFragment
    public ki6 provideViewBinding(ViewGroup container) {
        return ki6.inflate(getLayoutInflater(), container, false);
    }
}
