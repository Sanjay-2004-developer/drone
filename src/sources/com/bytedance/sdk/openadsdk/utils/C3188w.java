package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.ironsource.mediationsdk.C7043g;
import com.ironsource.mediationsdk.C7098p;
import java.util.Map;

/* compiled from: TTClientBiddingUtil.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.w */
/* loaded from: classes2.dex */
public class C3188w {
    /* renamed from: a */
    public static void m18489a(AbstractC2944q abstractC2944q, Double d2) {
        if (abstractC2944q == null || abstractC2944q.mo16309ai() == null) {
            return;
        }
        Map<String, Object> mo16309ai = abstractC2944q.mo16309ai();
        try {
            Object obj = abstractC2944q.mo16309ai().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str = (String) mo16309ai.get(C7098p.f16396z);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (d2 != null) {
                    str = str.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d2));
                }
                C2985o.m16726c().mo16735a(str);
            }
        } catch (Throwable unused) {
            C2528l.m13485d("report Win error");
        }
    }

    /* renamed from: a */
    public static void m18490a(AbstractC2944q abstractC2944q, Double d2, String str, String str2) {
        if (abstractC2944q == null || abstractC2944q.mo16309ai() == null) {
            return;
        }
        Map<String, Object> mo16309ai = abstractC2944q.mo16309ai();
        try {
            Object obj = abstractC2944q.mo16309ai().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String str3 = (String) mo16309ai.get(C7098p.f16395y);
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                if (d2 != null) {
                    str3 = str3.replace(C7043g.f15817m, String.valueOf(d2));
                }
                if (str != null) {
                    str3 = str3.replace(C7043g.f15813k, str);
                }
                if (str2 != null) {
                    str3 = str3.replace("${AUCTION_WINNER}", str2);
                }
                C2985o.m16726c().mo16735a(str3);
            }
        } catch (Throwable unused) {
            C2528l.m13485d("report Loss error");
        }
    }
}
