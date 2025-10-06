package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7748w;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;

/* compiled from: VideoReportData.java */
/* renamed from: com.mbridge.msdk.foundation.entity.n */
/* loaded from: classes3.dex */
public final class C7601n {

    /* renamed from: a */
    public static int f20431a = 1;

    /* renamed from: b */
    public static int f20432b;

    /* renamed from: A */
    private String f20433A;

    /* renamed from: B */
    private String f20434B;

    /* renamed from: C */
    private String f20435C;

    /* renamed from: D */
    private String f20436D;

    /* renamed from: E */
    private String f20437E;

    /* renamed from: F */
    private String f20438F;

    /* renamed from: G */
    private String f20439G;

    /* renamed from: H */
    private String f20440H;

    /* renamed from: J */
    private int f20442J;

    /* renamed from: L */
    private String f20444L;

    /* renamed from: M */
    private String f20445M;

    /* renamed from: N */
    private String f20446N;

    /* renamed from: c */
    private String f20447c;

    /* renamed from: d */
    private String f20448d;

    /* renamed from: e */
    private String f20449e;

    /* renamed from: f */
    private String f20450f;

    /* renamed from: g */
    private int f20451g;

    /* renamed from: h */
    private String f20452h;

    /* renamed from: i */
    private int f20453i;

    /* renamed from: j */
    private int f20454j;

    /* renamed from: k */
    private int f20455k;

    /* renamed from: l */
    private String f20456l;

    /* renamed from: m */
    private String f20457m;

    /* renamed from: n */
    private int f20458n;

    /* renamed from: o */
    private int f20459o;

    /* renamed from: p */
    private String f20460p;

    /* renamed from: q */
    private long f20461q;

    /* renamed from: s */
    private String f20463s;

    /* renamed from: t */
    private String f20464t;

    /* renamed from: u */
    private String f20465u;

    /* renamed from: v */
    private String f20466v;

    /* renamed from: w */
    private String f20467w;

    /* renamed from: x */
    private String f20468x;

    /* renamed from: y */
    private String f20469y;

    /* renamed from: z */
    private String f20470z;

    /* renamed from: r */
    private int f20462r = 0;

    /* renamed from: I */
    private int f20441I = 0;

    /* renamed from: K */
    private int f20443K = 0;

    /* renamed from: a */
    public final String m25602a() {
        return this.f20447c;
    }

    /* renamed from: a */
    public final void m25604a(String str) {
        this.f20447c = str;
    }

    /* renamed from: b */
    public final String m25605b() {
        return this.f20448d;
    }

    /* renamed from: b */
    public final void m25607b(String str) {
        this.f20448d = str;
    }

    /* renamed from: c */
    public final String m25608c() {
        return this.f20449e;
    }

    /* renamed from: c */
    public final void m25610c(String str) {
        this.f20449e = URLEncoder.encode(str);
    }

    /* renamed from: d */
    public final int m25611d() {
        return this.f20443K;
    }

    /* renamed from: a */
    public final void m25603a(int i2) {
        this.f20443K = i2;
    }

    /* renamed from: e */
    public final String m25614e() {
        return this.f20439G;
    }

    /* renamed from: d */
    public final void m25613d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f20439G = URLEncoder.encode(str, C7199b.f17716L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f */
    public final String m25617f() {
        return this.f20438F;
    }

    /* renamed from: e */
    public final void m25616e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f20438F = URLEncoder.encode(str, C7199b.f17716L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: g */
    public final String m25619g() {
        return this.f20437E;
    }

    /* renamed from: f */
    public final void m25618f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f20437E = URLEncoder.encode(str, C7199b.f17716L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: h */
    public final String m25621h() {
        return this.f20436D;
    }

    /* renamed from: g */
    public final void m25620g(String str) {
        this.f20436D = str;
    }

    /* renamed from: i */
    public final String m25623i() {
        return this.f20440H;
    }

    /* renamed from: h */
    public final void m25622h(String str) {
        this.f20440H = str;
    }

    /* renamed from: j */
    public final String m25625j() {
        return this.f20468x;
    }

    /* renamed from: i */
    public final void m25624i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f20468x = URLEncoder.encode(str, C7199b.f17716L);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: j */
    public final void m25626j(String str) {
        this.f20470z = str;
    }

    /* renamed from: k */
    public final int m25627k() {
        return this.f20441I;
    }

    /* renamed from: b */
    public final void m25606b(int i2) {
        this.f20441I = i2;
    }

    /* renamed from: l */
    public final int m25629l() {
        return this.f20442J;
    }

    /* renamed from: c */
    public final void m25609c(int i2) {
        this.f20442J = i2;
    }

    /* renamed from: m */
    public final String m25631m() {
        return this.f20444L;
    }

    /* renamed from: k */
    public final void m25628k(String str) {
        this.f20444L = str;
    }

    /* renamed from: n */
    public final String m25633n() {
        return this.f20445M;
    }

    /* renamed from: l */
    public final void m25630l(String str) {
        this.f20445M = str;
    }

    /* renamed from: o */
    public final String m25635o() {
        return this.f20446N;
    }

    /* renamed from: m */
    public final void m25632m(String str) {
        this.f20446N = str;
    }

    public C7601n(String str, int i2, int i3, int i4, int i5, String str2, String str3, int i6, String str4, int i7, String str5) {
        this.f20450f = str;
        this.f20451g = i2;
        this.f20452h = str5;
        this.f20453i = i3;
        this.f20454j = i4;
        this.f20455k = i5;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f20456l = URLEncoder.encode(str2, C7199b.f17716L);
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f20457m = str3;
        this.f20459o = i6;
        this.f20460p = str4;
        this.f20461q = i7;
    }

    public C7601n() {
    }

    public C7601n(String str, int i2, String str2, String str3, String str4) {
        this.f20450f = str;
        this.f20452h = str4;
        this.f20451g = i2;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f20456l = URLEncoder.encode(str2, C7199b.f17716L);
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f20457m = str3;
    }

    public C7601n(String str, int i2, int i3, String str2, int i4, String str3, int i5, String str4) {
        this.f20450f = str;
        this.f20451g = i2;
        this.f20452h = str4;
        this.f20455k = i3;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f20456l = URLEncoder.encode(str2, C7199b.f17716L);
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f20459o = i4;
        this.f20460p = str3;
        this.f20461q = i5;
    }

    public C7601n(Context context, CampaignEx campaignEx, int i2, String str, long j2, int i3) {
        if (i3 == 1) {
            this.f20450f = "2000022";
        } else if (i3 == 287 || i3 == 94) {
            this.f20450f = "2000022";
        } else if (i3 == 95) {
            this.f20450f = "2000025";
        }
        int m26456r = C7748w.m26456r(context);
        this.f20451g = m26456r;
        this.f20452h = C7748w.m26421a(context, m26456r);
        this.f20455k = campaignEx.getVideoLength();
        try {
            this.f20456l = URLEncoder.encode(campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl(), C7199b.f17716L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f20459o = i2;
        this.f20460p = str;
        this.f20461q = j2 == 0 ? campaignEx.getVideoSize() : j2;
    }

    public C7601n(String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7) {
        this.f20450f = str;
        this.f20433A = str2;
        this.f20469y = str3;
        this.f20434B = str4;
        this.f20466v = str5;
        this.f20467w = str6;
        this.f20451g = i2;
        this.f20452h = str7;
    }

    public C7601n(String str) {
        this.f20435C = str;
    }

    public C7601n(String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f20450f = str;
        this.f20459o = i2;
        this.f20460p = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.f20437E = URLEncoder.encode(str3, C7199b.f17716L);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f20467w = str4;
        this.f20466v = str5;
        this.f20457m = str6;
        this.f20436D = str7;
        if (Integer.valueOf(str2).intValue() > C7604a.f20490n) {
            this.f20459o = 2;
        }
    }

    public C7601n(String str, String str2, String str3, String str4, String str5, int i2) {
        this.f20450f = str;
        this.f20467w = str2;
        this.f20463s = str3;
        this.f20465u = str4;
        this.f20466v = str5;
        this.f20451g = i2;
    }

    public C7601n(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6) {
        this.f20450f = str;
        this.f20467w = str2;
        this.f20463s = str3;
        this.f20465u = str4;
        this.f20466v = str5;
        this.f20451g = i2;
        this.f20457m = str6;
        this.f20458n = i3;
    }

    /* renamed from: p */
    public final String m25637p() {
        return this.f20463s;
    }

    /* renamed from: n */
    public final void m25634n(String str) {
        this.f20463s = str;
    }

    /* renamed from: o */
    public final void m25636o(String str) {
        this.f20464t = str;
    }

    /* renamed from: q */
    public final String m25639q() {
        return this.f20465u;
    }

    /* renamed from: p */
    public final void m25638p(String str) {
        this.f20465u = str;
    }

    /* renamed from: r */
    public final String m25641r() {
        return this.f20466v;
    }

    /* renamed from: q */
    public final void m25640q(String str) {
        this.f20466v = str;
    }

    /* renamed from: s */
    public final String m25643s() {
        return this.f20467w;
    }

    /* renamed from: r */
    public final void m25642r(String str) {
        this.f20467w = str;
    }

    /* renamed from: t */
    public final String m25645t() {
        return this.f20450f;
    }

    /* renamed from: s */
    public final void m25644s(String str) {
        this.f20450f = str;
    }

    /* renamed from: u */
    public final int m25647u() {
        return this.f20454j;
    }

    /* renamed from: v */
    public final int m25649v() {
        return this.f20455k;
    }

    /* renamed from: w */
    public final String m25651w() {
        return this.f20456l;
    }

    /* renamed from: x */
    public final String m25652x() {
        return TextUtils.isEmpty(this.f20457m) ? "" : this.f20457m;
    }

    /* renamed from: t */
    public final void m25646t(String str) {
        this.f20457m = str;
    }

    /* renamed from: y */
    public final String m25653y() {
        return this.f20460p;
    }

    /* renamed from: u */
    public final void m25648u(String str) {
        this.f20460p = str;
    }

    /* renamed from: z */
    public final long m25654z() {
        return this.f20461q;
    }

    /* renamed from: A */
    public final int m25598A() {
        return this.f20451g;
    }

    /* renamed from: d */
    public final void m25612d(int i2) {
        this.f20451g = i2;
    }

    /* renamed from: B */
    public final String m25599B() {
        return this.f20452h;
    }

    /* renamed from: v */
    public final void m25650v(String str) {
        this.f20452h = str;
    }

    /* renamed from: C */
    public final int m25600C() {
        return this.f20453i;
    }

    /* renamed from: D */
    public final int m25601D() {
        return this.f20459o;
    }

    /* renamed from: e */
    public final void m25615e(int i2) {
        this.f20459o = i2;
    }

    /* renamed from: a */
    public static String m25585a(List<C7601n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (C7601n c7601n : list) {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                StringBuffer append = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c).append("network_str=" + c7601n.f20452h + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("video_url=" + c7601n.f20438F + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("offer_url=");
                sb.append(c7601n.f20456l);
                append.append(sb.toString()).append("\n");
            } else {
                StringBuffer append2 = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("video_url=" + c7601n.f20438F + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c);
                StringBuilder sb2 = new StringBuilder("offer_url=");
                sb2.append(c7601n.f20456l);
                append2.append(sb2.toString()).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static String m25587b(List<C7601n> list) {
        StringBuffer stringBuffer;
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        Iterator<C7601n> it = list.iterator();
        while (it.hasNext()) {
            C7601n next = it.next();
            if (next.f20447c != null) {
                stringBuffer2.append("resource_type=" + next.f20447c + C7198a.i.f17665c);
            }
            if (next.f20449e != null) {
                stringBuffer2.append("creative=" + next.f20449e + C7198a.i.f17665c);
            }
            Iterator<C7601n> it2 = it;
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer = stringBuffer2;
                StringBuffer append = stringBuffer2.append("key=" + next.f20450f + C7198a.i.f17665c).append("network_type=" + next.f20451g + C7198a.i.f17665c).append("network_str=" + next.f20452h + C7198a.i.f17665c).append("result=" + next.f20459o + C7198a.i.f17665c).append("duration=" + next.f20460p + C7198a.i.f17665c).append("video_size=" + next.f20461q + C7198a.i.f17665c).append("video_length=" + next.f20455k + C7198a.i.f17665c).append("reason=" + next.m25652x() + C7198a.i.f17665c).append("cid=" + next.f20467w + C7198a.i.f17665c).append("video_url=" + next.f20438F + C7198a.i.f17665c).append("rid=" + next.f20463s + C7198a.i.f17665c).append("rid_n=" + next.f20465u + C7198a.i.f17665c).append("unit_id=" + next.f20466v + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("offer_url=");
                sb.append(next.f20456l);
                append.append(sb.toString()).append("\n");
            } else {
                stringBuffer = stringBuffer2;
                StringBuffer append2 = stringBuffer.append("key=" + next.f20450f + C7198a.i.f17665c).append("result=" + next.f20459o + C7198a.i.f17665c).append("duration=" + next.f20460p + C7198a.i.f17665c).append("video_size=" + next.f20461q + C7198a.i.f17665c).append("video_length=" + next.f20455k + C7198a.i.f17665c).append("reason=" + next.m25652x() + C7198a.i.f17665c).append("cid=" + next.f20467w + C7198a.i.f17665c).append("video_url=" + next.f20438F + C7198a.i.f17665c).append("rid=" + next.f20463s + C7198a.i.f17665c).append("rid_n=" + next.f20465u + C7198a.i.f17665c).append("unit_id=" + next.f20466v + C7198a.i.f17665c);
                StringBuilder sb2 = new StringBuilder("offer_url=");
                sb2.append(next.f20456l);
                append2.append(sb2.toString()).append("\n");
            }
            it = it2;
            stringBuffer2 = stringBuffer;
        }
        return stringBuffer2.toString();
    }

    /* renamed from: a */
    public static String m25584a(C7601n c7601n) {
        if (c7601n == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer append = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c);
        StringBuilder sb = new StringBuilder("reason=");
        sb.append(c7601n.m25652x());
        append.append(sb.toString()).append("\n");
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static String m25586b(C7601n c7601n) {
        if (c7601n == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer append = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c).append("mraid_type=" + c7601n.f20441I + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c);
        StringBuilder sb = new StringBuilder("rid=");
        sb.append(c7601n.f20463s);
        append.append(sb.toString());
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m25588c(C7601n c7601n) {
        if (c7601n == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("result=" + c7601n.f20459o + C7198a.i.f17665c).append("duration=" + c7601n.f20460p + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("ad_type=" + c7601n.f20440H + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("devid=" + c7601n.f20448d + C7198a.i.f17665c).append("mraid_type=" + c7601n.f20441I + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c);
        if (!TextUtils.isEmpty(c7601n.f20437E)) {
            stringBuffer.append("endcard_url=" + c7601n.f20437E + C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(c7601n.f20436D)) {
            stringBuffer.append("type=" + c7601n.f20436D + C7198a.i.f17665c);
        }
        if (c7601n.f20447c != null) {
            stringBuffer.append("resource_type=" + c7601n.f20447c + C7198a.i.f17665c);
        }
        stringBuffer.append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c);
        StringBuilder sb = new StringBuilder("rid=");
        sb.append(c7601n.f20463s);
        stringBuffer.append(sb.toString());
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public static String m25590d(C7601n c7601n) {
        if (c7601n == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("result=" + c7601n.f20459o + C7198a.i.f17665c).append("duration=" + c7601n.f20460p + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("ad_type=" + c7601n.f20440H + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c).append("mraid_type=" + c7601n.f20441I + C7198a.i.f17665c).append("devid=" + c7601n.f20448d + C7198a.i.f17665c);
        if (c7601n.f20447c != null) {
            stringBuffer.append("resource_type=" + c7601n.f20447c + C7198a.i.f17665c);
        }
        if (!TextUtils.isEmpty(c7601n.f20437E)) {
            stringBuffer.append("endcard_url=" + c7601n.f20437E + C7198a.i.f17665c);
        }
        stringBuffer.append("type=" + c7601n.f20436D);
        return stringBuffer.toString();
    }

    /* renamed from: c */
    public static String m25589c(List<C7601n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (C7601n c7601n : list) {
            StringBuffer append = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("result=" + c7601n.f20459o + C7198a.i.f17665c).append("duration=" + c7601n.f20460p + C7198a.i.f17665c).append("endcard_url=" + c7601n.f20437E + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("ad_type=" + c7601n.f20440H + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("type=" + c7601n.f20436D + C7198a.i.f17665c);
            StringBuilder sb = new StringBuilder("adspace_t=");
            sb.append(c7601n.f20442J);
            append.append(sb.toString()).append("\n");
        }
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public static String m25591d(List<C7601n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (C7601n c7601n : list) {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c).append("result=" + c7601n.f20459o + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("template_url=" + c7601n.f20468x + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("\n");
            } else {
                stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("result=" + c7601n.f20459o + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("template_url=" + c7601n.f20468x + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public static String m25593e(List<C7601n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (C7601n c7601n : list) {
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("image_url=" + c7601n.f20439G + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("\n");
            } else {
                stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("image_url=" + c7601n.f20439G + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: e */
    public static String m25592e(C7601n c7601n) {
        if (c7601n == null) {
            return null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                StringBuffer append = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("error=" + C7717af.m26284d(c7601n.f20470z) + C7198a.i.f17665c).append("template_url=" + C7717af.m26284d(c7601n.f20468x) + C7198a.i.f17665c).append("unit_id=" + C7717af.m26284d(c7601n.f20466v) + C7198a.i.f17665c).append("cid=" + C7717af.m26284d(c7601n.f20467w) + C7198a.i.f17665c).append("network_str=" + c7601n.f20452h + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("network_type=");
                sb.append(c7601n.f20451g);
                append.append(sb.toString());
            } else {
                stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("error=" + C7717af.m26284d(c7601n.f20470z) + C7198a.i.f17665c).append("template_url=" + C7717af.m26284d(c7601n.f20468x) + C7198a.i.f17665c).append("unit_id=" + C7717af.m26284d(c7601n.f20466v) + C7198a.i.f17665c).append("cid=" + C7717af.m26284d(c7601n.f20467w) + C7198a.i.f17665c);
            }
            return stringBuffer.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static String m25594f(C7601n c7601n) {
        if (c7601n == null) {
            return null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                StringBuffer append = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("event=" + C7717af.m26284d(c7601n.f20433A) + C7198a.i.f17665c).append("template=" + C7717af.m26284d(c7601n.f20469y) + C7198a.i.f17665c).append("layout=" + C7717af.m26284d(c7601n.f20434B) + C7198a.i.f17665c).append("unit_id=" + C7717af.m26284d(c7601n.f20466v) + C7198a.i.f17665c).append("cid=" + C7717af.m26284d(c7601n.f20467w) + C7198a.i.f17665c).append("network_str=" + c7601n.f20452h + C7198a.i.f17665c);
                StringBuilder sb = new StringBuilder("network_type=");
                sb.append(c7601n.f20451g);
                append.append(sb.toString());
            } else {
                stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("event=" + C7717af.m26284d(c7601n.f20433A) + C7198a.i.f17665c).append("template=" + C7717af.m26284d(c7601n.f20469y) + C7198a.i.f17665c).append("layout=" + C7717af.m26284d(c7601n.f20434B) + C7198a.i.f17665c).append("unit_id=" + C7717af.m26284d(c7601n.f20466v) + C7198a.i.f17665c).append("cid=" + C7717af.m26284d(c7601n.f20467w) + C7198a.i.f17665c);
            }
            return stringBuffer.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static String m25595f(List<C7601n> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<C7601n> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next().f20435C).append("\n");
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            C7712aa.m26196b("VideoReportData", th.getMessage(), th);
            return null;
        }
    }

    /* renamed from: g */
    public static String m25596g(C7601n c7601n) {
        if (c7601n == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("network_type=" + c7601n.f20451g + C7198a.i.f17665c).append("mraid_type=" + c7601n.f20441I + C7198a.i.f17665c).append("platform=1");
        return stringBuffer.toString();
    }

    /* renamed from: h */
    public static String m25597h(C7601n c7601n) {
        if (c7601n == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer append = stringBuffer.append("key=" + c7601n.f20450f + C7198a.i.f17665c).append("cid=" + c7601n.f20467w + C7198a.i.f17665c).append("rid=" + c7601n.f20463s + C7198a.i.f17665c).append("rid_n=" + c7601n.f20465u + C7198a.i.f17665c).append("unit_id=" + c7601n.f20466v + C7198a.i.f17665c).append("reason=" + c7601n.m25652x() + C7198a.i.f17665c).append("case=" + c7601n.f20458n + C7198a.i.f17665c);
        StringBuilder sb = new StringBuilder("network_type=");
        sb.append(c7601n.f20451g);
        append.append(sb.toString());
        return stringBuffer.toString();
    }

    public final String toString() {
        return "RewardReportData [key=" + this.f20450f + ", networkType=" + this.f20451g + ", isCompleteView=" + this.f20453i + ", watchedMillis=" + this.f20454j + ", videoLength=" + this.f20455k + ", offerUrl=" + this.f20456l + ", reason=" + this.f20457m + ", result=" + this.f20459o + ", duration=" + this.f20460p + ", videoSize=" + this.f20461q + C7198a.i.f17669e;
    }
}
