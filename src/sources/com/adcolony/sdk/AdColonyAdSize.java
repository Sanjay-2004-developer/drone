package com.adcolony.sdk;

import com.amazon.device.ads.DtbConstants;
import org.objectweb.asm.Opcodes;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class AdColonyAdSize {

    /* renamed from: a */
    int f117a;

    /* renamed from: b */
    int f118b;
    public static final AdColonyAdSize MEDIUM_RECTANGLE = new AdColonyAdSize(IjkMediaCodecInfo.RANK_SECURE, 250);
    public static final AdColonyAdSize BANNER = new AdColonyAdSize(DtbConstants.DEFAULT_PLAYER_WIDTH, 50);
    public static final AdColonyAdSize LEADERBOARD = new AdColonyAdSize(728, 90);
    public static final AdColonyAdSize SKYSCRAPER = new AdColonyAdSize(Opcodes.IF_ICMPNE, 600);

    public AdColonyAdSize(int i2, int i3) {
        this.f117a = i2;
        this.f118b = i3;
    }

    public int getHeight() {
        return this.f118b;
    }

    public int getWidth() {
        return this.f117a;
    }
}
