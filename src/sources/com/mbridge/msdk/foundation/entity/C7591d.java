package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import java.util.Iterator;
import java.util.List;

/* compiled from: ClickTime.java */
/* renamed from: com.mbridge.msdk.foundation.entity.d */
/* loaded from: classes3.dex */
public final class C7591d {

    /* renamed from: a */
    private String f20347a;

    /* renamed from: b */
    private String f20348b;

    /* renamed from: c */
    private String f20349c;

    /* renamed from: d */
    private String f20350d;

    /* renamed from: e */
    private String f20351e;

    /* renamed from: f */
    private int f20352f;

    /* renamed from: g */
    private String f20353g;

    /* renamed from: h */
    private String f20354h;

    /* renamed from: i */
    private String f20355i;

    /* renamed from: j */
    private int f20356j;

    /* renamed from: k */
    private int f20357k;

    /* renamed from: l */
    private String f20358l;

    /* renamed from: m */
    private int f20359m;

    /* renamed from: n */
    private int f20360n;

    /* renamed from: o */
    private String f20361o;

    /* renamed from: p */
    private int f20362p;

    /* renamed from: q */
    private String f20363q;

    /* renamed from: r */
    private int f20364r;

    public C7591d() {
    }

    public C7591d(String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, int i3, int i4, String str9, int i5, int i6, String str10, int i7, int i8, String str11) {
        this.f20347a = str;
        this.f20348b = str2;
        this.f20349c = str3;
        this.f20350d = str4;
        this.f20351e = str5;
        this.f20352f = i2;
        this.f20353g = str6;
        this.f20354h = str7;
        this.f20355i = str8;
        this.f20356j = i3;
        this.f20357k = i4;
        this.f20358l = str9;
        this.f20359m = i5;
        this.f20360n = i6;
        this.f20361o = str10;
        this.f20362p = i7;
        this.f20363q = str11;
        this.f20364r = i8;
    }

    /* renamed from: a */
    public final void m25445a(int i2) {
        this.f20362p = i2;
    }

    /* renamed from: a */
    public final void m25446a(String str) {
        this.f20363q = str;
    }

    /* renamed from: b */
    public final void m25448b(String str) {
        this.f20358l = str;
    }

    /* renamed from: b */
    public final void m25447b(int i2) {
        this.f20359m = i2;
    }

    /* renamed from: c */
    public final void m25449c(int i2) {
        this.f20360n = i2;
    }

    /* renamed from: c */
    public final void m25450c(String str) {
        this.f20361o = str;
    }

    /* renamed from: d */
    public final void m25451d(int i2) {
        this.f20357k = i2;
    }

    /* renamed from: d */
    public final void m25452d(String str) {
        this.f20353g = str;
    }

    /* renamed from: e */
    public final void m25453e(int i2) {
        this.f20352f = i2;
    }

    /* renamed from: e */
    public final void m25454e(String str) {
        this.f20354h = str;
    }

    /* renamed from: f */
    public final void m25456f(String str) {
        this.f20355i = str;
    }

    /* renamed from: f */
    public final void m25455f(int i2) {
        this.f20356j = i2;
    }

    /* renamed from: g */
    public final void m25457g(String str) {
        this.f20351e = str;
    }

    /* renamed from: h */
    public final void m25458h(String str) {
        this.f20349c = str;
    }

    /* renamed from: i */
    public final void m25459i(String str) {
        this.f20350d = str;
    }

    /* renamed from: j */
    public final void m25460j(String str) {
        this.f20347a = str;
    }

    /* renamed from: k */
    public final void m25461k(String str) {
        this.f20348b = str;
    }

    /* renamed from: a */
    public static String m25444a(List<C7591d> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<C7591d> it = list.iterator();
        while (it.hasNext()) {
            C7591d next = it.next();
            String str = next.f20358l;
            if (!TextUtils.isEmpty(str)) {
                String str2 = C7535b.f20180c.get(str);
                StringBuilder sb2 = new StringBuilder("u_stid=");
                if (str2 == null) {
                    str2 = "";
                }
                sb2.append(str2);
                sb2.append(C7198a.i.f17665c);
                sb.append(sb2.toString());
            }
            Iterator<C7591d> it2 = it;
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                sb.append("rid=" + next.f20347a);
                sb.append("&rid_n=" + next.f20348b);
                sb.append("&network_type=" + next.f20362p);
                sb.append("&network_str=" + next.f20363q);
                sb.append("&cid=" + next.f20349c);
                sb.append("&click_type=" + next.f20357k);
                sb.append("&type=" + next.f20356j);
                sb.append("&click_duration=" + next.f20350d);
                sb.append("&key=2000013");
                sb.append("&unit_id=" + next.f20358l);
                sb.append("&last_url=" + next.f20351e);
                sb.append("&content=" + next.f20355i);
                sb.append("&code=" + next.f20352f);
                sb.append("&exception=" + next.f20353g);
                sb.append("&header=" + next.f20354h);
                sb.append("&landing_type=" + next.f20359m);
                sb.append("&link_type=" + next.f20360n);
                sb.append("&click_time=" + next.f20361o + "\n");
            } else {
                sb.append("rid=" + next.f20347a);
                sb.append("&rid_n=" + next.f20348b);
                sb.append("&cid=" + next.f20349c);
                sb.append("&click_type=" + next.f20357k);
                sb.append("&type=" + next.f20356j);
                sb.append("&click_duration=" + next.f20350d);
                sb.append("&key=2000013");
                sb.append("&unit_id=" + next.f20358l);
                sb.append("&last_url=" + next.f20351e);
                sb.append("&content=" + next.f20355i);
                sb.append("&code=" + next.f20352f);
                sb.append("&exception=" + next.f20353g);
                sb.append("&header=" + next.f20354h);
                sb.append("&landing_type=" + next.f20359m);
                sb.append("&link_type=" + next.f20360n);
                sb.append("&click_time=" + next.f20361o + "\n");
            }
            it = it2;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m25443a(C7591d c7591d) {
        if (c7591d == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String str = c7591d.f20351e;
        if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            sb.append("rid=" + c7591d.f20347a);
            sb.append("&rid_n=" + c7591d.f20348b);
            sb.append("&network_type=" + c7591d.f20362p);
            sb.append("&network_str=" + c7591d.f20363q);
            sb.append("&click_type=" + c7591d.f20357k);
            sb.append("&type=" + c7591d.f20356j);
            sb.append("&cid=" + c7591d.f20349c);
            sb.append("&click_duration=" + c7591d.f20350d);
            sb.append("&key=2000012");
            sb.append("&unit_id=" + c7591d.f20358l);
            sb.append("&last_url=" + str);
            sb.append("&code=" + c7591d.f20352f);
            sb.append("&exception=" + c7591d.f20353g);
            sb.append("&landing_type=" + c7591d.f20359m);
            sb.append("&link_type=" + c7591d.f20360n);
            sb.append("&click_time=" + c7591d.f20361o + "\n");
        } else {
            sb.append("rid=" + c7591d.f20347a);
            sb.append("&rid_n=" + c7591d.f20348b);
            sb.append("&click_type=" + c7591d.f20357k);
            sb.append("&type=" + c7591d.f20356j);
            sb.append("&cid=" + c7591d.f20349c);
            sb.append("&click_duration=" + c7591d.f20350d);
            sb.append("&key=2000012");
            sb.append("&unit_id=" + c7591d.f20358l);
            sb.append("&last_url=" + str);
            sb.append("&code=" + c7591d.f20352f);
            sb.append("&exception=" + c7591d.f20353g);
            sb.append("&landing_type=" + c7591d.f20359m);
            sb.append("&link_type=" + c7591d.f20360n);
            sb.append("&click_time=" + c7591d.f20361o + "\n");
        }
        return sb.toString();
    }

    public final String toString() {
        return "ClickTime [campaignId=" + this.f20349c + ", click_duration=" + this.f20350d + ", lastUrl=" + this.f20351e + ", code=" + this.f20352f + ", excepiton=" + this.f20353g + ", header=" + this.f20354h + ", content=" + this.f20355i + ", type=" + this.f20356j + ", click_type=" + this.f20357k + C7198a.i.f17669e;
    }
}
