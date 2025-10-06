package com.mbridge.msdk.mbnative.p375d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.mbnative.p374c.C7826a;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: NativeReportUtils.java */
/* renamed from: com.mbridge.msdk.mbnative.d.b */
/* loaded from: classes3.dex */
public final class C7851b {
    /* renamed from: a */
    public static synchronized void m26981a(CampaignEx campaignEx, Context context, String str, C7826a c7826a) {
        boolean z;
        int i2;
        synchronized (C7851b.class) {
            if (campaignEx == null) {
                return;
            }
            C7353e m24403g = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h());
            if (m24403g != null) {
                z = m24403g.m24306av() == 1;
            } else {
                z = true;
            }
            if (!campaignEx.isReport()) {
                campaignEx.setReport(true);
                m26980a(campaignEx, context, str);
                m26982a(campaignEx, context, str, c7826a, z);
                List<String> m26979a = m26979a(campaignEx);
                if (m26979a != null && m26979a.size() != 0) {
                    int i3 = 0;
                    while (i3 < m26979a.size()) {
                        String str2 = m26979a.get(i3);
                        if (TextUtils.isEmpty(str2)) {
                            i2 = i3;
                        } else {
                            i2 = i3;
                            C7357a.m24457a(context, campaignEx, str, str2, false, false);
                        }
                        i3 = i2 + 1;
                    }
                }
                m26983b(campaignEx, context, str);
            }
            if (c7826a != null && !campaignEx.isCallBackImpression()) {
                if (!z) {
                    try {
                        c7826a.onLoggingImpression(campaignEx.getType());
                    } catch (Exception e2) {
                        Log.e("NativeReportUtils", e2.getMessage());
                    }
                }
                campaignEx.setCallBackImpression(true);
            }
        }
    }

    /* renamed from: a */
    private static synchronized void m26980a(final CampaignEx campaignEx, final Context context, String str) {
        synchronized (C7851b.class) {
            C7535b.m25216d().m25221a(context);
            if (!TextUtils.isEmpty(campaignEx.getImpressionURL())) {
                C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.mbnative.d.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C7549k.m25353a(C7546h.m25341a(context)).m25359b(campaignEx.getId());
                        } catch (Exception unused) {
                            C7712aa.m26198d("NativeReportUtils", "campain can't insert db");
                        }
                    }
                });
                C7357a.m24458a(context, campaignEx, str, campaignEx.getImpressionURL(), false, true, C7358a.f19152g);
            }
            if (!TextUtils.isEmpty(str) && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().m25544p() != null) {
                C7357a.m24459a(context, campaignEx, str, campaignEx.getNativeVideoTracking().m25544p(), false, false);
            }
        }
    }

    /* renamed from: b */
    private static synchronized void m26983b(CampaignEx campaignEx, Context context, String str) {
        synchronized (C7851b.class) {
            if (campaignEx != null) {
                try {
                    List<String> pv_urls = campaignEx.getPv_urls();
                    if (pv_urls != null && pv_urls.size() > 0) {
                        Iterator<String> it = pv_urls.iterator();
                        while (it.hasNext()) {
                            C7357a.m24457a(context, campaignEx, str, it.next(), false, true);
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* renamed from: a */
    private static synchronized void m26982a(CampaignEx campaignEx, Context context, String str, C7826a c7826a, boolean z) {
        synchronized (C7851b.class) {
            if (!TextUtils.isEmpty(campaignEx.getOnlyImpressionURL()) && NativeController.f21649c != null && !NativeController.f21649c.containsKey(campaignEx.getOnlyImpressionURL())) {
                if (z && c7826a != null && campaignEx != null) {
                    try {
                        c7826a.onLoggingImpression(campaignEx.getAdType());
                    } catch (Exception e2) {
                        Log.e("NativeReportUtils", e2.getMessage());
                    }
                }
                NativeController.f21649c.put(campaignEx.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
                C7357a.m24458a(context, campaignEx, str, campaignEx.getOnlyImpressionURL(), false, true, C7358a.f19153h);
            }
        }
    }

    /* renamed from: a */
    private static List<String> m26979a(CampaignEx campaignEx) {
        ArrayList arrayList = new ArrayList();
        if (campaignEx == null) {
            return arrayList;
        }
        String ad_url_list = campaignEx.getAd_url_list();
        if (TextUtils.isEmpty(ad_url_list)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(ad_url_list);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                arrayList.add((String) jSONArray.get(i2));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }
}
