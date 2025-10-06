package com.bykv.vk.openvk.component.video.api.c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* compiled from: VideoInfo.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private int f1688a;

    /* renamed from: b, reason: collision with root package name */
    private int f1689b;

    /* renamed from: c, reason: collision with root package name */
    private long f1690c;

    /* renamed from: d, reason: collision with root package name */
    private double f1691d;

    /* renamed from: e, reason: collision with root package name */
    private String f1692e;

    /* renamed from: f, reason: collision with root package name */
    private String f1693f;

    /* renamed from: g, reason: collision with root package name */
    private String f1694g;

    /* renamed from: h, reason: collision with root package name */
    private String f1695h;

    /* renamed from: i, reason: collision with root package name */
    private String f1696i;

    /* renamed from: j, reason: collision with root package name */
    private String f1697j;

    /* renamed from: k, reason: collision with root package name */
    private double f1698k;

    /* renamed from: l, reason: collision with root package name */
    private int f1699l;

    /* renamed from: m, reason: collision with root package name */
    private int f1700m;

    /* renamed from: n, reason: collision with root package name */
    private float f1701n = -1.0f;

    /* renamed from: o, reason: collision with root package name */
    private int f1702o = 0;

    /* renamed from: p, reason: collision with root package name */
    private int f1703p = 0;

    /* renamed from: q, reason: collision with root package name */
    private int f1704q = 0;

    /* renamed from: r, reason: collision with root package name */
    private int f1705r = 0;

    /* renamed from: s, reason: collision with root package name */
    private int f1706s = 307200;
    private int t = 1;

    public int a() {
        return this.f1699l;
    }

    public void a(int i2) {
        this.f1699l = i2;
    }

    public int b() {
        return this.f1688a;
    }

    public void b(int i2) {
        this.f1688a = i2;
    }

    public int c() {
        return this.f1689b;
    }

    public void c(int i2) {
        this.f1689b = i2;
    }

    public int d() {
        return this.f1700m;
    }

    public void d(int i2) {
        this.f1700m = i2;
    }

    public long e() {
        return this.f1690c;
    }

    public void a(long j2) {
        this.f1690c = j2;
    }

    public double f() {
        return this.f1691d;
    }

    public void a(double d2) {
        this.f1691d = d2;
    }

    public double g() {
        return this.f1698k;
    }

    public float h() {
        return this.f1701n;
    }

    public String i() {
        return this.f1692e;
    }

    public void a(String str) {
        this.f1692e = str;
    }

    public String j() {
        return this.f1693f;
    }

    public void b(String str) {
        this.f1693f = str;
    }

    public String k() {
        return this.f1694g;
    }

    public void c(String str) {
        this.f1694g = str;
    }

    public String l() {
        return this.f1695h;
    }

    public void d(String str) {
        this.f1695h = str;
    }

    public String m() {
        return this.f1696i;
    }

    public void e(String str) {
        this.f1696i = str;
    }

    public String n() {
        if (TextUtils.isEmpty(this.f1697j)) {
            this.f1697j = com.bykv.vk.openvk.component.video.api.f.b.a(this.f1694g);
        }
        return this.f1697j;
    }

    public void f(String str) {
        this.f1697j = str;
    }

    public int o() {
        if (this.f1706s < 0) {
            this.f1706s = 307200;
        }
        long j2 = this.f1706s;
        long j3 = this.f1690c;
        if (j2 > j3) {
            this.f1706s = (int) j3;
        }
        return this.f1706s;
    }

    public void e(int i2) {
        this.f1706s = i2;
    }

    public int p() {
        return this.f1704q;
    }

    public void f(int i2) {
        this.f1704q = i2;
    }

    public int q() {
        return this.f1705r;
    }

    public void g(int i2) {
        this.f1705r = i2;
    }

    public JSONObject r() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cover_height", b());
            jSONObject.put("cover_url", j());
            jSONObject.put("cover_width", c());
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, l());
            jSONObject.put("file_hash", n());
            jSONObject.put("resolution", i());
            jSONObject.put("size", e());
            jSONObject.put("video_duration", f());
            jSONObject.put(CampaignEx.JSON_KEY_VIDEO_URL, k());
            jSONObject.put("playable_download_url", m());
            jSONObject.put("if_playable_loading_show", s());
            jSONObject.put("remove_loading_page_type", t());
            jSONObject.put("fallback_endcard_judge", a());
            jSONObject.put("video_preload_size", o());
            jSONObject.put("reward_video_cached_type", p());
            jSONObject.put("execute_cached_type", q());
            jSONObject.put("endcard_render", d());
            jSONObject.put("replay_time", w());
            jSONObject.put("play_speed_ratio", h());
            if (g() > 0.0d) {
                jSONObject.put("start", g());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int s() {
        return this.f1702o;
    }

    public void h(int i2) {
        this.f1702o = i2;
    }

    public int t() {
        return this.f1703p;
    }

    public void i(int i2) {
        this.f1703p = i2;
    }

    public boolean u() {
        return this.f1705r == 1;
    }

    public boolean v() {
        return this.f1704q == 0;
    }

    public void j(int i2) {
        this.t = Math.min(4, Math.max(1, i2));
    }

    public int w() {
        return this.t;
    }
}
