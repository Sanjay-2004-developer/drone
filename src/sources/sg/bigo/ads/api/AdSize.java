package sg.bigo.ads.api;

import com.amazon.device.ads.DtbConstants;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes4.dex */
public final class AdSize {

    /* renamed from: a */
    private final int f26015a;

    /* renamed from: b */
    private final int f26016b;

    /* renamed from: c */
    private final String f26017c;
    public static final AdSize BANNER = new AdSize(DtbConstants.DEFAULT_PLAYER_WIDTH, 50, "320x50");
    public static final AdSize LARGE_BANNER = new AdSize(DtbConstants.DEFAULT_PLAYER_WIDTH, 100, "320x100");
    public static final AdSize MEDIUM_RECTANGLE = new AdSize(IjkMediaCodecInfo.RANK_SECURE, 250, "300x250");
    public static final AdSize LARGE_RECTANGLE = new AdSize(336, 280, "336x280");

    private AdSize(int i2, int i3, String str) {
        this.f26015a = i2;
        this.f26016b = i3;
        this.f26017c = str;
    }

    public final int getHeight() {
        return this.f26016b;
    }

    public final int getWidth() {
        return this.f26015a;
    }
}
