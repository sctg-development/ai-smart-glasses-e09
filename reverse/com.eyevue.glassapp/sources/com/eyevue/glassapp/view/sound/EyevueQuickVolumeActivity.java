package com.eyevue.glassapp.view.sound;

import android.widget.SeekBar;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.watchfun.base.BaseActivity;
import defpackage.qa;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueQuickVolumeActivity extends BaseActivity<qa> {

    public class a implements ModBleResponse.OnVolumeListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVolume$0(int i, int i2, int i3) {
            if (((BaseActivity) EyevueQuickVolumeActivity.this).binding == null) {
                return;
            }
            ((qa) ((BaseActivity) EyevueQuickVolumeActivity.this).binding).m.setProgress(i);
            ((qa) ((BaseActivity) EyevueQuickVolumeActivity.this).binding).f.setProgress(i2);
            ((qa) ((BaseActivity) EyevueQuickVolumeActivity.this).binding).e.setProgress(i3);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnVolumeListener
        public void onVolume(final int systemVolume, final int mediaVolume, final int callVolume) {
            EyevueQuickVolumeActivity.this.runOnUiThread(new Runnable() { // from class: ec5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onVolume$0(systemVolume, mediaVolume, callVolume);
                }
            });
        }
    }

    public class b implements SeekBar.OnSeekBarChangeListener {
        public b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            ModUtils.sendViaBle().setVolume(Command.Param.SOUND_SYSTEM, seekBar.getProgress());
        }
    }

    public class c implements SeekBar.OnSeekBarChangeListener {
        public c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            ModUtils.sendViaBle().setVolume(Command.Param.SOUND_MEDIA, seekBar.getProgress());
        }
    }

    public class d implements SeekBar.OnSeekBarChangeListener {
        public d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            ModUtils.sendViaBle().setVolume(Command.Param.SOUND_CALL, seekBar.getProgress());
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public qa getViewBinding() {
        return qa.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        ((qa) this.binding).C.setTitle(getString(R.string.string_main_sound));
        ModUtils.sendViaBle().getVolume();
        ModUtils.modBleResponse().setOnVolumeListener(new a());
        ((qa) this.binding).m.setOnSeekBarChangeListener(new b());
        ((qa) this.binding).f.setOnSeekBarChangeListener(new c());
        ((qa) this.binding).e.setOnSeekBarChangeListener(new d());
    }
}
