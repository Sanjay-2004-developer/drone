package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Map;

/* compiled from: TTClientBiddingUtil.java */
/* loaded from: classes2.dex */
public class w {
    public static void a(com.bytedance.sdk.openadsdk.core.model.q qVar, Double d2) {
        if (qVar == null || qVar.ai() == null) {
            return;
        }
        Map<String, Object> ai = qVar.ai();
        try {
            Object obj = qVar.ai().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str = (String) ai.get(com.ironsource.mediationsdk.p.z);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (d2 != null) {
                    str = str.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d2));
                }
                com.bytedance.sdk.openadsdk.core.o.c().a(str);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.l.d("report Win error");
        }
    }

    public static void a(com.bytedance.sdk.openadsdk.core.model.q qVar, Double d2, String str, String str2) {
        if (qVar == null || qVar.ai() == null) {
            return;
        }
        Map<String, Object> ai = qVar.ai();
        try {
            Object obj = qVar.ai().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str3 = (String) ai.get(com.ironsource.mediationsdk.p.y);
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                if (d2 != null) {
                    str3 = str3.replace(com.ironsource.mediationsdk.g.f9780m, String.valueOf(d2));
                }
                if (str != null) {
                    str3 = str3.replace(com.ironsource.mediationsdk.g.f9778k, str);
                }
                if (str2 != null) {
                    str3 = str3.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.o.c().a(str3);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.l.d("report Loss error");
        }
    }
}
