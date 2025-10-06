package com.bytedance.sdk.openadsdk.api.banner;

import com.amazon.device.ads.DtbConstants;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes2.dex */
public final class PAGBannerSize {

    /* renamed from: a */
    private final int f9241a;

    /* renamed from: b */
    private final int f9242b;
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(DtbConstants.DEFAULT_PLAYER_WIDTH, 50);
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(IjkMediaCodecInfo.RANK_SECURE, 250);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);

    public PAGBannerSize(int i2, int i3) {
        this.f9241a = i2;
        this.f9242b = i3;
    }

    public int getWidth() {
        return this.f9241a;
    }

    public int getHeight() {
        return this.f9242b;
    }
}
