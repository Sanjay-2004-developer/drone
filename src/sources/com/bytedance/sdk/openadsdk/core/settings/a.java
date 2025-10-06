package com.bytedance.sdk.openadsdk.core.settings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdSlotSetter.java */
/* loaded from: classes2.dex */
public class a {
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public int K;
    public long L;
    public String M;
    public String N;
    public List<g> O;
    public List<g> P;

    /* renamed from: a, reason: collision with root package name */
    public String f6732a;

    /* renamed from: b, reason: collision with root package name */
    public int f6733b;

    /* renamed from: c, reason: collision with root package name */
    public int f6734c;

    /* renamed from: d, reason: collision with root package name */
    public int f6735d;

    /* renamed from: e, reason: collision with root package name */
    public int f6736e;

    /* renamed from: f, reason: collision with root package name */
    public int f6737f;

    /* renamed from: g, reason: collision with root package name */
    public int f6738g;

    /* renamed from: h, reason: collision with root package name */
    public int f6739h;

    /* renamed from: i, reason: collision with root package name */
    public int f6740i;

    /* renamed from: j, reason: collision with root package name */
    public int f6741j;

    /* renamed from: k, reason: collision with root package name */
    public int f6742k;

    /* renamed from: l, reason: collision with root package name */
    public int f6743l;

    /* renamed from: m, reason: collision with root package name */
    public int f6744m;

    /* renamed from: n, reason: collision with root package name */
    public int f6745n;

    /* renamed from: o, reason: collision with root package name */
    public int f6746o;

    /* renamed from: p, reason: collision with root package name */
    public int f6747p;

    /* renamed from: q, reason: collision with root package name */
    public int f6748q;

    /* renamed from: r, reason: collision with root package name */
    public int f6749r;

    /* renamed from: s, reason: collision with root package name */
    public int f6750s;
    public boolean t;
    public int u;
    public List<String> v;
    public int w;
    public int x;
    public int y;
    public int z;

    private static boolean a(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public a(JSONObject jSONObject) {
        this.f6733b = 1;
        this.f6734c = 1;
        this.f6735d = 2;
        this.f6736e = 1;
        this.f6737f = 100;
        this.f6738g = 0;
        this.f6739h = 2;
        this.f6740i = 1;
        this.f6741j = 3;
        this.f6742k = 30;
        this.f6743l = 1;
        this.f6744m = 1;
        this.f6745n = 2;
        this.f6746o = 1500;
        this.f6747p = 2;
        this.f6748q = -1;
        this.f6749r = 0;
        this.f6750s = 5;
        this.t = false;
        this.u = 0;
        this.w = 2;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = 5;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.F = -1;
        this.G = false;
        this.H = 60000;
        this.I = 2;
        this.J = 1000;
        this.K = 1;
        this.O = new ArrayList();
        this.P = new ArrayList();
        if (jSONObject == null) {
            return;
        }
        this.f6732a = jSONObject.optString("code_id");
        this.f6733b = jSONObject.optInt("auto_play", 1);
        this.F = jSONObject.optInt("endcard_close_time", -1);
        this.f6734c = jSONObject.optInt("voice_control", 1);
        this.f6735d = jSONObject.optInt("rv_preload", 2);
        this.f6736e = jSONObject.optInt("nv_preload", 1);
        this.f6737f = jSONObject.optInt("proportion_watching", 100);
        this.f6738g = jSONObject.optInt("skip_time_displayed", 0);
        this.f6739h = jSONObject.optInt("video_skip_result", 2);
        this.f6740i = jSONObject.optInt("reg_creative_control", 1);
        this.f6741j = jSONObject.optInt("play_bar_show_time", 3);
        int optInt = jSONObject.optInt("rv_skip_time", 30);
        this.f6742k = optInt;
        if (optInt < 0) {
            this.f6742k = 30;
        }
        this.f6743l = jSONObject.optInt("voice_control", 2);
        this.f6744m = jSONObject.optInt("if_show_win", 1);
        this.f6745n = jSONObject.optInt("sp_preload", 2);
        this.f6746o = jSONObject.optInt("stop_time", 1500);
        this.f6747p = jSONObject.optInt("native_playable_delay", 2);
        this.f6748q = jSONObject.optInt("time_out_control", -1);
        this.x = jSONObject.optInt("playable_close_time", -1);
        this.f6749r = jSONObject.optInt("playable_reward_type", 0);
        this.u = jSONObject.optInt("reward_is_callback", 0);
        int optInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.f6750s = optInt2;
        if (optInt2 < 0) {
            this.f6750s = 5;
        }
        a(jSONObject.optJSONArray("parent_tpl_ids"));
        this.w = jSONObject.optInt("slot_type", 2);
        this.t = jSONObject.optBoolean("close_on_click", false);
        this.y = jSONObject.optInt("allow_system_back", 0);
        this.z = jSONObject.optInt("splash_skip_time", 0);
        this.A = jSONObject.optInt("splash_image_count_down_time", 5);
        this.C = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.D = jSONObject.optBoolean("splash_close_on_click", false);
        int optInt3 = jSONObject.optInt("splash_load_strategy", 0);
        this.E = optInt3;
        if (optInt3 < 0 || optInt3 > 1) {
            this.E = 0;
        }
        this.B = jSONObject.optBoolean("allow_mediaview_click", true);
        int optInt4 = jSONObject.optInt("total_time_out", 60000);
        this.H = optInt4;
        if (optInt4 <= 0 || optInt4 > 1800000) {
            this.H = 60000;
        }
        int optInt5 = jSONObject.optInt("req_parallel_num", 2);
        this.I = optInt5;
        if (optInt5 < 1 || optInt5 > 4) {
            this.I = 2;
        }
        this.J = jSONObject.optInt("bidding_token_tmax", 1000);
        int optInt6 = jSONObject.optInt("ad_load_type", 1);
        this.K = optInt6;
        if (optInt6 < 1 || optInt6 > 2) {
            this.K = 1;
        }
        boolean optBoolean = jSONObject.optBoolean("is_mediation", false);
        this.G = optBoolean;
        if (optBoolean) {
            o.aj().ad();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("mediation_config");
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                String optString = optJSONObject.optString("adn_name");
                String optString2 = optJSONObject.optString("adn_slot_id");
                int optInt7 = optJSONObject.optInt("ad_expired_time", 3600000);
                int optInt8 = optJSONObject.optInt("req_bidding_type", 2);
                String optString3 = optJSONObject.optString("rit_cpm");
                int optInt9 = optJSONObject.optInt("show_sort");
                int optInt10 = optJSONObject.optInt("layer_time_out", 2000);
                int i3 = (optInt10 <= 0 || optInt10 > 60000) ? 2000 : optInt10;
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("server_params");
                if (optInt8 == 2) {
                    arrayList.add(new g(optString, optString2, optInt7, optInt8, optString3, optInt9, i3, optJSONObject2 == null ? "" : optJSONObject2.toString()));
                } else if (optInt8 == 0) {
                    arrayList2.add(new g(optString, optString2, optInt7, optInt8, optString3, optInt9, i3, optJSONObject2 == null ? "" : optJSONObject2.toString()));
                }
            }
            this.O = arrayList;
            this.P = arrayList2;
            Collections.sort(arrayList);
            Collections.sort(this.P);
        }
        if (!a(this.f6734c)) {
            this.f6734c = 1;
        }
        if (!a(this.f6743l)) {
            this.f6743l = 1;
        }
        this.L = jSONObject.optLong("waterfall_id");
        String optString4 = jSONObject.optString("waterfall_version");
        this.M = optString4;
        this.N = optString4;
    }

    public a(String str, int i2) {
        this.f6733b = 1;
        this.f6734c = 1;
        this.f6735d = 2;
        this.f6736e = 1;
        this.f6737f = 100;
        this.f6738g = 0;
        this.f6739h = 2;
        this.f6740i = 1;
        this.f6741j = 3;
        this.f6742k = 30;
        this.f6743l = 1;
        this.f6744m = 1;
        this.f6745n = 2;
        this.f6746o = 1500;
        this.f6747p = 2;
        this.f6748q = -1;
        this.f6749r = 0;
        this.f6750s = 5;
        this.t = false;
        this.u = 0;
        this.w = 2;
        this.x = -1;
        this.y = 0;
        this.z = 0;
        this.A = 5;
        this.B = true;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.F = -1;
        this.G = false;
        this.H = 60000;
        this.I = 2;
        this.J = 1000;
        this.K = 1;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.f6732a = str;
        this.f6734c = i2;
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.v = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                this.v.add(jSONArray.get(i2).toString());
            } catch (Exception unused) {
                return;
            }
        }
    }
}
