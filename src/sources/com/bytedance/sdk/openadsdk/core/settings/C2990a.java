package com.bytedance.sdk.openadsdk.core.settings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdSlotSetter.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.a */
/* loaded from: classes2.dex */
public class C2990a {

    /* renamed from: A */
    public int f11839A;

    /* renamed from: B */
    public boolean f11840B;

    /* renamed from: C */
    public boolean f11841C;

    /* renamed from: D */
    public boolean f11842D;

    /* renamed from: E */
    public int f11843E;

    /* renamed from: F */
    public int f11844F;

    /* renamed from: G */
    public boolean f11845G;

    /* renamed from: H */
    public int f11846H;

    /* renamed from: I */
    public int f11847I;

    /* renamed from: J */
    public int f11848J;

    /* renamed from: K */
    public int f11849K;

    /* renamed from: L */
    public long f11850L;

    /* renamed from: M */
    public String f11851M;

    /* renamed from: N */
    public String f11852N;

    /* renamed from: O */
    public List<C2996g> f11853O;

    /* renamed from: P */
    public List<C2996g> f11854P;

    /* renamed from: a */
    public String f11855a;

    /* renamed from: b */
    public int f11856b;

    /* renamed from: c */
    public int f11857c;

    /* renamed from: d */
    public int f11858d;

    /* renamed from: e */
    public int f11859e;

    /* renamed from: f */
    public int f11860f;

    /* renamed from: g */
    public int f11861g;

    /* renamed from: h */
    public int f11862h;

    /* renamed from: i */
    public int f11863i;

    /* renamed from: j */
    public int f11864j;

    /* renamed from: k */
    public int f11865k;

    /* renamed from: l */
    public int f11866l;

    /* renamed from: m */
    public int f11867m;

    /* renamed from: n */
    public int f11868n;

    /* renamed from: o */
    public int f11869o;

    /* renamed from: p */
    public int f11870p;

    /* renamed from: q */
    public int f11871q;

    /* renamed from: r */
    public int f11872r;

    /* renamed from: s */
    public int f11873s;

    /* renamed from: t */
    public boolean f11874t;

    /* renamed from: u */
    public int f11875u;

    /* renamed from: v */
    public List<String> f11876v;

    /* renamed from: w */
    public int f11877w;

    /* renamed from: x */
    public int f11878x;

    /* renamed from: y */
    public int f11879y;

    /* renamed from: z */
    public int f11880z;

    /* renamed from: a */
    private static boolean m16804a(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public C2990a(JSONObject jSONObject) {
        this.f11856b = 1;
        this.f11857c = 1;
        this.f11858d = 2;
        this.f11859e = 1;
        this.f11860f = 100;
        this.f11861g = 0;
        this.f11862h = 2;
        this.f11863i = 1;
        this.f11864j = 3;
        this.f11865k = 30;
        this.f11866l = 1;
        this.f11867m = 1;
        this.f11868n = 2;
        this.f11869o = 1500;
        this.f11870p = 2;
        this.f11871q = -1;
        this.f11872r = 0;
        this.f11873s = 5;
        this.f11874t = false;
        this.f11875u = 0;
        this.f11877w = 2;
        this.f11878x = -1;
        this.f11879y = 0;
        this.f11880z = 0;
        this.f11839A = 5;
        this.f11840B = true;
        this.f11841C = false;
        this.f11842D = false;
        this.f11843E = 0;
        this.f11844F = -1;
        this.f11845G = false;
        this.f11846H = 60000;
        this.f11847I = 2;
        this.f11848J = 1000;
        this.f11849K = 1;
        this.f11853O = new ArrayList();
        this.f11854P = new ArrayList();
        if (jSONObject == null) {
            return;
        }
        this.f11855a = jSONObject.optString("code_id");
        this.f11856b = jSONObject.optInt("auto_play", 1);
        this.f11844F = jSONObject.optInt("endcard_close_time", -1);
        this.f11857c = jSONObject.optInt("voice_control", 1);
        this.f11858d = jSONObject.optInt("rv_preload", 2);
        this.f11859e = jSONObject.optInt("nv_preload", 1);
        this.f11860f = jSONObject.optInt("proportion_watching", 100);
        this.f11861g = jSONObject.optInt("skip_time_displayed", 0);
        this.f11862h = jSONObject.optInt("video_skip_result", 2);
        this.f11863i = jSONObject.optInt("reg_creative_control", 1);
        this.f11864j = jSONObject.optInt("play_bar_show_time", 3);
        int optInt = jSONObject.optInt("rv_skip_time", 30);
        this.f11865k = optInt;
        if (optInt < 0) {
            this.f11865k = 30;
        }
        this.f11866l = jSONObject.optInt("voice_control", 2);
        this.f11867m = jSONObject.optInt("if_show_win", 1);
        this.f11868n = jSONObject.optInt("sp_preload", 2);
        this.f11869o = jSONObject.optInt("stop_time", 1500);
        this.f11870p = jSONObject.optInt("native_playable_delay", 2);
        this.f11871q = jSONObject.optInt("time_out_control", -1);
        this.f11878x = jSONObject.optInt("playable_close_time", -1);
        this.f11872r = jSONObject.optInt("playable_reward_type", 0);
        this.f11875u = jSONObject.optInt("reward_is_callback", 0);
        int optInt2 = jSONObject.optInt("iv_skip_time", 5);
        this.f11873s = optInt2;
        if (optInt2 < 0) {
            this.f11873s = 5;
        }
        m16805a(jSONObject.optJSONArray("parent_tpl_ids"));
        this.f11877w = jSONObject.optInt("slot_type", 2);
        this.f11874t = jSONObject.optBoolean("close_on_click", false);
        this.f11879y = jSONObject.optInt("allow_system_back", 0);
        this.f11880z = jSONObject.optInt("splash_skip_time", 0);
        this.f11839A = jSONObject.optInt("splash_image_count_down_time", 5);
        this.f11841C = jSONObject.optBoolean("splash_count_down_time_off", false);
        this.f11842D = jSONObject.optBoolean("splash_close_on_click", false);
        int optInt3 = jSONObject.optInt("splash_load_strategy", 0);
        this.f11843E = optInt3;
        if (optInt3 < 0 || optInt3 > 1) {
            this.f11843E = 0;
        }
        this.f11840B = jSONObject.optBoolean("allow_mediaview_click", true);
        int optInt4 = jSONObject.optInt("total_time_out", 60000);
        this.f11846H = optInt4;
        if (optInt4 <= 0 || optInt4 > 1800000) {
            this.f11846H = 60000;
        }
        int optInt5 = jSONObject.optInt("req_parallel_num", 2);
        this.f11847I = optInt5;
        if (optInt5 < 1 || optInt5 > 4) {
            this.f11847I = 2;
        }
        this.f11848J = jSONObject.optInt("bidding_token_tmax", 1000);
        int optInt6 = jSONObject.optInt("ad_load_type", 1);
        this.f11849K = optInt6;
        if (optInt6 < 1 || optInt6 > 2) {
            this.f11849K = 1;
        }
        boolean optBoolean = jSONObject.optBoolean("is_mediation", false);
        this.f11845G = optBoolean;
        if (optBoolean) {
            C3004o.m16961aj().mo16870ad();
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
                    arrayList.add(new C2996g(optString, optString2, optInt7, optInt8, optString3, optInt9, i3, optJSONObject2 == null ? "" : optJSONObject2.toString()));
                } else if (optInt8 == 0) {
                    arrayList2.add(new C2996g(optString, optString2, optInt7, optInt8, optString3, optInt9, i3, optJSONObject2 == null ? "" : optJSONObject2.toString()));
                }
            }
            this.f11853O = arrayList;
            this.f11854P = arrayList2;
            Collections.sort(arrayList);
            Collections.sort(this.f11854P);
        }
        if (!m16804a(this.f11857c)) {
            this.f11857c = 1;
        }
        if (!m16804a(this.f11866l)) {
            this.f11866l = 1;
        }
        this.f11850L = jSONObject.optLong("waterfall_id");
        String optString4 = jSONObject.optString("waterfall_version");
        this.f11851M = optString4;
        this.f11852N = optString4;
    }

    public C2990a(String str, int i2) {
        this.f11856b = 1;
        this.f11857c = 1;
        this.f11858d = 2;
        this.f11859e = 1;
        this.f11860f = 100;
        this.f11861g = 0;
        this.f11862h = 2;
        this.f11863i = 1;
        this.f11864j = 3;
        this.f11865k = 30;
        this.f11866l = 1;
        this.f11867m = 1;
        this.f11868n = 2;
        this.f11869o = 1500;
        this.f11870p = 2;
        this.f11871q = -1;
        this.f11872r = 0;
        this.f11873s = 5;
        this.f11874t = false;
        this.f11875u = 0;
        this.f11877w = 2;
        this.f11878x = -1;
        this.f11879y = 0;
        this.f11880z = 0;
        this.f11839A = 5;
        this.f11840B = true;
        this.f11841C = false;
        this.f11842D = false;
        this.f11843E = 0;
        this.f11844F = -1;
        this.f11845G = false;
        this.f11846H = 60000;
        this.f11847I = 2;
        this.f11848J = 1000;
        this.f11849K = 1;
        this.f11853O = new ArrayList();
        this.f11854P = new ArrayList();
        this.f11855a = str;
        this.f11857c = i2;
    }

    /* renamed from: a */
    public void m16805a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        this.f11876v = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                this.f11876v.add(jSONArray.get(i2).toString());
            } catch (Exception unused) {
                return;
            }
        }
    }
}
