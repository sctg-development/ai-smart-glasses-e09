package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class v85 {
    public static final String a = "quit";
    public static final String b = "next";
    public static final String c = "next_song";
    public static final String d = "previous";
    public static final String e = "previous_song";
    public static final String f = "play";
    public static final String g = "play_music";
    public static final String h = "resume_play";
    public static final String i = "start_over";
    public static final String j = "stop";
    public static final String k = "stop_music";
    public static final String l = "stop_play";
    public static final String m = "take_photo";
    public static final String n = "video_recording";
    public static final String o = "stop_video_record";
    public static final String p = "audio_recording";
    public static final String q = "quit_audio_recording";
    public static final String r = "increase_volume_default";
    public static final String s = "increase_volume";
    public static final String t = "decrease_volume_default";
    public static final String u = "decrease_volume";
    public static final String v = "answer_call";
    public static final String w = "quit_call";
    public static final String x = "make_clock";
    public static final String y = "make_itinerary";

    public static boolean isPlayCommand(String command) {
        if (TextUtils.isEmpty(command)) {
            return false;
        }
        command.hashCode();
        switch (command) {
            case "start_over":
            case "previous":
            case "stop_music":
            case "answer_call":
            case "previous_song":
            case "resume_play":
            case "next":
            case "play":
            case "stop":
            case "next_song":
            case "stop_play":
            case "quit_call":
            case "play_music":
                return true;
            default:
                return false;
        }
    }
}
