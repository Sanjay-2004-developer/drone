package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Iterator;
import java.util.List;

/* compiled from: ClickTime.java */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private String f13521a;

    /* renamed from: b, reason: collision with root package name */
    private String f13522b;

    /* renamed from: c, reason: collision with root package name */
    private String f13523c;

    /* renamed from: d, reason: collision with root package name */
    private String f13524d;

    /* renamed from: e, reason: collision with root package name */
    private String f13525e;

    /* renamed from: f, reason: collision with root package name */
    private int f13526f;

    /* renamed from: g, reason: collision with root package name */
    private String f13527g;

    /* renamed from: h, reason: collision with root package name */
    private String f13528h;

    /* renamed from: i, reason: collision with root package name */
    private String f13529i;

    /* renamed from: j, reason: collision with root package name */
    private int f13530j;

    /* renamed from: k, reason: collision with root package name */
    private int f13531k;

    /* renamed from: l, reason: collision with root package name */
    private String f13532l;

    /* renamed from: m, reason: collision with root package name */
    private int f13533m;

    /* renamed from: n, reason: collision with root package name */
    private int f13534n;

    /* renamed from: o, reason: collision with root package name */
    private String f13535o;

    /* renamed from: p, reason: collision with root package name */
    private int f13536p;

    /* renamed from: q, reason: collision with root package name */
    private String f13537q;

    /* renamed from: r, reason: collision with root package name */
    private int f13538r;

    public d() {
    }

    public d(String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, int i3, int i4, String str9, int i5, int i6, String str10, int i7, int i8, String str11) {
        this.f13521a = str;
        this.f13522b = str2;
        this.f13523c = str3;
        this.f13524d = str4;
        this.f13525e = str5;
        this.f13526f = i2;
        this.f13527g = str6;
        this.f13528h = str7;
        this.f13529i = str8;
        this.f13530j = i3;
        this.f13531k = i4;
        this.f13532l = str9;
        this.f13533m = i5;
        this.f13534n = i6;
        this.f13535o = str10;
        this.f13536p = i7;
        this.f13537q = str11;
        this.f13538r = i8;
    }

    public final void a(int i2) {
        this.f13536p = i2;
    }

    public final void a(String str) {
        this.f13537q = str;
    }

    public final void b(String str) {
        this.f13532l = str;
    }

    public final void b(int i2) {
        this.f13533m = i2;
    }

    public final void c(int i2) {
        this.f13534n = i2;
    }

    public final void c(String str) {
        this.f13535o = str;
    }

    public final void d(int i2) {
        this.f13531k = i2;
    }

    public final void d(String str) {
        this.f13527g = str;
    }

    public final void e(int i2) {
        this.f13526f = i2;
    }

    public final void e(String str) {
        this.f13528h = str;
    }

    public final void f(String str) {
        this.f13529i = str;
    }

    public final void f(int i2) {
        this.f13530j = i2;
    }

    public final void g(String str) {
        this.f13525e = str;
    }

    public final void h(String str) {
        this.f13523c = str;
    }

    public final void i(String str) {
        this.f13524d = str;
    }

    public final void j(String str) {
        this.f13521a = str;
    }

    public final void k(String str) {
        this.f13522b = str;
    }

    public static String a(List<d> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            d next = it.next();
            String str = next.f13532l;
            if (!TextUtils.isEmpty(str)) {
                String str2 = com.mbridge.msdk.foundation.controller.b.f13362c.get(str);
                StringBuilder sb2 = new StringBuilder("u_stid=");
                if (str2 == null) {
                    str2 = "";
                }
                sb2.append(str2);
                sb2.append(a.i.f11174c);
                sb.append(sb2.toString());
            }
            Iterator<d> it2 = it;
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                sb.append("rid=" + next.f13521a);
                sb.append("&rid_n=" + next.f13522b);
                sb.append("&network_type=" + next.f13536p);
                sb.append("&network_str=" + next.f13537q);
                sb.append("&cid=" + next.f13523c);
                sb.append("&click_type=" + next.f13531k);
                sb.append("&type=" + next.f13530j);
                sb.append("&click_duration=" + next.f13524d);
                sb.append("&key=2000013");
                sb.append("&unit_id=" + next.f13532l);
                sb.append("&last_url=" + next.f13525e);
                sb.append("&content=" + next.f13529i);
                sb.append("&code=" + next.f13526f);
                sb.append("&exception=" + next.f13527g);
                sb.append("&header=" + next.f13528h);
                sb.append("&landing_type=" + next.f13533m);
                sb.append("&link_type=" + next.f13534n);
                sb.append("&click_time=" + next.f13535o + "\n");
            } else {
                sb.append("rid=" + next.f13521a);
                sb.append("&rid_n=" + next.f13522b);
                sb.append("&cid=" + next.f13523c);
                sb.append("&click_type=" + next.f13531k);
                sb.append("&type=" + next.f13530j);
                sb.append("&click_duration=" + next.f13524d);
                sb.append("&key=2000013");
                sb.append("&unit_id=" + next.f13532l);
                sb.append("&last_url=" + next.f13525e);
                sb.append("&content=" + next.f13529i);
                sb.append("&code=" + next.f13526f);
                sb.append("&exception=" + next.f13527g);
                sb.append("&header=" + next.f13528h);
                sb.append("&landing_type=" + next.f13533m);
                sb.append("&link_type=" + next.f13534n);
                sb.append("&click_time=" + next.f13535o + "\n");
            }
            it = it2;
        }
        return sb.toString();
    }

    public static String a(d dVar) {
        if (dVar == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String str = dVar.f13525e;
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            sb.append("rid=" + dVar.f13521a);
            sb.append("&rid_n=" + dVar.f13522b);
            sb.append("&network_type=" + dVar.f13536p);
            sb.append("&network_str=" + dVar.f13537q);
            sb.append("&click_type=" + dVar.f13531k);
            sb.append("&type=" + dVar.f13530j);
            sb.append("&cid=" + dVar.f13523c);
            sb.append("&click_duration=" + dVar.f13524d);
            sb.append("&key=2000012");
            sb.append("&unit_id=" + dVar.f13532l);
            sb.append("&last_url=" + str);
            sb.append("&code=" + dVar.f13526f);
            sb.append("&exception=" + dVar.f13527g);
            sb.append("&landing_type=" + dVar.f13533m);
            sb.append("&link_type=" + dVar.f13534n);
            sb.append("&click_time=" + dVar.f13535o + "\n");
        } else {
            sb.append("rid=" + dVar.f13521a);
            sb.append("&rid_n=" + dVar.f13522b);
            sb.append("&click_type=" + dVar.f13531k);
            sb.append("&type=" + dVar.f13530j);
            sb.append("&cid=" + dVar.f13523c);
            sb.append("&click_duration=" + dVar.f13524d);
            sb.append("&key=2000012");
            sb.append("&unit_id=" + dVar.f13532l);
            sb.append("&last_url=" + str);
            sb.append("&code=" + dVar.f13526f);
            sb.append("&exception=" + dVar.f13527g);
            sb.append("&landing_type=" + dVar.f13533m);
            sb.append("&link_type=" + dVar.f13534n);
            sb.append("&click_time=" + dVar.f13535o + "\n");
        }
        return sb.toString();
    }

    public final String toString() {
        return "ClickTime [campaignId=" + this.f13523c + ", click_duration=" + this.f13524d + ", lastUrl=" + this.f13525e + ", code=" + this.f13526f + ", excepiton=" + this.f13527g + ", header=" + this.f13528h + ", content=" + this.f13529i + ", type=" + this.f13530j + ", click_type=" + this.f13531k + a.i.f11176e;
    }
}
