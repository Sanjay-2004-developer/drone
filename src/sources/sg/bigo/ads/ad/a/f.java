package sg.bigo.ads.ad.a;

import java.text.SimpleDateFormat;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* loaded from: classes4.dex */
public final class f {
    private static int a(String str, int i2) {
        if (i2 <= 0) {
            return 0;
        }
        return Math.abs((str + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis() / 86400000))).hashCode()) % i2;
    }

    public static String a(String str) {
        return (a(str, 100) + 1) + "M+";
    }

    public static String b(String str) {
        return (a(str, IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE) + 100) + "K";
    }

    public static String c(String str) {
        return "4." + (a(str, 7) + 3);
    }
}
