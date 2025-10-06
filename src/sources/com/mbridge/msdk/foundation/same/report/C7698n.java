package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p344f.RunnableC7629a;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7748w;

/* compiled from: PlayableReportUtils.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.n */
/* loaded from: classes3.dex */
public final class C7698n {

    /* renamed from: a */
    private static Handler f21007a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static void m26101a(CampaignEx campaignEx, String str, String str2, String str3) {
        if (campaignEx == null || !campaignEx.isMraid()) {
            return;
        }
        C7601n c7601n = new C7601n("2000043", TextUtils.isEmpty(campaignEx.getMraid()) ^ true ? 1 : 3, "0", "", campaignEx.getId(), str2, str, String.valueOf(campaignEx.getKeyIaRst()));
        c7601n.m25642r(campaignEx.getId());
        c7601n.m25634n(campaignEx.getRequestId());
        c7601n.m25636o(campaignEx.getCurrentLRid());
        c7601n.m25638p(campaignEx.getRequestIdNotice());
        c7601n.m25609c(campaignEx.getAdSpaceT());
        c7601n.m25622h(str3);
        c7601n.m25612d(C7748w.m26456r(C7535b.m25216d().m25238g()));
        c7601n.m25606b(campaignEx.isMraid() ? C7601n.f20431a : C7601n.f20432b);
        m26103a(c7601n, str2, campaignEx);
    }

    /* renamed from: a */
    public static void m26103a(C7601n c7601n, String str, CampaignEx campaignEx) {
        int adType;
        if (c7601n != null) {
            c7601n.m25607b(C7748w.m26348a());
            if (campaignEx != null && (((adType = campaignEx.getAdType()) == 94 || adType == 287) && C7714ac.m26204a().m26215a("r_l_b_m_t_r_i", true))) {
                C7697m.m26065a().m26082a(c7601n, campaignEx);
                return;
            }
            String m25590d = C7601n.m25590d(c7601n);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(m25590d);
            } else {
                m26105a(m25590d, C7535b.m25216d().m25238g(), str);
            }
        }
    }

    /* renamed from: a */
    public static void m26102a(C7601n c7601n, Context context, String str) {
        if (c7601n != null) {
            c7601n.m25644s("2000060");
            c7601n.m25640q(str);
            c7601n.m25612d(C7748w.m26456r(context));
            String m25586b = C7601n.m25586b(c7601n);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(m25586b);
            } else {
                m26105a(m25586b, context, str);
            }
        }
    }

    /* renamed from: b */
    public static void m26107b(C7601n c7601n, String str, CampaignEx campaignEx) {
        if (c7601n != null) {
            c7601n.m25644s("2000059");
            c7601n.m25640q(str);
            c7601n.m25612d(C7748w.m26456r(C7535b.m25216d().m25238g()));
            c7601n.m25607b(C7748w.m26348a());
            String m25588c = C7601n.m25588c(c7601n);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(m25588c);
            } else {
                m26105a(m25588c, C7535b.m25216d().m25238g(), str);
            }
        }
    }

    /* renamed from: a */
    public static void m26105a(String str, Context context, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        m26104a(new RunnableC7629a(str, str2));
    }

    /* renamed from: b */
    public static void m26106b(C7601n c7601n, Context context, String str) {
        String m25596g = C7601n.m25596g(c7601n);
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(m25596g);
        } else {
            m26105a(m25596g, context, str);
        }
    }

    /* renamed from: c */
    public static void m26108c(C7601n c7601n, Context context, String str) {
        String m25597h = C7601n.m25597h(c7601n);
        if (C7695k.m26035a().m26047c()) {
            C7695k.m26035a().m26045a(m25597h);
        } else {
            m26105a(m25597h, context, str);
        }
    }

    /* renamed from: d */
    public static void m26109d(C7601n c7601n, Context context, String str) {
        if (c7601n != null) {
            c7601n.m25644s("2000063");
            c7601n.m25640q(str);
            c7601n.m25612d(C7748w.m26456r(context));
            String m25584a = C7601n.m25584a(c7601n);
            if (C7695k.m26035a().m26047c()) {
                C7695k.m26035a().m26045a(m25584a);
            } else {
                m26105a(m25584a, context, str);
            }
        }
    }

    /* renamed from: a */
    private static void m26104a(Runnable runnable) {
        Handler handler = f21007a;
        if (handler != null) {
            handler.post(runnable);
        }
    }
}
