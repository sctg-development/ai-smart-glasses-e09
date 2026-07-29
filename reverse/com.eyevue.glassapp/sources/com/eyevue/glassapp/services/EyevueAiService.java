package com.eyevue.glassapp.services;

import android.app.AlarmManager;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.f;
import com.blankj.utilcode.util.h;
import com.blankj.utilcode.util.k;
import com.book.studio.opus.OpusBridge;
import com.eyevue.common.R;
import com.eyevue.common.bean.ai.AiCommandBean;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.database.aichat.AiChatMessage;
import com.eyevue.glassapp.database.aichat.AiChatMessageDao;
import com.eyevue.glassapp.database.aichat.AiChatMessageDatabase;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.eyevue.glassapp.services.EyevueAiService;
import com.eyevue.glassapp.utils.photo.ImageUtils;
import com.watchfun.base.BaseApplication;
import defpackage.b24;
import defpackage.e0b;
import defpackage.ela;
import defpackage.f00;
import defpackage.gm;
import defpackage.iv6;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nof;
import defpackage.nrf;
import defpackage.pi5;
import defpackage.r59;
import defpackage.uk;
import defpackage.ul1;
import defpackage.wdg;
import defpackage.xl1;
import defpackage.y6c;
import defpackage.yi5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueAiService extends Service {
    public ul1 C;
    public boolean F;
    public AiChatMessageDao b;
    public long d;
    public String e;
    public String f;
    public String m;
    public final String a = "EyevueAiService";
    public final short[] c = new short[1920];
    public final nof<b24> H = new nof() { // from class: j95
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$1((b24) obj);
        }
    };
    public final AiWebSocketManager.AsrDataListener L = new c();

    public class a implements ModBleResponse.OnPcmDataListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onPcmStart$0() {
            uk ukVar = new uk();
            ukVar.b = ela.e;
            e0b.defaultCenter().publish(ukVar);
            AiWebSocketManager.getInstance().startAiAsr(false);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnPcmDataListener
        public void onAiCancel() {
            AiWebSocketManager.getInstance().stopAi();
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnPcmDataListener
        public void onPcmCancel() {
            r59.e("EyevueAiService", "设备端已处理，ai不处理pcm");
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_timeout);
            AiWebSocketManager.getInstance().stopAi();
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnPcmDataListener
        public void onPcmData(byte[] data) {
            if (AiWebSocketManager.getInstance().isCanUseAi()) {
                EyevueAiService.this.processAudioData(data);
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnPcmDataListener
        public void onPcmEnd() {
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnPcmDataListener
        public void onPcmStart() {
            if (AiWebSocketManager.getInstance() != null && AiWebSocketManager.getInstance().isClose()) {
                r59.e("EyevueAiService", "socket为空，尝试重新启动");
                ModUtils.sendViaBle().stopVoiceRecognition();
                AiWebSocketManager.getInstance().stopAi();
                AiWebSocketManager.getInstance().startSocket(EyevueAiService.this, f00.W, f00.X);
            }
            if (!AiWebSocketManager.getInstance().isCanUseAi()) {
                f.e("EyevueAiService", "ai不可用时，完全停止");
                AiWebSocketManager.getInstance().stopAi();
            } else {
                if (!AiWebSocketManager.getInstance().isAsring()) {
                    AiWebSocketManager.getInstance().startAiAsr(false);
                    return;
                }
                f.e("EyevueAiService", "ai过程中唤醒对话，重置ai对话，先停止再重新开始识别");
                AiWebSocketManager.getInstance().stopAiNoStopSdk();
                k.runOnUiThreadDelayed(new Runnable() { // from class: k95
                    @Override // java.lang.Runnable
                    public final void run() {
                        EyevueAiService.a.lambda$onPcmStart$0();
                    }
                }, 300L);
            }
        }
    }

    public class b implements ModBleResponse.OnDevicePhotoRecognitionListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onDevicePhotoRecognition$0() {
            AiWebSocketManager.getInstance().startAiAsr(true);
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnDevicePhotoRecognitionListener
        public void onDevicePhotoRecognition() {
            if (iv6.i) {
                return;
            }
            EyevueAiService.this.F = true;
            if (AiWebSocketManager.getInstance().isAsring()) {
                f.e("EyevueAiService", "ai过程中拍照识图，重置ai对话，先停止再重新开始识别");
                AiWebSocketManager.getInstance().stopAiNoStopSdk();
            }
            k.runOnUiThreadDelayed(new Runnable() { // from class: l95
                @Override // java.lang.Runnable
                public final void run() {
                    EyevueAiService.b.lambda$onDevicePhotoRecognition$0();
                }
            }, 500L);
            ModUtils.sendViaBle().takePhoto(Command.Param.TAKE_PHOTO_HIGH_QUALITY);
        }
    }

    public class c extends AiWebSocketManager.AsrDataListener {
        public c() {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.AsrDataListener, com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onAiMessage(String msg, String voicePath, String startTimeId, boolean isFinal) {
            super.onAiMessage(msg, voicePath, startTimeId, isFinal);
            uk ukVar = new uk();
            ukVar.b = 2001;
            ukVar.c = msg;
            ukVar.a = isFinal;
            ukVar.d = voicePath;
            e0b.defaultCenter().publish(ukVar);
            if (isFinal) {
                AiChatMessage aiChatMessage = new AiChatMessage();
                aiChatMessage.setMessageTime(System.currentTimeMillis());
                aiChatMessage.setMsgId(System.currentTimeMillis() + "");
                aiChatMessage.setMsgType(2001);
                aiChatMessage.setContent(msg);
                aiChatMessage.setVoicePath(voicePath);
                EyevueAiService.this.b.insert(aiChatMessage);
            }
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.AsrDataListener, com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onCommand(String cmd, List<AiCommandBean.QueryDescDTO> queryDesc) {
            super.onCommand(cmd, queryDesc);
            cmd.hashCode();
            switch (cmd) {
                case "decrease_volume_default":
                case "decrease_volume":
                    ModUtils.sendViaBle().controlVolume(Command.Param.VOLUME_DOWN);
                    break;
                case "start_over":
                case "resume_play":
                case "play":
                case "play_music":
                    ModUtils.sendViaBle().controlMusic(Command.Param.CONTROL_MUSIC_PLAY);
                    break;
                case "increase_volume_default":
                case "increase_volume":
                    ModUtils.sendViaBle().controlVolume(Command.Param.VOLUME_UP);
                    break;
                case "previous":
                case "previous_song":
                    ModUtils.sendViaBle().switchMusic(Command.Param.SWITCH_MUSIC_PREV);
                    break;
                case "video_recording":
                    if (!iv6.i) {
                        ModUtils.sendViaBle().startRecord();
                        break;
                    } else {
                        AiWebSocketManager.getInstance().stopAi();
                        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_timeout);
                        break;
                    }
                    break;
                case "stop_video_record":
                    ModUtils.sendViaBle().stopRecord();
                    break;
                case "stop_music":
                case "stop":
                case "stop_play":
                    ModUtils.sendViaBle().controlMusic(Command.Param.CONTROL_MUSIC_PAUSE);
                    break;
                case "take_photo":
                    if (!iv6.i) {
                        ModUtils.sendViaBle().takePhoto(Command.Param.TAKE_PHOTO_THUMBNAIL);
                        break;
                    } else {
                        AiWebSocketManager.getInstance().stopAi();
                        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_timeout);
                        break;
                    }
                    break;
                case "answer_call":
                    ModUtils.sendViaBle().controlCall(Command.Param.CONTROL_CALL_ANSWER);
                    break;
                case "next":
                case "next_song":
                    ModUtils.sendViaBle().switchMusic(Command.Param.SWITCH_MUSIC_NEXT);
                    break;
                case "quit":
                    AiWebSocketManager.getInstance().stopAiNoStopAudio();
                    uk ukVar = new uk();
                    ukVar.b = ela.d;
                    e0b.defaultCenter().publish(ukVar);
                    break;
                case "audio_recording":
                    if (!iv6.i) {
                        ModUtils.sendViaBle().controlRecordAudio(Command.Param.RECORD_AUDIO_START);
                        break;
                    } else {
                        AiWebSocketManager.getInstance().stopAi();
                        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_timeout);
                        break;
                    }
                    break;
                case "make_clock":
                    if (!h.isGranted(y6c.M) || !h.isGranted(y6c.N)) {
                        EyevueAiService.this.showPermissionDialog(queryDesc, cmd);
                        r59.e("EyevueAiService", "没有日历权限");
                        break;
                    } else {
                        EyevueAiService.this.setAlarm(queryDesc);
                        break;
                    }
                    break;
                case "quit_audio_recording":
                    ModUtils.sendViaBle().controlRecordAudio(Command.Param.RECORD_AUDIO_END);
                    break;
                case "quit_call":
                    ModUtils.sendViaBle().controlCall(Command.Param.CONTROL_CALL_HANGUP);
                    break;
                case "make_itinerary":
                    if (!h.isGranted(y6c.M) || !h.isGranted(y6c.N)) {
                        EyevueAiService.this.showPermissionDialog(queryDesc, cmd);
                        r59.e("EyevueAiService", "没有日历权限");
                        break;
                    } else {
                        EyevueAiService.this.setAlarm(queryDesc);
                        break;
                    }
                    break;
            }
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.AsrDataListener, com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onPhotoIdentify(String query) {
            super.onPhotoIdentify(query);
            EyevueAiService.this.f = query;
            r59.e("EyevueAiService", "收到去拍照图片消息:::" + query);
            if (!iv6.i) {
                ModUtils.sendViaBle().takePhoto(Command.Param.TAKE_PHOTO_HIGH_QUALITY);
            } else {
                AiWebSocketManager.getInstance().stopAi();
                com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_timeout);
            }
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.AsrDataListener, com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onUserMessage(String msg, String startTimeId, boolean isFinal) {
            super.onUserMessage(msg, startTimeId, isFinal);
            uk ukVar = new uk();
            ukVar.b = 1001;
            ukVar.c = msg;
            ukVar.a = isFinal;
            e0b.defaultCenter().publish(ukVar);
            if (isFinal) {
                AiChatMessage aiChatMessage = new AiChatMessage();
                aiChatMessage.setMessageTime(System.currentTimeMillis());
                aiChatMessage.setMsgType(1001);
                aiChatMessage.setContent(msg);
                EyevueAiService.this.b.insert(aiChatMessage);
            }
        }
    }

    public class d implements ul1.a {
        public d() {
        }

        @Override // ul1.a
        public void onOk() {
        }
    }

    public class e implements h.b {
        public final /* synthetic */ List a;

        public e(final List val$queryDesc) {
            this.a = val$queryDesc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGranted$0(List list) {
            f.e("EyevueAiService", "尝试再次设置闹钟:::" + list.size());
            EyevueAiService.this.setAlarm(list);
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onDenied(@kya List<String> deniedForever, @kya List<String> denied) {
            f.e("EyevueAiService", "日历权限请求失败！！！2222222！！！！");
            wdg.showToastShort(EyevueAiService.this.getString(R.string.eyevue_permission_system_set));
            if (EyevueAiService.this.C == null || !EyevueAiService.this.C.isShowing()) {
                return;
            }
            EyevueAiService.this.C.dismiss();
        }

        @Override // com.blankj.utilcode.util.h.b
        public void onGranted(@kya List<String> granted) {
            f.e("EyevueAiService", "日历权限请求成功！！！！");
            AlarmManager alarmManager = (AlarmManager) EyevueAiService.this.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (alarmManager != null && Build.VERSION.SDK_INT >= 31 && !alarmManager.canScheduleExactAlarms()) {
                Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                intent.setData(Uri.parse("package:" + EyevueAiService.this.getPackageName()));
                if (com.blankj.utilcode.util.a.getTopActivity() != null) {
                    com.blankj.utilcode.util.a.getTopActivity().startActivity(intent);
                    final List list = this.a;
                    k.runOnUiThreadDelayed(new Runnable() { // from class: m95
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onGranted$0(list);
                        }
                    }, 8000L);
                    return;
                }
            }
            EyevueAiService.this.setAlarm(this.a);
            if (EyevueAiService.this.C == null || !EyevueAiService.this.C.isShowing()) {
                return;
            }
            EyevueAiService.this.C.dismiss();
        }
    }

    @nrf({"CheckResult"})
    private void initListener() {
        ModUtils.modBleResponse().setOnPcmDataListener(new a());
        ModUtils.modBleResponse().setOnAiPhotoListener(new ModBleResponse.OnAiPhotoListener() { // from class: i95
            @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnAiPhotoListener
            public final void onAiPhoto(byte[] bArr) {
                this.a.lambda$initListener$0(bArr);
            }
        });
        ModUtils.modBleResponse().setOnDevicePhotoRecognitionListener(new b());
        AiWebSocketManager.getInstance().setAsrDataListener(this.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(byte[] bArr) {
        f.e("EyevueAiService", "收到图片数据:::" + bArr.length + "   ai功能是否可用:" + AiWebSocketManager.getInstance().isCanUseAi());
        if (AiWebSocketManager.getInstance().isCanUseAi()) {
            this.e = ImageUtils.saveImage(this, bArr, "AiChat_" + System.currentTimeMillis() + pi5.c0);
            uk ukVar = new uk();
            ukVar.b = 1002;
            ukVar.e = this.e;
            e0b.defaultCenter().publish(ukVar);
            String strEncodeImageToBase64 = ImageUtils.encodeImageToBase64(bArr);
            this.m = strEncodeImageToBase64;
            if (TextUtils.isEmpty(strEncodeImageToBase64)) {
                return;
            }
            if (this.F) {
                AiWebSocketManager.getInstance().sendPhotoMsg("", this.m, true);
            } else {
                AiWebSocketManager.getInstance().sendPhotoMsg(this.f, this.m, false);
            }
            if (TextUtils.isEmpty(this.e)) {
                return;
            }
            AiChatMessage aiChatMessage = new AiChatMessage();
            aiChatMessage.setMessageTime(System.currentTimeMillis());
            aiChatMessage.setMsgType(1002);
            aiChatMessage.setImagePath(this.e);
            this.b.insert(aiChatMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(b24 b24Var) {
        initListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAlarm$2(List list) {
        f.e("EyevueAiService", "尝试再次设置闹钟:::" + list.size());
        setAlarm(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPermissionDialog$3(List list) {
        ul1 ul1Var = this.C;
        if (ul1Var != null) {
            ul1Var.dismiss();
            this.C = null;
        }
        ul1 ul1Var2 = new ul1(com.blankj.utilcode.util.a.getTopActivity(), new d());
        this.C = ul1Var2;
        if (ul1Var2.isShowing()) {
            return;
        }
        this.C.show();
        h.permission(y6c.M, y6c.N).callback(new e(list)).request();
    }

    public static String saveByteToPCMFile(byte[] bytes, String mp3Filepath, boolean isAppend) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File fileByPath = yi5.getFileByPath(mp3Filepath);
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileByPath, isAppend);
                try {
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    String absolutePath = fileByPath.getAbsolutePath();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return absolutePath;
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return "";
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlarm(final List<AiCommandBean.QueryDescDTO> queryDesc) {
        if (queryDesc == null || queryDesc.isEmpty()) {
            return;
        }
        AlarmManager alarmManager = (AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (alarmManager != null && Build.VERSION.SDK_INT >= 31 && !alarmManager.canScheduleExactAlarms()) {
            Intent intent = new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
            intent.setData(Uri.parse("package:" + getPackageName()));
            if (com.blankj.utilcode.util.a.getTopActivity() != null) {
                com.blankj.utilcode.util.a.getTopActivity().startActivity(intent);
                k.runOnUiThreadDelayed(new Runnable() { // from class: g95
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$setAlarm$2(queryDesc);
                    }
                }, 8000L);
                return;
            }
        }
        for (AiCommandBean.QueryDescDTO queryDescDTO : queryDesc) {
            String content = queryDescDTO.getContent();
            String time = queryDescDTO.getTime();
            long jConvertToTimestamp = xl1.convertToTimestamp(time);
            r59.e("EyevueAiService", "闹钟意图:" + content + "   时间:" + time + "   时间戳:" + jConvertToTimestamp);
            gm.setAlarm(this, -1, 0L, jConvertToTimestamp, 0, content, true, 0L, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPermissionDialog(final List<AiCommandBean.QueryDescDTO> queryDesc, String cmd) {
        k.runOnUiThread(new Runnable() { // from class: h95
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showPermissionDialog$3(queryDesc);
            }
        });
    }

    public String getOutputPath() {
        File file = new File(BaseApplication.getInstance().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/tts");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    @Override // android.app.Service
    @l1b
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.b = AiChatMessageDatabase.getDatabase(this).messageDao();
        this.d = OpusBridge.createDecoder(16000, 1);
        AiWebSocketManager.getInstance().startSocket(this, f00.W, f00.X);
        e0b.defaultCenter().subscriber(b24.class, this.H);
        initListener();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(b24.class, this.H);
        AiWebSocketManager.getInstance().unRegisterAsrDataListener();
        AiWebSocketManager.getInstance().release();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 1;
    }

    public void processAudioData(byte[] newData) {
        int i = 0;
        while (true) {
            int i2 = i + 40;
            if (i2 > newData.length) {
                return;
            }
            int iDecode = OpusBridge.decode(this.d, Arrays.copyOfRange(newData, i, i2), this.c);
            if (iDecode > 0) {
                AiWebSocketManager.getInstance().send(shortsToBytesWithByteBuffer(Arrays.copyOf(this.c, iDecode), ByteOrder.LITTLE_ENDIAN));
            }
            i = i2;
        }
    }

    public byte[] shortsToBytesWithByteBuffer(short[] shortArray, ByteOrder byteOrder) {
        if (shortArray == null) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(shortArray.length * 2);
        byteBufferAllocate.order(byteOrder);
        for (short s : shortArray) {
            byteBufferAllocate.putShort(s);
        }
        return byteBufferAllocate.array();
    }
}
