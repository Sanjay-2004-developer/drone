package com.bykv.p106vk.openvk.component.video.api.p123c;

import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1934b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* compiled from: VideoInfo.java */
/* renamed from: com.bykv.vk.openvk.component.video.api.c.b */
/* loaded from: classes.dex */
public class C1926b {

    /* renamed from: a */
    private int f6149a;

    /* renamed from: b */
    private int f6150b;

    /* renamed from: c */
    private long f6151c;

    /* renamed from: d */
    private double f6152d;

    /* renamed from: e */
    private String f6153e;

    /* renamed from: f */
    private String f6154f;

    /* renamed from: g */
    private String f6155g;

    /* renamed from: h */
    private String f6156h;

    /* renamed from: i */
    private String f6157i;

    /* renamed from: j */
    private String f6158j;

    /* renamed from: k */
    private double f6159k;

    /* renamed from: l */
    private int f6160l;

    /* renamed from: m */
    private int f6161m;

    /* renamed from: n */
    private float f6162n = -1.0f;

    /* renamed from: o */
    private int f6163o = 0;

    /* renamed from: p */
    private int f6164p = 0;

    /* renamed from: q */
    private int f6165q = 0;

    /* renamed from: r */
    private int f6166r = 0;

    /* renamed from: s */
    private int f6167s = 307200;

    /* renamed from: t */
    private int f6168t = 1;

    /* renamed from: a */
    public int m10537a() {
        return this.f6160l;
    }

    /* renamed from: a */
    public void m10539a(int i2) {
        this.f6160l = i2;
    }

    /* renamed from: b */
    public int m10542b() {
        return this.f6149a;
    }

    /* renamed from: b */
    public void m10543b(int i2) {
        this.f6149a = i2;
    }

    /* renamed from: c */
    public int m10545c() {
        return this.f6150b;
    }

    /* renamed from: c */
    public void m10546c(int i2) {
        this.f6150b = i2;
    }

    /* renamed from: d */
    public int m10548d() {
        return this.f6161m;
    }

    /* renamed from: d */
    public void m10549d(int i2) {
        this.f6161m = i2;
    }

    /* renamed from: e */
    public long m10551e() {
        return this.f6151c;
    }

    /* renamed from: a */
    public void m10540a(long j2) {
        this.f6151c = j2;
    }

    /* renamed from: f */
    public double m10554f() {
        return this.f6152d;
    }

    /* renamed from: a */
    public void m10538a(double d2) {
        this.f6152d = d2;
    }

    /* renamed from: g */
    public double m10557g() {
        return this.f6159k;
    }

    /* renamed from: h */
    public float m10559h() {
        return this.f6162n;
    }

    /* renamed from: i */
    public String m10561i() {
        return this.f6153e;
    }

    /* renamed from: a */
    public void m10541a(String str) {
        this.f6153e = str;
    }

    /* renamed from: j */
    public String m10563j() {
        return this.f6154f;
    }

    /* renamed from: b */
    public void m10544b(String str) {
        this.f6154f = str;
    }

    /* renamed from: k */
    public String m10565k() {
        return this.f6155g;
    }

    /* renamed from: c */
    public void m10547c(String str) {
        this.f6155g = str;
    }

    /* renamed from: l */
    public String m10566l() {
        return this.f6156h;
    }

    /* renamed from: d */
    public void m10550d(String str) {
        this.f6156h = str;
    }

    /* renamed from: m */
    public String m10567m() {
        return this.f6157i;
    }

    /* renamed from: e */
    public void m10553e(String str) {
        this.f6157i = str;
    }

    /* renamed from: n */
    public String m10568n() {
        if (TextUtils.isEmpty(this.f6158j)) {
            this.f6158j = C1934b.m10683a(this.f6155g);
        }
        return this.f6158j;
    }

    /* renamed from: f */
    public void m10556f(String str) {
        this.f6158j = str;
    }

    /* renamed from: o */
    public int m10569o() {
        if (this.f6167s < 0) {
            this.f6167s = 307200;
        }
        long j2 = this.f6167s;
        long j3 = this.f6151c;
        if (j2 > j3) {
            this.f6167s = (int) j3;
        }
        return this.f6167s;
    }

    /* renamed from: e */
    public void m10552e(int i2) {
        this.f6167s = i2;
    }

    /* renamed from: p */
    public int m10570p() {
        return this.f6165q;
    }

    /* renamed from: f */
    public void m10555f(int i2) {
        this.f6165q = i2;
    }

    /* renamed from: q */
    public int m10571q() {
        return this.f6166r;
    }

    /* renamed from: g */
    public void m10558g(int i2) {
        this.f6166r = i2;
    }

    /* renamed from: r */
    public JSONObject m10572r() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", m10542b());
            jSONObject.put("cover_url", m10563j());
            jSONObject.put("cover_width", m10545c());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, m10566l());
            jSONObject.put("file_hash", m10568n());
            jSONObject.put("resolution", m10561i());
            jSONObject.put("size", m10551e());
            jSONObject.put("video_duration", m10554f());
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, m10565k());
            jSONObject.put("playable_download_url", m10567m());
            jSONObject.put("if_playable_loading_show", m10573s());
            jSONObject.put("remove_loading_page_type", m10574t());
            jSONObject.put("fallback_endcard_judge", m10537a());
            jSONObject.put("video_preload_size", m10569o());
            jSONObject.put("reward_video_cached_type", m10570p());
            jSONObject.put("execute_cached_type", m10571q());
            jSONObject.put("endcard_render", m10548d());
            jSONObject.put("replay_time", m10577w());
            jSONObject.put("play_speed_ratio", m10559h());
            if (m10557g() > 0.0d) {
                jSONObject.put("start", m10557g());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: s */
    public int m10573s() {
        return this.f6163o;
    }

    /* renamed from: h */
    public void m10560h(int i2) {
        this.f6163o = i2;
    }

    /* renamed from: t */
    public int m10574t() {
        return this.f6164p;
    }

    /* renamed from: i */
    public void m10562i(int i2) {
        this.f6164p = i2;
    }

    /* renamed from: u */
    public boolean m10575u() {
        return this.f6166r == 1;
    }

    /* renamed from: v */
    public boolean m10576v() {
        return this.f6165q == 0;
    }

    /* renamed from: j */
    public void m10564j(int i2) {
        this.f6168t = Math.min(4, Math.max(1, i2));
    }

    /* renamed from: w */
    public int m10577w() {
        return this.f6168t;
    }
}
