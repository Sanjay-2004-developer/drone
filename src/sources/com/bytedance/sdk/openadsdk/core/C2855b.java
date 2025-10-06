package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2929b;
import com.bytedance.sdk.openadsdk.core.model.C2930c;
import com.bytedance.sdk.openadsdk.core.model.C2931d;
import com.bytedance.sdk.openadsdk.core.model.C2937j;
import com.bytedance.sdk.openadsdk.core.model.C2938k;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2943p;
import com.bytedance.sdk.openadsdk.core.model.C2946s;
import com.bytedance.sdk.openadsdk.core.p246g.C2898a;
import com.bytedance.sdk.openadsdk.core.p246g.C2906b;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.AbstractC2905b;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.p248a.C2904e;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a;
import com.bytedance.sdk.openadsdk.p264j.p265a.C3093b;
import com.bytedance.sdk.openadsdk.p264j.p265a.InterfaceC3092a;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdInfoFactory.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.b */
/* loaded from: classes2.dex */
public class C2855b {
    /* renamed from: a */
    public static Pair<C2928a, ArrayList<Integer>> m15445a(JSONObject jSONObject, AdSlot adSlot, C2946s c2946s, C2929b c2929b) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C2928a c2928a = new C2928a();
            c2928a.m15980a(jSONObject.optString("request_id"));
            c2928a.m15975a(jSONObject.optInt("ret"));
            c2928a.m15985b(jSONObject.optString("message"));
            String optString = jSONObject.optString("gdid_encrypted");
            if (jSONObject.has("choose_ui_data")) {
                c2928a.m15982a(jSONObject.optJSONObject("choose_ui_data"));
                c2928a.m15983a(true);
            }
            String optString2 = jSONObject.optString("auction_price");
            if (c2928a.m15984b() != 0) {
                return null;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                while (i2 < optJSONArray.length()) {
                    AbstractC2944q m15448a = m15448a(optJSONArray.optJSONObject(i2), adSlot, c2946s);
                    int m15442a = m15442a(m15448a);
                    if (m15442a != 200) {
                        arrayList.add(Integer.valueOf(m15442a));
                    } else {
                        m15448a.mo16382i(optString2);
                        if (!TextUtils.isEmpty(optString)) {
                            m15448a.mo16430y(optString);
                        }
                        c2928a.m15979a(m15448a);
                    }
                    i2++;
                }
                i2 = length;
            }
            m15449a(i2, c2928a, (ArrayList<Integer>) arrayList, c2929b);
            return new Pair<>(c2928a, arrayList);
        } catch (Throwable th) {
            C2528l.m13490e("AdInfoFactory", th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static void m15449a(int i2, final C2928a c2928a, final ArrayList<Integer> arrayList, final C2929b c2929b) {
        if (c2928a == null || i2 < 2) {
            return;
        }
        final int size = i2 - (c2928a.m15986c() != null ? c2928a.m15986c().size() : 0);
        final boolean z = c2928a.m15991g() && c2928a.m15992h() == null;
        if (size > 0 || z) {
            C3095b.m17787a();
            C3095b.m17790a("choose_ad_parsing_error", false, new InterfaceC3091a() { // from class: com.bytedance.sdk.openadsdk.core.b.1
                @Override // com.bytedance.sdk.openadsdk.p264j.InterfaceC3091a
                public InterfaceC3092a getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", C2928a.this.m15974a());
                    jSONObject.put("material_error", size);
                    jSONObject.put("choose_ui_error", z ? 1 : 0);
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) arrayList).toString());
                    }
                    C2929b c2929b2 = c2929b;
                    if (c2929b2 != null) {
                        jSONObject.put("server_res_str", c2929b2.m16002a());
                    }
                    return C3093b.m17751b().m17755a("choose_ad_parsing_error").m17757b(jSONObject.toString());
                }
            });
        }
    }

    /* renamed from: a */
    public static AbstractC2944q m15447a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return m15448a(jSONObject, (AdSlot) null, (C2946s) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0561, code lost:
    
        if (r13.optBoolean("is_html", false) != false) goto L145;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.bytedance.sdk.openadsdk.core.model.AbstractC2944q m15448a(org.json.JSONObject r13, com.bytedance.sdk.openadsdk.AdSlot r14, com.bytedance.sdk.openadsdk.core.model.C2946s r15) {
        /*
            Method dump skipped, instructions count: 1588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.C2855b.m15448a(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.s):com.bytedance.sdk.openadsdk.core.model.q");
    }

    /* renamed from: a */
    private static void m15451a(AbstractC2944q abstractC2944q, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            C2703c.m14240b(abstractC2944q, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private static void m15452a(final AbstractC2944q abstractC2944q, final String str, final C2898a c2898a, final long j2, final AbstractC2905b.a aVar) {
        C2703c.m14204a(new AbstractRunnableC2513h("vast_parser") { // from class: com.bytedance.sdk.openadsdk.core.b.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    C2898a c2898a2 = c2898a;
                    String str2 = "load_vast_fail";
                    if (c2898a2 != null) {
                        if (!TextUtils.isEmpty(c2898a2.m15702i()) && !TextUtils.isEmpty(c2898a.m15697f()) && c2898a.m15701h() > 0.0d) {
                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - j2);
                            AbstractC2905b.a aVar2 = aVar;
                            if (aVar2 != null) {
                                jSONObject.put("wrapper_count", aVar2.f11019b);
                                jSONObject.put("impression_links_null", aVar.f11020c);
                            }
                            str2 = "load_vast_success";
                        }
                        jSONObject.put("reason_code", -3);
                        jSONObject.put("error_code", -3);
                    } else {
                        jSONObject.put("reason_code", -2);
                        AbstractC2905b.a aVar3 = aVar;
                        if (aVar3 != null) {
                            jSONObject.put("error_code", aVar3.f11018a);
                        }
                    }
                    C2703c.m14240b(abstractC2944q, str, str2, jSONObject);
                    C2898a c2898a3 = c2898a;
                    if (c2898a3 == null || c2898a3.m15688b() == null || !TextUtils.isEmpty(c2898a.m15688b().m15782f())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_code", 1000);
                        jSONObject2.put("description", "1000:Image url is null");
                    } catch (Throwable unused) {
                    }
                    C2703c.m14240b(abstractC2944q, str, "load_vast_icon_fail", jSONObject2);
                    c2898a.m15683a((C2906b) null);
                } catch (Exception unused2) {
                }
            }
        });
    }

    /* renamed from: a */
    private static Pair<C2898a, AbstractC2905b.a> m15444a(String str, int i2, int i3) {
        int i4;
        int i5;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i3 == 1 || i3 == 5) {
            i4 = 0;
            i5 = 0;
        } else {
            i4 = C3165ad.m18382c(C2985o.m16723a());
            i5 = C3165ad.m18387d(C2985o.m16723a());
            if (i2 == 2) {
                i5 = i4;
                i4 = i5;
            }
        }
        C2904e c2904e = new C2904e(C2985o.m16723a(), i4, i5);
        return new Pair<>(c2904e.mo15732a(str, new ArrayList()), c2904e.f11017f);
    }

    /* renamed from: a */
    private static void m15450a(C2898a c2898a, AbstractC2944q abstractC2944q) {
        c2898a.m15685a(abstractC2944q);
        int mo16238M = abstractC2944q.mo16238M();
        if (mo16238M != 2 && mo16238M != 3) {
            abstractC2944q.mo16408r(2);
        }
        abstractC2944q.mo16362d(1);
        abstractC2944q.mo16261a(c2898a);
        if (!TextUtils.isEmpty(c2898a.m15693d())) {
            abstractC2944q.mo16397n(c2898a.m15693d());
        }
        if (!TextUtils.isEmpty(c2898a.m15695e())) {
            abstractC2944q.mo16400o(c2898a.m15695e());
        }
        abstractC2944q.mo16391l(c2898a.m15697f());
        abstractC2944q.mo16262a((C2930c) null);
        C1926b mo16236K = abstractC2944q.mo16236K();
        if (mo16236K == null) {
            mo16236K = new C1926b();
        }
        mo16236K.m10547c(c2898a.m15699g());
        mo16236K.m10538a(c2898a.m15701h());
        mo16236K.m10556f((String) null);
        mo16236K.m10544b((String) null);
        mo16236K.m10550d((String) null);
        abstractC2944q.mo16258a(mo16236K);
        if (c2898a.m15688b() != null && !TextUtils.isEmpty(c2898a.m15688b().m15781e())) {
            C2941n c2941n = new C2941n();
            c2941n.m16135a(c2898a.m15688b().m15781e());
            c2941n.m16134a(c2898a.m15688b().m15777b());
            c2941n.m16138b(c2898a.m15688b().m15779c());
            abstractC2944q.mo16268a(c2941n);
            return;
        }
        if (abstractC2944q.mo16239N() == null) {
            C2941n c2941n2 = new C2941n();
            c2941n2.m16135a("https://sf16-fe-tos-sg.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/2023620white.jpeg");
            c2941n2.m16134a(98);
            c2941n2.m16138b(98);
            abstractC2944q.mo16268a(c2941n2);
        }
    }

    /* renamed from: b */
    private static C2931d m15453b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("splash_clickarea", 2);
        int optInt2 = jSONObject.optInt("splash_layout_id", 1);
        long optLong = jSONObject.optLong("load_wait_time", 0L);
        long j2 = optLong >= 0 ? optLong : 0L;
        C2931d c2931d = new C2931d();
        c2931d.m16026a(optInt);
        c2931d.m16029b(optInt2);
        c2931d.m16027a(j2);
        return c2931d;
    }

    /* renamed from: c */
    private static AdSlot m15455c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("mCodeId", "");
        int optInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int optInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float optDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float optDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int optInt3 = jSONObject.optInt("mAdCount", 6);
        boolean optBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String optString2 = jSONObject.optString("mRewardName", "");
        int optInt4 = jSONObject.optInt("mRewardAmount", 0);
        String optString3 = jSONObject.optString("mMediaExtra", "");
        String optString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int optInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean optBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean optBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String optString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(optString).setImageAcceptedSize(optInt, optInt2).setExpressViewAcceptedSize(optDouble, optDouble2).setAdCount(optInt3).setSupportDeepLink(optBoolean).setRewardName(optString2).setRewardAmount(optInt4).setMediaExtra(optString3).setUserID(optString4).setNativeAdType(optInt5).setIsAutoPlay(optBoolean2).isExpressAd(optBoolean3).withBid(optString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    /* renamed from: d */
    private static FilterWord m15456d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray optJSONArray = jSONObject.optJSONArray("options");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    FilterWord m15456d = m15456d(optJSONArray.optJSONObject(i2));
                    if (m15456d != null && m15456d.isValid()) {
                        filterWord.addOption(m15456d);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: e */
    private static C2930c m15457e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C2930c c2930c = new C2930c();
        c2930c.m16018b(jSONObject.optString("app_name"));
        c2930c.m16020c(jSONObject.optString("package_name"));
        c2930c.m16015a(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        c2930c.m16013a(jSONObject.optDouble("score", -1.0d));
        c2930c.m16014a(jSONObject.optInt("comment_num", -1));
        c2930c.m16017b(jSONObject.optInt(CampaignEx.JSON_KEY_APP_SIZE, 0));
        return c2930c;
    }

    /* renamed from: f */
    private static C2943p m15458f(JSONObject jSONObject) {
        C2943p c2943p = new C2943p();
        if (jSONObject == null) {
            c2943p.m16198a(10L);
            c2943p.m16201b(20L);
            c2943p.m16199a("");
            return c2943p;
        }
        c2943p.m16198a(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        c2943p.m16201b(jSONObject.optLong("straight_lp_showtime", 20L));
        c2943p.m16199a(jSONObject.optString("loading_text", ""));
        return c2943p;
    }

    /* renamed from: g */
    private static C2938k m15459g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C2938k c2938k = new C2938k();
        c2938k.m16094a(jSONObject.optInt("if_send_click", 0));
        return c2938k;
    }

    /* renamed from: h */
    private static C2937j m15460h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C2937j c2937j = new C2937j();
        c2937j.m16088a(jSONObject.optString("deeplink_url"));
        c2937j.m16090b(jSONObject.optString("fallback_url"));
        c2937j.m16087a(jSONObject.optInt("fallback_type"));
        return c2937j;
    }

    /* renamed from: a */
    private static C1926b m15446a(JSONObject jSONObject, AbstractC2944q abstractC2944q) {
        if (jSONObject == null) {
            return null;
        }
        C1926b c1926b = new C1926b();
        c1926b.m10543b(jSONObject.optInt("cover_height"));
        c1926b.m10546c(jSONObject.optInt("cover_width"));
        c1926b.m10541a(jSONObject.optString("resolution"));
        c1926b.m10540a(jSONObject.optLong("size"));
        double optDouble = jSONObject.optDouble("video_duration", 0.0d);
        c1926b.m10538a(optDouble);
        int optInt = jSONObject.optInt("replay_time", 1);
        if (optDouble > 15.0d || abstractC2944q.mo16416u() == 1 || !AbstractC2944q.m16212c(abstractC2944q)) {
            optInt = 1;
        }
        c1926b.m10564j(optInt);
        c1926b.m10544b(jSONObject.optString("cover_url"));
        c1926b.m10547c(jSONObject.optString(CampaignEx.JSON_KEY_VIDEO_URL));
        c1926b.m10550d(jSONObject.optString(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD));
        c1926b.m10553e(jSONObject.optString("playable_download_url"));
        c1926b.m10556f(jSONObject.optString("file_hash"));
        c1926b.m10560h(jSONObject.optInt("if_playable_loading_show", 0));
        c1926b.m10562i(jSONObject.optInt("remove_loading_page_type", 0));
        c1926b.m10539a(jSONObject.optInt("fallback_endcard_judge", 0));
        c1926b.m10552e(jSONObject.optInt("video_preload_size", 307200));
        c1926b.m10555f(jSONObject.optInt("reward_video_cached_type", 0));
        c1926b.m10558g(jSONObject.optInt("execute_cached_type", 0));
        c1926b.m10549d(jSONObject.optDouble("endcard_render", 0.0d) != 1.0d ? 0 : 1);
        return c1926b;
    }

    /* renamed from: i */
    private static Map<String, Object> m15461i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, jSONObject.opt(next));
            }
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bb, code lost:
    
        if (r0 != 50) goto L66;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int m15442a(com.bytedance.sdk.openadsdk.core.model.AbstractC2944q r6) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            if (r6 != 0) goto L5
            return r0
        L5:
            java.lang.String r1 = r6.mo16250Y()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Ld8
            java.lang.String r1 = r6.mo16250Y()
            int r1 = r1.length()
            r2 = 1
            if (r1 > r2) goto L1c
            goto Ld8
        L1c:
            int r1 = r6.mo16338be()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != 0) goto L2f
            com.bytedance.sdk.openadsdk.core.model.j r1 = r6.mo16302ab()
            int r1 = m15441a(r1)
            if (r1 == r2) goto L31
            return r1
        L2f:
            r1 = 200(0xc8, float:2.8E-43)
        L31:
            boolean r3 = r6.mo16322av()
            if (r3 == 0) goto L72
            int r3 = r6.mo16294aT()
            if (r3 >= 0) goto L50
            com.bytedance.sdk.openadsdk.AdSlot r3 = r6.mo16222D()
            if (r3 == 0) goto L4c
            com.bytedance.sdk.openadsdk.AdSlot r3 = r6.mo16222D()
            int r3 = r3.getDurationSlotType()
            goto L50
        L4c:
            int r3 = r6.mo16293aS()
        L50:
            java.lang.String r3 = com.bytedance.sdk.openadsdk.utils.C3164ac.m18296c(r3)
            boolean r4 = r6.mo16337bd()
            if (r4 == 0) goto L5c
            java.lang.String r3 = "fullscreen_interstitial_ad"
        L5c:
            java.lang.String r4 = r6.mo16323aw()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            r5 = 0
            if (r4 == 0) goto L6d
            java.lang.String r1 = "load_html_fail"
            com.bytedance.sdk.openadsdk.p221b.C2703c.m14240b(r6, r3, r1, r5)
            return r0
        L6d:
            java.lang.String r0 = "load_html_success"
            com.bytedance.sdk.openadsdk.p221b.C2703c.m14240b(r6, r3, r0, r5)
        L72:
            int r0 = r6.mo16238M()
            r3 = 4
            r4 = 3
            r5 = 2
            if (r0 == r5) goto L8b
            if (r0 == r4) goto L8b
            if (r0 == r3) goto L80
            goto L9e
        L80:
            com.bytedance.sdk.openadsdk.core.model.c r0 = r6.mo16301aa()
            int r1 = m15440a(r0)
            if (r1 == r2) goto L9e
            return r1
        L8b:
            boolean r0 = m15454b(r6)
            if (r0 == 0) goto L9e
            java.lang.String r0 = r6.mo16241P()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L9e
            r6 = 406(0x196, float:5.69E-43)
            return r6
        L9e:
            boolean r0 = r6.mo16320at()
            if (r0 != 0) goto Ld7
            int r0 = r6.mo16304ad()
            if (r0 == r5) goto Lcd
            if (r0 == r4) goto Lcd
            if (r0 == r3) goto Lcd
            r3 = 5
            if (r0 == r3) goto Lbe
            r3 = 15
            if (r0 == r3) goto Lbe
            r3 = 16
            if (r0 == r3) goto Lcd
            r3 = 50
            if (r0 == r3) goto Lbe
            goto Ld7
        Lbe:
            com.bykv.vk.openvk.component.video.api.c.b r0 = r6.mo16236K()
            boolean r6 = r6.mo16320at()
            int r1 = m15439a(r0, r6)
            if (r1 == r2) goto Ld7
            return r1
        Lcd:
            java.util.List r6 = r6.mo16242Q()
            int r1 = m15443a(r6)
            if (r1 == r2) goto Ld7
        Ld7:
            return r1
        Ld8:
            r6 = 402(0x192, float:5.63E-43)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.C2855b.m15442a(com.bytedance.sdk.openadsdk.core.model.q):int");
    }

    /* renamed from: b */
    private static boolean m15454b(AbstractC2944q abstractC2944q) {
        return (abstractC2944q.mo16320at() || abstractC2944q.mo16322av()) ? false : true;
    }

    /* renamed from: a */
    private static int m15441a(C2937j c2937j) {
        if (c2937j == null) {
            return 200;
        }
        if (TextUtils.isEmpty(c2937j.m16086a())) {
            return TTAdConstant.DEEPLINK_UNAVAILABLE_CODE;
        }
        if (TextUtils.isEmpty(c2937j.m16089b())) {
            return TTAdConstant.DEEPLINK_FALLBACK_CODE;
        }
        if (c2937j.m16091c() == 1 || c2937j.m16091c() == 2) {
            return 200;
        }
        return TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE;
    }

    /* renamed from: a */
    private static int m15439a(C1926b c1926b, boolean z) {
        if (c1926b == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(c1926b.m10565k())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z || !TextUtils.isEmpty(c1926b.m10563j())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    /* renamed from: a */
    private static int m15440a(C2930c c2930c) {
        if (c2930c == null) {
            return TTAdConstant.DOWNLOAD_APP_INFO_CODE;
        }
        if (TextUtils.isEmpty(c2930c.m16012a())) {
            return TTAdConstant.DOWNLOAD_URL_CODE;
        }
        return 200;
    }

    /* renamed from: a */
    private static int m15443a(List<C2941n> list) {
        if (list == null) {
            return TTAdConstant.IMAGE_LIST_CODE;
        }
        if (list.size() <= 0) {
            return TTAdConstant.IMAGE_LIST_SIZE_CODE;
        }
        for (C2941n c2941n : list) {
            if (c2941n == null) {
                return TTAdConstant.IMAGE_CODE;
            }
            if (TextUtils.isEmpty(c2941n.m16133a())) {
                return TTAdConstant.IMAGE_URL_CODE;
            }
        }
        return 200;
    }
}
