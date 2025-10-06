package com.bytedance.sdk.openadsdk.core.p246g.p247a;

import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: VastErrorCode.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.a.a */
/* loaded from: classes2.dex */
public enum EnumC2899a {
    XML_PARSING_ERROR(100),
    SCHEMA_VALIDATION_ERROR(101),
    WRAPPER_TIMEOUT(301),
    NO_ADS_VAST_RESPONSE(303),
    GENERAL_LINEAR_AD_ERROR(400),
    GENERAL_COMPANION_AD_ERROR(600),
    UNDEFINED_ERROR(IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR);


    /* renamed from: h */
    private final int f11003h;

    EnumC2899a(int i2) {
        this.f11003h = i2;
    }

    /* renamed from: a */
    public String m15709a() {
        return String.valueOf(this.f11003h);
    }
}
