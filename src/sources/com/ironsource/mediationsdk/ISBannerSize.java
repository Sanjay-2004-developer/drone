package com.ironsource.mediationsdk;

import com.amazon.device.ads.DtbConstants;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes3.dex */
public class ISBannerSize {

    /* renamed from: a */
    private final int f15011a;

    /* renamed from: b */
    private final int f15012b;

    /* renamed from: c */
    private final String f15013c;

    /* renamed from: d */
    private boolean f15014d;
    public static final ISBannerSize BANNER = C7119t.m22385a(C7119t.f16571a, DtbConstants.DEFAULT_PLAYER_WIDTH, 50);
    public static final ISBannerSize LARGE = C7119t.m22385a(C7119t.f16572b, DtbConstants.DEFAULT_PLAYER_WIDTH, 90);
    public static final ISBannerSize RECTANGLE = C7119t.m22385a(C7119t.f16573c, IjkMediaCodecInfo.RANK_SECURE, 250);

    /* renamed from: e */
    protected static final ISBannerSize f15010e = C7119t.m22384a();
    public static final ISBannerSize SMART = C7119t.m22385a(C7119t.f16575e, 0, 0);

    public ISBannerSize(int i2, int i3) {
        this(C7119t.f16576f, i2, i3);
    }

    public ISBannerSize(String str, int i2, int i3) {
        this.f15013c = str;
        this.f15011a = i2;
        this.f15012b = i3;
    }

    public String getDescription() {
        return this.f15013c;
    }

    public int getHeight() {
        return this.f15012b;
    }

    public int getWidth() {
        return this.f15011a;
    }

    public boolean isAdaptive() {
        return this.f15014d;
    }

    public boolean isSmart() {
        return this.f15013c.equals(C7119t.f16575e);
    }

    public void setAdaptive(boolean z) {
        this.f15014d = z;
    }
}
