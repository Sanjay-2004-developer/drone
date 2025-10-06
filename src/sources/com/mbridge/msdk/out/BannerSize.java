package com.mbridge.msdk.out;

import com.amazon.device.ads.DtbConstants;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7748w;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes3.dex */
public class BannerSize {
    public static final int DEV_SET_TYPE = 5;
    public static final int LARGE_TYPE = 1;
    public static final int MEDIUM_TYPE = 2;
    public static final int SMART_TYPE = 3;
    public static final int STANDARD_TYPE = 4;
    private int height;
    private int width;

    public BannerSize(int i2, int i3, int i4) {
        if (i2 == 1) {
            this.height = 90;
            this.width = DtbConstants.DEFAULT_PLAYER_WIDTH;
            return;
        }
        if (i2 == 2) {
            this.height = 250;
            this.width = IjkMediaCodecInfo.RANK_SECURE;
            return;
        }
        if (i2 == 3) {
            setSmartMode();
            return;
        }
        if (i2 == 4) {
            this.height = 50;
            this.width = DtbConstants.DEFAULT_PLAYER_WIDTH;
        } else {
            if (i2 != 5) {
                return;
            }
            this.height = i4;
            this.width = i3;
        }
    }

    private void setSmartMode() {
        if (C7748w.m26446m(C7535b.m25216d().m25238g()) < 720) {
            this.height = 50;
            this.width = DtbConstants.DEFAULT_PLAYER_WIDTH;
        } else {
            this.height = 90;
            this.width = 728;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
