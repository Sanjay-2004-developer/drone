package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.w;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;

/* compiled from: VideoReportData.java */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static int f13601a = 1;

    /* renamed from: b, reason: collision with root package name */
    public static int f13602b;
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private int J;
    private String L;
    private String M;
    private String N;

    /* renamed from: c, reason: collision with root package name */
    private String f13603c;

    /* renamed from: d, reason: collision with root package name */
    private String f13604d;

    /* renamed from: e, reason: collision with root package name */
    private String f13605e;

    /* renamed from: f, reason: collision with root package name */
    private String f13606f;

    /* renamed from: g, reason: collision with root package name */
    private int f13607g;

    /* renamed from: h, reason: collision with root package name */
    private String f13608h;

    /* renamed from: i, reason: collision with root package name */
    private int f13609i;

    /* renamed from: j, reason: collision with root package name */
    private int f13610j;

    /* renamed from: k, reason: collision with root package name */
    private int f13611k;

    /* renamed from: l, reason: collision with root package name */
    private String f13612l;

    /* renamed from: m, reason: collision with root package name */
    private String f13613m;

    /* renamed from: n, reason: collision with root package name */
    private int f13614n;

    /* renamed from: o, reason: collision with root package name */
    private int f13615o;

    /* renamed from: p, reason: collision with root package name */
    private String f13616p;

    /* renamed from: q, reason: collision with root package name */
    private long f13617q;

    /* renamed from: s, reason: collision with root package name */
    private String f13619s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private String z;

    /* renamed from: r, reason: collision with root package name */
    private int f13618r = 0;
    private int I = 0;
    private int K = 0;

    public final String a() {
        return this.f13603c;
    }

    public final void a(String str) {
        this.f13603c = str;
    }

    public final String b() {
        return this.f13604d;
    }

    public final void b(String str) {
        this.f13604d = str;
    }

    public final String c() {
        return this.f13605e;
    }

    public final void c(String str) {
        this.f13605e = URLEncoder.encode(str);
    }

    public final int d() {
        return this.K;
    }

    public final void a(int i2) {
        this.K = i2;
    }

    public final String e() {
        return this.G;
    }

    public final void d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.G = URLEncoder.encode(str, com.ironsource.sdk.constants.b.L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String f() {
        return this.F;
    }

    public final void e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.F = URLEncoder.encode(str, com.ironsource.sdk.constants.b.L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String g() {
        return this.E;
    }

    public final void f(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.E = URLEncoder.encode(str, com.ironsource.sdk.constants.b.L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final String h() {
        return this.D;
    }

    public final void g(String str) {
        this.D = str;
    }

    public final String i() {
        return this.H;
    }

    public final void h(String str) {
        this.H = str;
    }

    public final String j() {
        return this.x;
    }

    public final void i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.x = URLEncoder.encode(str, com.ironsource.sdk.constants.b.L);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
    }

    public final void j(String str) {
        this.z = str;
    }

    public final int k() {
        return this.I;
    }

    public final void b(int i2) {
        this.I = i2;
    }

    public final int l() {
        return this.J;
    }

    public final void c(int i2) {
        this.J = i2;
    }

    public final String m() {
        return this.L;
    }

    public final void k(String str) {
        this.L = str;
    }

    public final String n() {
        return this.M;
    }

    public final void l(String str) {
        this.M = str;
    }

    public final String o() {
        return this.N;
    }

    public final void m(String str) {
        this.N = str;
    }

    public n(String str, int i2, int i3, int i4, int i5, String str2, String str3, int i6, String str4, int i7, String str5) {
        this.f13606f = str;
        this.f13607g = i2;
        this.f13608h = str5;
        this.f13609i = i3;
        this.f13610j = i4;
        this.f13611k = i5;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f13612l = URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L);
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f13613m = str3;
        this.f13615o = i6;
        this.f13616p = str4;
        this.f13617q = i7;
    }

    public n() {
    }

    public n(String str, int i2, String str2, String str3, String str4) {
        this.f13606f = str;
        this.f13608h = str4;
        this.f13607g = i2;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f13612l = URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L);
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f13613m = str3;
    }

    public n(String str, int i2, int i3, String str2, int i4, String str3, int i5, String str4) {
        this.f13606f = str;
        this.f13607g = i2;
        this.f13608h = str4;
        this.f13611k = i3;
        try {
            if (!TextUtils.isEmpty(str2)) {
                this.f13612l = URLEncoder.encode(str2, com.ironsource.sdk.constants.b.L);
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        this.f13615o = i4;
        this.f13616p = str3;
        this.f13617q = i5;
    }

    public n(Context context, CampaignEx campaignEx, int i2, String str, long j2, int i3) {
        if (i3 == 1) {
            this.f13606f = "2000022";
        } else if (i3 == 287 || i3 == 94) {
            this.f13606f = "2000022";
        } else if (i3 == 95) {
            this.f13606f = "2000025";
        }
        int r2 = w.r(context);
        this.f13607g = r2;
        this.f13608h = w.a(context, r2);
        this.f13611k = campaignEx.getVideoLength();
        try {
            this.f13612l = URLEncoder.encode(campaignEx.getNoticeUrl() == null ? campaignEx.getClickURL() : campaignEx.getNoticeUrl(), com.ironsource.sdk.constants.b.L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.f13615o = i2;
        this.f13616p = str;
        this.f13617q = j2 == 0 ? campaignEx.getVideoSize() : j2;
    }

    public n(String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7) {
        this.f13606f = str;
        this.A = str2;
        this.y = str3;
        this.B = str4;
        this.v = str5;
        this.w = str6;
        this.f13607g = i2;
        this.f13608h = str7;
    }

    public n(String str) {
        this.C = str;
    }

    public n(String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f13606f = str;
        this.f13615o = i2;
        this.f13616p = str2;
        try {
            if (!TextUtils.isEmpty(str3)) {
                this.E = URLEncoder.encode(str3, com.ironsource.sdk.constants.b.L);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.w = str4;
        this.v = str5;
        this.f13613m = str6;
        this.D = str7;
        if (Integer.valueOf(str2).intValue() > com.mbridge.msdk.foundation.same.a.f13634n) {
            this.f13615o = 2;
        }
    }

    public n(String str, String str2, String str3, String str4, String str5, int i2) {
        this.f13606f = str;
        this.w = str2;
        this.f13619s = str3;
        this.u = str4;
        this.v = str5;
        this.f13607g = i2;
    }

    public n(String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6) {
        this.f13606f = str;
        this.w = str2;
        this.f13619s = str3;
        this.u = str4;
        this.v = str5;
        this.f13607g = i2;
        this.f13613m = str6;
        this.f13614n = i3;
    }

    public final String p() {
        return this.f13619s;
    }

    public final void n(String str) {
        this.f13619s = str;
    }

    public final void o(String str) {
        this.t = str;
    }

    public final String q() {
        return this.u;
    }

    public final void p(String str) {
        this.u = str;
    }

    public final String r() {
        return this.v;
    }

    public final void q(String str) {
        this.v = str;
    }

    public final String s() {
        return this.w;
    }

    public final void r(String str) {
        this.w = str;
    }

    public final String t() {
        return this.f13606f;
    }

    public final void s(String str) {
        this.f13606f = str;
    }

    public final int u() {
        return this.f13610j;
    }

    public final int v() {
        return this.f13611k;
    }

    public final String w() {
        return this.f13612l;
    }

    public final String x() {
        return TextUtils.isEmpty(this.f13613m) ? "" : this.f13613m;
    }

    public final void t(String str) {
        this.f13613m = str;
    }

    public final String y() {
        return this.f13616p;
    }

    public final void u(String str) {
        this.f13616p = str;
    }

    public final long z() {
        return this.f13617q;
    }

    public final int A() {
        return this.f13607g;
    }

    public final void d(int i2) {
        this.f13607g = i2;
    }

    public final String B() {
        return this.f13608h;
    }

    public final void v(String str) {
        this.f13608h = str;
    }

    public final int C() {
        return this.f13609i;
    }

    public final int D() {
        return this.f13615o;
    }

    public final void e(int i2) {
        this.f13615o = i2;
    }

    public static String a(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                StringBuffer append = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c).append("network_str=" + nVar.f13608h + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("video_url=" + nVar.F + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c);
                StringBuilder sb = new StringBuilder("offer_url=");
                sb.append(nVar.f13612l);
                append.append(sb.toString()).append("\n");
            } else {
                StringBuffer append2 = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("video_url=" + nVar.F + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c);
                StringBuilder sb2 = new StringBuilder("offer_url=");
                sb2.append(nVar.f13612l);
                append2.append(sb2.toString()).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public static String b(List<n> list) {
        StringBuffer stringBuffer;
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        Iterator<n> it = list.iterator();
        while (it.hasNext()) {
            n next = it.next();
            if (next.f13603c != null) {
                stringBuffer2.append("resource_type=" + next.f13603c + a.i.f11174c);
            }
            if (next.f13605e != null) {
                stringBuffer2.append("creative=" + next.f13605e + a.i.f11174c);
            }
            Iterator<n> it2 = it;
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer = stringBuffer2;
                StringBuffer append = stringBuffer2.append("key=" + next.f13606f + a.i.f11174c).append("network_type=" + next.f13607g + a.i.f11174c).append("network_str=" + next.f13608h + a.i.f11174c).append("result=" + next.f13615o + a.i.f11174c).append("duration=" + next.f13616p + a.i.f11174c).append("video_size=" + next.f13617q + a.i.f11174c).append("video_length=" + next.f13611k + a.i.f11174c).append("reason=" + next.x() + a.i.f11174c).append("cid=" + next.w + a.i.f11174c).append("video_url=" + next.F + a.i.f11174c).append("rid=" + next.f13619s + a.i.f11174c).append("rid_n=" + next.u + a.i.f11174c).append("unit_id=" + next.v + a.i.f11174c);
                StringBuilder sb = new StringBuilder("offer_url=");
                sb.append(next.f13612l);
                append.append(sb.toString()).append("\n");
            } else {
                stringBuffer = stringBuffer2;
                StringBuffer append2 = stringBuffer.append("key=" + next.f13606f + a.i.f11174c).append("result=" + next.f13615o + a.i.f11174c).append("duration=" + next.f13616p + a.i.f11174c).append("video_size=" + next.f13617q + a.i.f11174c).append("video_length=" + next.f13611k + a.i.f11174c).append("reason=" + next.x() + a.i.f11174c).append("cid=" + next.w + a.i.f11174c).append("video_url=" + next.F + a.i.f11174c).append("rid=" + next.f13619s + a.i.f11174c).append("rid_n=" + next.u + a.i.f11174c).append("unit_id=" + next.v + a.i.f11174c);
                StringBuilder sb2 = new StringBuilder("offer_url=");
                sb2.append(next.f13612l);
                append2.append(sb2.toString()).append("\n");
            }
            it = it2;
            stringBuffer2 = stringBuffer;
        }
        return stringBuffer2.toString();
    }

    public static String a(n nVar) {
        if (nVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer append = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c);
        StringBuilder sb = new StringBuilder("reason=");
        sb.append(nVar.x());
        append.append(sb.toString()).append("\n");
        return stringBuffer.toString();
    }

    public static String b(n nVar) {
        if (nVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer append = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c).append("mraid_type=" + nVar.I + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c);
        StringBuilder sb = new StringBuilder("rid=");
        sb.append(nVar.f13619s);
        append.append(sb.toString());
        return stringBuffer.toString();
    }

    public static String c(n nVar) {
        if (nVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("result=" + nVar.f13615o + a.i.f11174c).append("duration=" + nVar.f13616p + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("ad_type=" + nVar.H + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("devid=" + nVar.f13604d + a.i.f11174c).append("mraid_type=" + nVar.I + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c);
        if (!TextUtils.isEmpty(nVar.E)) {
            stringBuffer.append("endcard_url=" + nVar.E + a.i.f11174c);
        }
        if (!TextUtils.isEmpty(nVar.D)) {
            stringBuffer.append("type=" + nVar.D + a.i.f11174c);
        }
        if (nVar.f13603c != null) {
            stringBuffer.append("resource_type=" + nVar.f13603c + a.i.f11174c);
        }
        stringBuffer.append("rid_n=" + nVar.u + a.i.f11174c);
        StringBuilder sb = new StringBuilder("rid=");
        sb.append(nVar.f13619s);
        stringBuffer.append(sb.toString());
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    public static String d(n nVar) {
        if (nVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("result=" + nVar.f13615o + a.i.f11174c).append("duration=" + nVar.f13616p + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("ad_type=" + nVar.H + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c).append("mraid_type=" + nVar.I + a.i.f11174c).append("devid=" + nVar.f13604d + a.i.f11174c);
        if (nVar.f13603c != null) {
            stringBuffer.append("resource_type=" + nVar.f13603c + a.i.f11174c);
        }
        if (!TextUtils.isEmpty(nVar.E)) {
            stringBuffer.append("endcard_url=" + nVar.E + a.i.f11174c);
        }
        stringBuffer.append("type=" + nVar.D);
        return stringBuffer.toString();
    }

    public static String c(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            StringBuffer append = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("result=" + nVar.f13615o + a.i.f11174c).append("duration=" + nVar.f13616p + a.i.f11174c).append("endcard_url=" + nVar.E + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("ad_type=" + nVar.H + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("type=" + nVar.D + a.i.f11174c);
            StringBuilder sb = new StringBuilder("adspace_t=");
            sb.append(nVar.J);
            append.append(sb.toString()).append("\n");
        }
        return stringBuffer.toString();
    }

    public static String d(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c).append("result=" + nVar.f13615o + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("template_url=" + nVar.x + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("\n");
            } else {
                stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("result=" + nVar.f13615o + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("template_url=" + nVar.x + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public static String e(List<n> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (n nVar : list) {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("image_url=" + nVar.G + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("\n");
            } else {
                stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("image_url=" + nVar.G + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public static String e(n nVar) {
        if (nVar == null) {
            return null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                StringBuffer append = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("error=" + af.d(nVar.z) + a.i.f11174c).append("template_url=" + af.d(nVar.x) + a.i.f11174c).append("unit_id=" + af.d(nVar.v) + a.i.f11174c).append("cid=" + af.d(nVar.w) + a.i.f11174c).append("network_str=" + nVar.f13608h + a.i.f11174c);
                StringBuilder sb = new StringBuilder("network_type=");
                sb.append(nVar.f13607g);
                append.append(sb.toString());
            } else {
                stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("error=" + af.d(nVar.z) + a.i.f11174c).append("template_url=" + af.d(nVar.x) + a.i.f11174c).append("unit_id=" + af.d(nVar.v) + a.i.f11174c).append("cid=" + af.d(nVar.w) + a.i.f11174c);
            }
            return stringBuffer.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String f(n nVar) {
        if (nVar == null) {
            return null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                StringBuffer append = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("event=" + af.d(nVar.A) + a.i.f11174c).append("template=" + af.d(nVar.y) + a.i.f11174c).append("layout=" + af.d(nVar.B) + a.i.f11174c).append("unit_id=" + af.d(nVar.v) + a.i.f11174c).append("cid=" + af.d(nVar.w) + a.i.f11174c).append("network_str=" + nVar.f13608h + a.i.f11174c);
                StringBuilder sb = new StringBuilder("network_type=");
                sb.append(nVar.f13607g);
                append.append(sb.toString());
            } else {
                stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("event=" + af.d(nVar.A) + a.i.f11174c).append("template=" + af.d(nVar.y) + a.i.f11174c).append("layout=" + af.d(nVar.B) + a.i.f11174c).append("unit_id=" + af.d(nVar.v) + a.i.f11174c).append("cid=" + af.d(nVar.w) + a.i.f11174c);
            }
            return stringBuffer.toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String f(List<n> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Iterator<n> it = list.iterator();
            while (it.hasNext()) {
                stringBuffer.append(it.next().C).append("\n");
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            aa.b("VideoReportData", th.getMessage(), th);
            return null;
        }
    }

    public static String g(n nVar) {
        if (nVar == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("network_type=" + nVar.f13607g + a.i.f11174c).append("mraid_type=" + nVar.I + a.i.f11174c).append("platform=1");
        return stringBuffer.toString();
    }

    public static String h(n nVar) {
        if (nVar == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer append = stringBuffer.append("key=" + nVar.f13606f + a.i.f11174c).append("cid=" + nVar.w + a.i.f11174c).append("rid=" + nVar.f13619s + a.i.f11174c).append("rid_n=" + nVar.u + a.i.f11174c).append("unit_id=" + nVar.v + a.i.f11174c).append("reason=" + nVar.x() + a.i.f11174c).append("case=" + nVar.f13614n + a.i.f11174c);
        StringBuilder sb = new StringBuilder("network_type=");
        sb.append(nVar.f13607g);
        append.append(sb.toString());
        return stringBuffer.toString();
    }

    public final String toString() {
        return "RewardReportData [key=" + this.f13606f + ", networkType=" + this.f13607g + ", isCompleteView=" + this.f13609i + ", watchedMillis=" + this.f13610j + ", videoLength=" + this.f13611k + ", offerUrl=" + this.f13612l + ", reason=" + this.f13613m + ", result=" + this.f13615o + ", duration=" + this.f13616p + ", videoSize=" + this.f13617q + a.i.f11176e;
    }
}
