package com.mbridge.msdk.mbbanner.common.p363a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.p351g.C7656b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: BannerV3Params.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.a.d */
/* loaded from: classes3.dex */
public class C7791d {

    /* renamed from: a */
    private static final String f21452a = "d";

    /* renamed from: a */
    public static C7663d m26693a(boolean z, Context context, String str, String str2, int i2, C7789b c7789b) {
        String m25239h = C7535b.m25216d().m25239h();
        String md5 = SameMD5.getMD5(C7535b.m25216d().m25239h() + C7535b.m25216d().m25241j());
        String m26269b = C7717af.m26269b(context, str);
        String m25658a = C7608d.m25658a(str, "banner");
        String closeIds = BannerUtils.getCloseIds(str);
        C7663d c7663d = new C7663d();
        C7656b.m25819a(c7663d, "app_id", m25239h);
        C7656b.m25819a(c7663d, MBridgeConstans.PROPERTIES_UNIT_ID, str);
        if (!TextUtils.isEmpty(c7789b.m26685d())) {
            C7656b.m25819a(c7663d, MBridgeConstans.PLACEMENT_ID, c7789b.m26685d());
        }
        C7656b.m25819a(c7663d, "sign", md5);
        C7656b.m25819a(c7663d, "only_impression", "1");
        C7656b.m25819a(c7663d, "ping_mode", "1");
        C7656b.m25819a(c7663d, C7663d.f20790c, m26269b);
        C7656b.m25819a(c7663d, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
        C7656b.m25819a(c7663d, C7663d.f20788a, str2);
        C7656b.m25819a(c7663d, "ad_type", "296");
        C7656b.m25819a(c7663d, IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, i2 + "");
        C7656b.m25819a(c7663d, C7663d.f20789b, m25658a);
        C7656b.m25819a(c7663d, "close_id", closeIds);
        C7656b.m25819a(c7663d, CampaignUnit.JSON_KEY_UNIT_SIZE, c7789b.m26678a() + "");
        C7656b.m25819a(c7663d, "refresh_time", c7789b.m26681b() + "");
        if (!TextUtils.isEmpty(c7789b.m26683c())) {
            C7656b.m25819a(c7663d, "token", c7789b.m26683c() + "");
        }
        if (!TextUtils.isEmpty(c7789b.m26686e())) {
            C7656b.m25819a(c7663d, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, c7789b.m26686e());
        }
        return c7663d;
    }
}
