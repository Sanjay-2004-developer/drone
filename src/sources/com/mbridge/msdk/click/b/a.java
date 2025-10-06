package com.mbridge.msdk.click.b;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.k;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.foundation.tools.y;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;

/* compiled from: DspFilterUtils.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static int f12429a = 1;

    /* renamed from: b, reason: collision with root package name */
    public static int f12430b = 2;

    /* renamed from: c, reason: collision with root package name */
    public static int f12431c = 1500;

    /* renamed from: d, reason: collision with root package name */
    private static String f12432d = "2000109";

    /* renamed from: e, reason: collision with root package name */
    private static String f12433e = "DspFilterUtils";

    public static boolean a(CampaignEx campaignEx, String str, int i2) {
        if (campaignEx != null && campaignEx.getTpOffer() == 1) {
            r9 = campaignEx.getFac() != 0;
            try {
                Context g2 = b.d().g();
                if (g2 != null && campaignEx != null) {
                    if (URLUtil.isFileUrl(str)) {
                        File file = new File(str.replace("file:////", "").replace("file:///", "").replace(AdPayload.FILE_SCHEME, ""));
                        if (file.exists()) {
                            str = y.a(file);
                        }
                    }
                    StringBuffer append = new StringBuffer().append("key=" + f12432d + a.i.f11174c).append("type=" + i2 + a.i.f11174c).append("html=" + str + a.i.f11174c);
                    append.append("network_type=" + w.r(g2) + a.i.f11174c);
                    append.append("unit_id=" + campaignEx.getCampaignUnitId() + a.i.f11174c);
                    String requestId = campaignEx.getRequestId();
                    if (!TextUtils.isEmpty(requestId)) {
                        append.append("rid=").append(requestId).append(a.i.f11174c);
                    }
                    if (campaignEx.isBidCampaign()) {
                        append.append("hb=1&");
                    }
                    String requestIdNotice = campaignEx.getRequestIdNotice();
                    if (!TextUtils.isEmpty(requestIdNotice)) {
                        append = append.append("rid_n=").append(requestIdNotice).append(a.i.f11174c);
                    }
                    StringBuffer append2 = append.append("cid=" + campaignEx.getId());
                    if (k.a().c()) {
                        k.a().a(append2.toString());
                    } else {
                        q.b(g2, append2.toString());
                    }
                }
            } catch (Throwable th) {
                aa.d(f12433e, th.getMessage());
            }
        }
        return r9;
    }
}
