package sg.bigo.ads.p447ad.p448a;

import java.text.SimpleDateFormat;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: sg.bigo.ads.ad.a.f */
/* loaded from: classes4.dex */
public final class C8939f {
    /* renamed from: a */
    private static int m29537a(String str, int i2) {
        if (i2 <= 0) {
            return 0;
        }
        return Math.abs((str + new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(System.currentTimeMillis() / 86400000))).hashCode()) % i2;
    }

    /* renamed from: a */
    public static String m29538a(String str) {
        return (m29537a(str, 100) + 1) + "M+";
    }

    /* renamed from: b */
    public static String m29539b(String str) {
        return (m29537a(str, IMediaPlayer.MEDIA_INFO_UNSUPPORTED_SUBTITLE) + 100) + "K";
    }

    /* renamed from: c */
    public static String m29540c(String str) {
        return "4." + (m29537a(str, 7) + 3);
    }
}
