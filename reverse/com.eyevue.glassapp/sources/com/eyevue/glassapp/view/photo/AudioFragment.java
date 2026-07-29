package com.eyevue.glassapp.view.photo;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.media3.exoplayer.ExoPlayer;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import com.eyevue.glassapp.utils.photo.PermissionUtils;
import defpackage.br3;
import defpackage.btd;
import defpackage.dm6;
import defpackage.f4h;
import defpackage.h1a;
import defpackage.ii6;
import defpackage.kd3;
import defpackage.q8a;
import defpackage.qp3;
import defpackage.tpb;
import defpackage.ts3;
import defpackage.u1h;
import defpackage.yhc;

/* JADX INFO: loaded from: classes4.dex */
public class AudioFragment extends BaseMediaFragment<ii6> {
    public btd F;
    public boolean L;
    public ExoPlayer M;
    public q8a N;
    public ImageView Q;
    public ImageView X;
    public kd3 Y;
    public final String C = "AudioFragment";
    public boolean H = false;

    public class a implements yhc.g {
        public a() {
        }

        @Override // yhc.g
        public void onIsPlayingChanged(boolean playing) {
            super.onIsPlayingChanged(playing);
            f.e("AudioFragment", "isPlaying: " + playing);
            if (!playing) {
                AudioFragment.this.H = false;
                AudioFragment.this.Q.setImageResource(R.drawable.ic_control_play);
                if (AudioFragment.this.F != null) {
                    AudioFragment.this.F.reset();
                    return;
                }
                return;
            }
            AudioFragment.this.L = false;
            AudioFragment.this.H = true;
            AudioFragment.this.Q.setImageResource(R.drawable.ic_control_pause);
            if (AudioFragment.this.F != null) {
                AudioFragment.this.F.start();
            }
        }

        @Override // yhc.g
        public void onPlaybackStateChanged(int playbackState) {
            super.onPlaybackStateChanged(playbackState);
            f.e("AudioFragment", "playbackState: " + playbackState);
            if (playbackState != 4) {
                return;
            }
            AudioFragment.this.L = true;
            AudioFragment.this.H = false;
            AudioFragment.this.Q.setImageResource(R.drawable.ic_control_play);
            if (AudioFragment.this.F != null) {
                AudioFragment.this.F.reset();
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ u1h lambda$onClick$0() {
            AudioFragment.this.e();
            return u1h.a;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (AudioFragment.this.Y != null) {
                AudioFragment.this.Y.dismiss();
            }
            AudioFragment.this.Y = new kd3.a(AudioFragment.this.requireActivity()).setDialogTitle(AudioFragment.this.getString(R.string.tips)).setDialogContent(AudioFragment.this.getString(R.string.confirm_delete)).setDialogLeftButton(AudioFragment.this.getString(R.string.cancel), null).setDialogRightButton(AudioFragment.this.getString(R.string.string_delete), new dm6() { // from class: hd0
                @Override // defpackage.dm6
                public final Object invoke() {
                    return this.a.lambda$onClick$0();
                }
            }).create();
            AudioFragment.this.Y.show();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (PermissionUtils.checkStoragePermission(AudioFragment.this.getContext())) {
                AudioFragment.this.g();
            } else {
                PermissionUtils.requestStoragePermission(AudioFragment.this.getActivity());
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            AudioFragment audioFragment = AudioFragment.this;
            audioFragment.H = !audioFragment.H;
            AudioFragment.this.Q.setImageResource(AudioFragment.this.H ? R.drawable.ic_control_pause : R.drawable.ic_control_play);
            if (AudioFragment.this.H) {
                if (AudioFragment.this.M.getCurrentPosition() == 1) {
                    AudioFragment.this.M.seekTo(100L);
                }
                AudioFragment.this.F.start();
            } else {
                AudioFragment.this.F.pause();
            }
            AudioFragment.this.M.setPlayWhenReady(AudioFragment.this.H);
            if (AudioFragment.this.L) {
                AudioFragment.this.L = false;
                AudioFragment.this.M.seekTo(0L);
                AudioFragment.this.M.setPlayWhenReady(true);
                AudioFragment.this.H = true;
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AudioFragment.this.requireActivity().finish();
        }
    }

    private void initMListener() {
        View viewFindViewById = ((ii6) this.binding).m.findViewById(com.eyevue.glassapp.R.id.layout_audio_control_view);
        this.Q = (ImageView) viewFindViewById.findViewById(com.eyevue.glassapp.R.id.btn_play_or_pause);
        this.X = (ImageView) viewFindViewById.findViewById(com.eyevue.glassapp.R.id.btn_delete);
        ((ImageView) viewFindViewById.findViewById(com.eyevue.glassapp.R.id.exo_rew)).setImageResource(R.drawable.ic_control_pre10s);
        ((ImageView) viewFindViewById.findViewById(com.eyevue.glassapp.R.id.exo_ffwd)).setImageResource(R.drawable.ic_control_next10s);
        this.X.setOnClickListener(new b());
        ((ii6) this.binding).d.setOnClickListener(new c());
        this.Q.setOnClickListener(new d());
        ((ii6) this.binding).c.setOnClickListener(new e());
    }

    public static AudioFragment newInstance(String fileName, int position) {
        Bundle bundle = new Bundle();
        bundle.putString("url", fileName);
        bundle.putInt(com.eyevue.glassapp.view.photo.a.r, position);
        AudioFragment audioFragment = new AudioFragment();
        audioFragment.setArguments(bundle);
        return audioFragment;
    }

    @tpb(markerClass = {f4h.class})
    private void preview(String previewUrl) {
        if (previewUrl.toLowerCase().contains("thumbnail")) {
            ((ii6) this.binding).b.setVisibility(0);
            ((ii6) this.binding).d.setVisibility(8);
        } else {
            ((ii6) this.binding).b.setVisibility(8);
            ((ii6) this.binding).d.setVisibility(0);
        }
        Uri uri = Uri.parse(previewUrl);
        this.c = uri;
        ((ii6) this.binding).F.setText(uri.getLastPathSegment());
        qp3 constantBitrateSeekingEnabled = new qp3().setConstantBitrateSeekingEnabled(true);
        new br3(requireContext(), constantBitrateSeekingEnabled);
        ExoPlayer exoPlayerBuild = new ExoPlayer.b(getContext()).setMediaSourceFactory(new br3(requireContext(), constantBitrateSeekingEnabled)).setRenderersFactory(new ts3(getContext()).setEnableDecoderFallback(true)).setSeekBackIncrementMs(10000L).setSeekForwardIncrementMs(10000L).build();
        this.M = exoPlayerBuild;
        ((ii6) this.binding).m.setPlayer(exoPlayerBuild);
        ((ii6) this.binding).m.setControllerHideOnTouch(false);
        this.M.setMediaItem(h1a.fromUri(this.c));
        this.M.prepare();
        this.M.addListener(new a());
        f.e("AudioFragment", "previewUrl: " + this.c.toString());
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void f(int progress) {
        super.f(progress);
        if (progress < 0 || progress >= 100) {
            ((ii6) this.binding).b.setVisibility(8);
            ((ii6) this.binding).d.setVisibility(0);
        } else {
            ((ii6) this.binding).b.setVisibility(0);
            ((ii6) this.binding).d.setVisibility(8);
        }
        ((ii6) this.binding).C.setCurrent(progress);
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        this.F = new btd(((ii6) this.binding).e, 3000L);
        initMListener();
        preview(this.b);
    }

    @Override // com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        btd btdVar = this.F;
        if (btdVar != null) {
            btdVar.release();
        }
        ExoPlayer exoPlayer = this.M;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
            this.M.stop();
            this.M.release();
            this.M = null;
        }
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment, com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ExoPlayer exoPlayer = this.M;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
            this.H = false;
            this.Q.setImageResource(R.drawable.ic_control_play);
        }
    }

    @Override // com.watchfun.base.BaseFragment
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public ii6 provideViewBinding(ViewGroup viewGroup) {
        return ii6.inflate(getLayoutInflater(), viewGroup, false);
    }

    @Override // com.eyevue.glassapp.view.photo.BaseMediaFragment
    public void updateMedia(String filePath) {
        super.updateMedia(filePath);
        preview(filePath);
    }
}
