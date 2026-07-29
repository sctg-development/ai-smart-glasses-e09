package com.eyevue.glassapp.view.photo;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.view.photo.FullScreenVideoActivity;
import com.watchfun.voicenotes.CommonWebViewActivity;

/* JADX INFO: loaded from: classes4.dex */
public class FullScreenVideoActivity extends AppCompatActivity {
    public VideoView a;
    public MediaController b;
    public TextView c;
    public ImageView d;
    public Uri e;
    public String f;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$1(View view, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            this.b.hide();
            finish();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$2(MediaPlayer mediaPlayer) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreate$3(MediaPlayer mediaPlayer, int i, int i2) {
        Toast.makeText(this, "播放出错", 0).show();
        finish();
        return true;
    }

    private void pauseVideo() {
        if (this.a.isPlaying()) {
            this.a.pause();
        }
    }

    private void resumeVideo() {
        if (this.a.isPlaying()) {
            return;
        }
        this.a.start();
    }

    private void stopVideo() {
        this.a.stopPlayback();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_screen_video);
        this.a = (VideoView) findViewById(R.id.videoView);
        this.c = (TextView) findViewById(R.id.titleTextView);
        this.d = (ImageView) findViewById(R.id.backButton);
        this.e = (Uri) getIntent().getParcelableExtra("mediaUri");
        String stringExtra = getIntent().getStringExtra(CommonWebViewActivity.N);
        this.f = stringExtra;
        if (stringExtra == null || stringExtra.isEmpty()) {
            Uri uri = this.e;
            if (uri != null) {
                this.c.setText(uri.getLastPathSegment());
            }
        } else {
            this.c.setText(this.f);
        }
        this.d.setOnClickListener(new View.OnClickListener() { // from class: rl6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreate$0(view);
            }
        });
        Uri uri2 = this.e;
        if (uri2 == null) {
            Toast.makeText(this, "无法获取视频", 0).show();
            finish();
            return;
        }
        this.a.setVideoURI(uri2);
        MediaController mediaController = new MediaController(this);
        this.b = mediaController;
        mediaController.setAnchorView(this.a);
        if (Build.VERSION.SDK_INT >= 28) {
            this.b.addOnUnhandledKeyEventListener(new View.OnUnhandledKeyEventListener() { // from class: sl6
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
                    return this.a.lambda$onCreate$1(view, keyEvent);
                }
            });
        }
        this.a.setMediaController(this.b);
        this.a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: tl6
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                FullScreenVideoActivity.lambda$onCreate$2(mediaPlayer);
            }
        });
        this.a.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: ul6
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return this.a.lambda$onCreate$3(mediaPlayer, i, i2);
            }
        });
        this.a.start();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopVideo();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        pauseVideo();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        resumeVideo();
    }
}
