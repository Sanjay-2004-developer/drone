package com.mbridge.msdk.video.p396bt.p397a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.fileSystem.C7252a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7594g;
import com.mbridge.msdk.foundation.entity.C7600m;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.p337db.C7554p;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7726ao;
import com.mbridge.msdk.foundation.tools.C7740o;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.p396bt.module.BTBaseView;
import com.mbridge.msdk.video.p396bt.module.MBTempContainer;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTContainer;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTLayout;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTNativeEC;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTVideoView;
import com.mbridge.msdk.video.p396bt.module.MBridgeBTWebView;
import com.mbridge.msdk.video.p396bt.p397a.C8219a;
import com.mbridge.msdk.video.signal.p419a.C8404j;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OperateViews.java */
/* renamed from: com.mbridge.msdk.video.bt.a.c */
/* loaded from: classes4.dex */
public final class C8221c {

    /* renamed from: a */
    private static ConcurrentHashMap<String, LinkedHashMap<String, View>> f23097a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static LinkedHashMap<String, String> f23098b = new LinkedHashMap<>();

    /* renamed from: c */
    private static LinkedHashMap<String, CampaignEx> f23099c = new LinkedHashMap<>();

    /* renamed from: d */
    private static LinkedHashMap<String, C8521c> f23100d = new LinkedHashMap<>();

    /* renamed from: e */
    private static LinkedHashMap<String, String> f23101e = new LinkedHashMap<>();

    /* renamed from: f */
    private static LinkedHashMap<String, Integer> f23102f = new LinkedHashMap<>();

    /* renamed from: g */
    private static LinkedHashMap<String, Activity> f23103g = new LinkedHashMap<>();

    /* renamed from: h */
    private static volatile int f23104h = 10000;

    /* renamed from: i */
    private static int f23105i = 0;

    /* renamed from: j */
    private static int f23106j = 1;

    /* renamed from: k */
    private static String f23107k = "";

    /* renamed from: l */
    private static int f23108l;

    /* renamed from: m */
    private static int f23109m;

    /* renamed from: n */
    private static int f23110n;

    /* renamed from: o */
    private static int f23111o;

    /* renamed from: p */
    private static int f23112p;

    private C8221c() {
    }

    /* compiled from: OperateViews.java */
    /* renamed from: com.mbridge.msdk.video.bt.a.c$a */
    private static class a {

        /* renamed from: a */
        private static C8221c f23130a = new C8221c();
    }

    /* renamed from: a */
    public static C8221c m27912a() {
        return a.f23130a;
    }

    /* renamed from: b */
    public final String m27944b() {
        f23104h++;
        return String.valueOf(f23104h);
    }

    /* renamed from: a */
    public final CampaignEx m27933a(String str) {
        if (f23099c.containsKey(str)) {
            return f23099c.get(str);
        }
        return null;
    }

    /* renamed from: h */
    private String m27917h(String str) {
        return f23098b.containsKey(str) ? f23098b.get(str) : "";
    }

    /* renamed from: a */
    public final void m27942a(String str, String str2) {
        f23098b.put(str, str2);
    }

    /* renamed from: b */
    public final C8521c m27943b(String str) {
        if (f23100d.containsKey(str)) {
            return f23100d.get(str);
        }
        return null;
    }

    /* renamed from: c */
    public final String m27949c(String str) {
        return f23101e.containsKey(str) ? f23101e.get(str) : "";
    }

    /* renamed from: a */
    public final void m27941a(String str, Activity activity) {
        f23103g.put(str, activity);
    }

    /* renamed from: d */
    public final void m27952d(String str) {
        f23103g.remove(str);
    }

    /* renamed from: a */
    public final void m27940a(String str, int i2) {
        f23102f.put(str, Integer.valueOf(i2));
    }

    /* renamed from: e */
    public final int m27953e(String str) {
        if (f23102f.containsKey(str)) {
            return f23102f.get(str).intValue();
        }
        return 2;
    }

    /* renamed from: f */
    public final void m27956f(String str) {
        if (f23101e.containsKey(str)) {
            f23101e.remove(str);
        }
        if (f23100d.containsKey(str)) {
            f23100d.remove(str);
        }
        if (f23099c.containsKey(str)) {
            f23099c.remove(str);
        }
        if (f23098b.containsKey(str)) {
            f23098b.remove(str);
        }
    }

    /* renamed from: g */
    public final void m27958g(String str) {
        if (f23102f.containsKey(str)) {
            f23102f.remove(str);
        }
    }

    /* renamed from: b */
    public final synchronized LinkedHashMap<String, View> m27945b(String str, String str2) {
        if (f23097a.containsKey(str + "_" + str2)) {
            return f23097a.get(str + "_" + str2);
        }
        LinkedHashMap<String, View> linkedHashMap = new LinkedHashMap<>();
        f23097a.put(str + "_" + str2, linkedHashMap);
        return linkedHashMap;
    }

    /* renamed from: c */
    private void m27916c(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f23106j);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            C7712aa.m26192a("OperateViews", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m27935a(WebView webView, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f23106j);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            C7883g.m27078a().m27081a(webView, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            C7712aa.m26192a("OperateViews", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m27937a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f23105i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            m27916c(obj, e2.getMessage());
            C7712aa.m26192a("OperateViews", e2.getMessage());
        }
    }

    /* renamed from: a */
    private void m27914a(Object obj, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f23105i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            C7883g.m27078a().m27082a(obj, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            m27916c(obj, e2.getMessage());
            C7712aa.m26192a("OperateViews", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m27936a(WebView webView, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f23105i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str2);
            jSONObject.put("data", jSONObject2);
            C7883g.m27078a().m27080a(webView, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            m27935a(webView, e2.getMessage());
            C7712aa.m26192a("OperateViews", e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m27938a(final Object obj, JSONObject jSONObject) {
        final Rect rect;
        final int i2;
        final int i3;
        try {
            final String optString = jSONObject.optString("unitId");
            if (TextUtils.isEmpty(optString)) {
                m27916c(obj, "unitId is empty");
                return;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            int optInt = optJSONObject.optInt("delay", 0);
            optJSONObject.optString("fileURL");
            optJSONObject.optString(C7252a.c.f18375c);
            optJSONObject.optString("html");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (optJSONObject2 != null) {
                Rect rect3 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                int optInt2 = optJSONObject2.optInt("width");
                i3 = optJSONObject2.optInt("height");
                rect = rect3;
                i2 = optInt2;
            } else {
                rect = rect2;
                i2 = 0;
                i3 = 0;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    WindVaneWebView windVaneWebView;
                    C7877a c7877a = (C7877a) obj;
                    if (c7877a.f21918a != null) {
                        windVaneWebView = c7877a.f21918a;
                        str = windVaneWebView.getRid();
                    } else {
                        str = "";
                        windVaneWebView = null;
                    }
                    LinkedHashMap<String, View> m27945b = C8221c.this.m27945b(optString, str);
                    String m27944b = C8221c.this.m27944b();
                    C8221c.f23098b.put(m27944b, str);
                    MBridgeBTLayout mBridgeBTLayout = new MBridgeBTLayout(C7535b.m25216d().m25238g());
                    m27945b.put(m27944b, mBridgeBTLayout);
                    mBridgeBTLayout.setInstanceId(m27944b);
                    mBridgeBTLayout.setUnitId(optString);
                    mBridgeBTLayout.setWebView(windVaneWebView);
                    mBridgeBTLayout.setRect(rect);
                    int i4 = i2;
                    if (i4 > 0 || i3 > 0) {
                        mBridgeBTLayout.setLayout(i4, i3);
                    }
                    C8221c.this.m27937a(obj, m27944b);
                    C7712aa.m26192a("OperateViews", "create view instanceId = " + m27944b);
                }
            }, optInt);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "create view failed：" + th.getMessage());
        }
    }

    /* renamed from: b */
    public final void m27947b(final Object obj, JSONObject jSONObject) {
        final Rect rect;
        final int i2;
        final int i3;
        try {
            final String optString = jSONObject.optString("unitId");
            if (TextUtils.isEmpty(optString)) {
                m27916c(obj, "unitId is empty");
                return;
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            int optInt = optJSONObject.optInt("delay", 0);
            final String optString2 = optJSONObject.optString("fileURL");
            final String optString3 = optJSONObject.optString(C7252a.c.f18375c);
            final String optString4 = optJSONObject.optString("html");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (optJSONObject2 != null) {
                Rect rect3 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                int optInt2 = optJSONObject2.optInt("width");
                i3 = optJSONObject2.optInt("height");
                rect = rect3;
                i2 = optInt2;
            } else {
                rect = rect2;
                i2 = 0;
                i3 = 0;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.bt.a.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    WindVaneWebView windVaneWebView;
                    C7877a c7877a = (C7877a) obj;
                    if (c7877a.f21918a != null) {
                        windVaneWebView = c7877a.f21918a;
                        str = windVaneWebView.getRid();
                    } else {
                        str = "";
                        windVaneWebView = null;
                    }
                    LinkedHashMap<String, View> m27945b = C8221c.this.m27945b(optString, str);
                    String m27944b = C8221c.this.m27944b();
                    C8221c.f23098b.put(m27944b, str);
                    MBridgeBTWebView mBridgeBTWebView = new MBridgeBTWebView(C7535b.m25216d().m25238g());
                    m27945b.put(m27944b, mBridgeBTWebView);
                    mBridgeBTWebView.setInstanceId(m27944b);
                    mBridgeBTWebView.setUnitId(optString);
                    mBridgeBTWebView.setFileURL(optString2);
                    mBridgeBTWebView.setFilePath(optString3);
                    mBridgeBTWebView.setHtml(optString4);
                    mBridgeBTWebView.setRect(rect);
                    mBridgeBTWebView.setWebViewRid(str);
                    mBridgeBTWebView.setCreateWebView(windVaneWebView);
                    int i4 = i2;
                    if (i4 > 0 || i3 > 0) {
                        mBridgeBTWebView.setLayout(i4, i3);
                    }
                    mBridgeBTWebView.preload();
                    C8221c.this.m27937a(obj, m27944b);
                    C7712aa.m26192a("OperateViews", "createWebview instanceId = " + m27944b);
                }
            }, optInt);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "createWebview failed：" + th.getMessage());
        }
    }

    /* renamed from: c */
    public final void m27950c(Object obj, JSONObject jSONObject) {
        C8219a unused;
        try {
            String optString = jSONObject.optString("unitId");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null && !TextUtils.isEmpty(optString)) {
                String str = "";
                CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                if (parseCampaignWithBackData != null && !TextUtils.isEmpty(optString)) {
                    parseCampaignWithBackData.setCampaignUnitId(optString);
                    str = parseCampaignWithBackData.getRequestId();
                }
                int optInt = optJSONObject.optInt("show_time", 0);
                int optInt2 = optJSONObject.optInt("show_mute", 0);
                int optInt3 = optJSONObject.optInt("show_close", 0);
                int optInt4 = optJSONObject.optInt("orientation", 1);
                int optInt5 = optJSONObject.optInt("show_pgb", 0);
                MBridgeBTVideoView mBridgeBTVideoView = new MBridgeBTVideoView(C7535b.m25216d().m25238g());
                mBridgeBTVideoView.setCampaign(parseCampaignWithBackData);
                mBridgeBTVideoView.setUnitId(optString);
                mBridgeBTVideoView.setShowMute(optInt2);
                mBridgeBTVideoView.setShowTime(optInt);
                mBridgeBTVideoView.setShowClose(optInt3);
                mBridgeBTVideoView.setOrientation(optInt4);
                mBridgeBTVideoView.setProgressBarState(optInt5);
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    str = windVaneWebView.getRid();
                    mBridgeBTVideoView.setCreateWebView(windVaneWebView);
                }
                LinkedHashMap<String, View> m27945b = m27945b(optString, str);
                String m27944b = m27944b();
                f23098b.put(m27944b, str);
                mBridgeBTVideoView.setInstanceId(m27944b);
                m27945b.put(m27944b, mBridgeBTVideoView);
                mBridgeBTVideoView.preLoadData();
                if (parseCampaignWithBackData == null) {
                    m27916c(obj, "campaign is null");
                    C7712aa.m26192a("OperateViews", "createPlayerView failed");
                } else {
                    m27937a(obj, m27944b);
                    C7712aa.m26192a("OperateViews", "createPlayerView instanceId = " + m27944b);
                }
                unused = C8219a.a.f23092a;
                return;
            }
            m27916c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "createPlayerView failed：" + th.getMessage());
        }
    }

    /* renamed from: d */
    public final void m27951d(Object obj, JSONObject jSONObject) {
        String str;
        String str2 = "OperateViews";
        try {
            String optString = jSONObject.optString("unitId");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null && !TextUtils.isEmpty(optString)) {
                int optInt = optJSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                String str3 = "";
                CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                if (parseCampaignWithBackData != null && !TextUtils.isEmpty(optString)) {
                    parseCampaignWithBackData.setCampaignUnitId(optString);
                    str3 = parseCampaignWithBackData.getRequestId();
                }
                C8521c m28773a = C8521c.m28773a(optJSONObject.optJSONObject("unitSetting"));
                if (m28773a != null) {
                    m28773a.m28788a(optString);
                }
                String optString2 = optJSONObject.optString("userId");
                if (TextUtils.isEmpty(str3)) {
                    C7877a c7877a = (C7877a) obj;
                    if (c7877a.f21918a != null) {
                        str3 = c7877a.f21918a.getRid();
                    }
                }
                LinkedHashMap<String, View> m27945b = m27945b(optString, str3);
                String m27944b = m27944b();
                f23098b.put(m27944b, str3);
                MBTempContainer mBTempContainer = new MBTempContainer(C7535b.m25216d().m25238g());
                mBTempContainer.setInstanceId(m27944b);
                mBTempContainer.setUnitId(optString);
                mBTempContainer.setCampaign(parseCampaignWithBackData);
                mBTempContainer.setRewardUnitSetting(m28773a);
                mBTempContainer.setBigOffer(true);
                if (!TextUtils.isEmpty(optString2)) {
                    mBTempContainer.setUserId(optString2);
                }
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("reward");
                if (optJSONObject2 != null) {
                    String optString3 = optJSONObject2.optString("id");
                    str = "OperateViews";
                    try {
                        C8515c c8515c = new C8515c(optJSONObject2.optString("name"), optJSONObject2.optInt("amount"));
                        if (!TextUtils.isEmpty(optString3)) {
                            mBTempContainer.setRewardId(optString3);
                        }
                        if (!TextUtils.isEmpty(c8515c.m28727a())) {
                            mBTempContainer.setReward(c8515c);
                        }
                    } catch (Throwable th) {
                        th = th;
                        str2 = str;
                        m27916c(obj, th.getMessage());
                        C7712aa.m26192a(str2, "createSubPlayTemplateView failed：" + th.getMessage());
                        return;
                    }
                } else {
                    str = "OperateViews";
                }
                String optString4 = optJSONObject.optString("extra");
                if (!TextUtils.isEmpty(optString4)) {
                    mBTempContainer.setDeveloperExtraData(optString4);
                }
                mBTempContainer.setMute(optInt);
                m27945b.put(m27944b, mBTempContainer);
                f23101e.put(m27944b, optString);
                f23099c.put(m27944b, parseCampaignWithBackData);
                f23100d.put(m27944b, m28773a);
                m27937a(obj, m27944b);
                C7712aa.m26192a(str, "createSubPlayTemplateView instanceId = " + m27944b);
                return;
            }
            m27916c(obj, "unitId or data is empty");
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: e */
    public final void m27954e(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") != null && !TextUtils.isEmpty(optString)) {
                String m27917h = m27917h(optString2);
                if (TextUtils.isEmpty(m27917h)) {
                    C7877a c7877a = (C7877a) obj;
                    if (c7877a.f21918a != null) {
                        m27917h = c7877a.f21918a.getRid();
                    }
                }
                LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
                if (m27945b != null && m27945b.containsKey(optString2)) {
                    View view = m27945b.get(optString2);
                    m27945b.remove(optString2);
                    if (view != null && view.getParent() != null) {
                        ViewGroup viewGroup = (ViewGroup) view.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup2 = (ViewGroup) view;
                            if (viewGroup2.getChildCount() > 0) {
                                int childCount = viewGroup2.getChildCount();
                                for (int i2 = 0; i2 < childCount; i2++) {
                                    View childAt = viewGroup2.getChildAt(i2);
                                    if (childAt instanceof MBridgeBTWebView) {
                                        m27945b.remove(((MBridgeBTWebView) childAt).getInstanceId());
                                        ((MBridgeBTWebView) childAt).onDestory();
                                    } else if (childAt instanceof MBridgeBTVideoView) {
                                        m27945b.remove(((MBridgeBTVideoView) childAt).getInstanceId());
                                        ((MBridgeBTVideoView) childAt).onDestory();
                                    } else if (childAt instanceof MBTempContainer) {
                                        m27945b.remove(((MBTempContainer) childAt).getInstanceId());
                                        ((MBTempContainer) childAt).onDestroy();
                                    }
                                }
                            }
                        }
                    }
                    if (view instanceof MBTempContainer) {
                        ((MBTempContainer) view).onDestroy();
                    }
                    if (view instanceof MBridgeBTWebView) {
                        ((MBridgeBTWebView) view).onDestory();
                    }
                    if (view instanceof MBridgeBTVideoView) {
                        ((MBridgeBTVideoView) view).onDestory();
                    }
                    m27937a(obj, optString2);
                    m27914a(obj, "onComponentDestroy", optString2);
                    C7712aa.m26192a("OperateViews", "destroyComponent instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "unitId or instanceId not exist");
                C7712aa.m26192a("OperateViews", "destroyComponent failed");
                return;
            }
            m27916c(obj, "unidId or data is empty");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "destroyComponent failed");
        }
    }

    /* renamed from: f */
    public final void m27955f(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            String optString = jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
            } else {
                m27937a(obj, optString);
            }
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
        }
    }

    /* renamed from: g */
    public final void m27957g(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            if (optJSONObject2 == null) {
                m27916c(obj, "rect not exist");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            Rect rect = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
            int optInt = optJSONObject2.optInt("width");
            int optInt2 = optJSONObject2.optInt("height");
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null) {
                    if (view.getParent() != null) {
                        view.setLayoutParams(m27911a(view.getLayoutParams(), rect, optInt, optInt2));
                        view.requestLayout();
                    } else {
                        if (view instanceof MBridgeBTWebView) {
                            ((MBridgeBTWebView) view).setRect(rect);
                            ((MBridgeBTWebView) view).setLayout(optInt, optInt2);
                        }
                        if (view instanceof MBridgeBTVideoView) {
                            ((MBridgeBTVideoView) view).setRect(rect);
                            ((MBridgeBTVideoView) view).setLayout(optInt, optInt2);
                        }
                    }
                    m27937a(obj, optString2);
                    m27914a(obj, "onViewRectChanged", optString2);
                    C7712aa.m26192a("OperateViews", "setViewRect instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view is null");
                C7712aa.m26192a("OperateViews", "setViewRect failed: view is null");
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "setViewRect failed: instanceId not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "setViewRect failed: " + th.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* renamed from: a */
    private ViewGroup.LayoutParams m27911a(ViewGroup.LayoutParams layoutParams, Rect rect, int i2, int i3) {
        if (rect == null) {
            rect = new Rect(-999, -999, -999, -999);
        }
        Context m25238g = C7535b.m25216d().m25238g();
        if (m25238g == null) {
            return layoutParams;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            if (rect.left != -999) {
                layoutParams2.leftMargin = C7717af.m26267b(m25238g, rect.left);
            }
            if (rect.top != -999) {
                layoutParams2.topMargin = C7717af.m26267b(m25238g, rect.top);
            }
            if (rect.right != -999) {
                layoutParams2.rightMargin = C7717af.m26267b(m25238g, rect.right);
            }
            if (rect.bottom != -999) {
                layoutParams2.bottomMargin = C7717af.m26267b(m25238g, rect.bottom);
            }
            if (i2 > 0) {
                layoutParams2.width = C7717af.m26267b(m25238g, i2);
            }
            if (i3 > 0) {
                layoutParams2.height = C7717af.m26267b(m25238g, i3);
            }
            return layoutParams2;
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
            if (rect.left != -999) {
                layoutParams3.leftMargin = C7717af.m26267b(m25238g, rect.left);
            }
            if (rect.top != -999) {
                layoutParams3.topMargin = C7717af.m26267b(m25238g, rect.top);
            }
            if (rect.right != -999) {
                layoutParams3.rightMargin = C7717af.m26267b(m25238g, rect.right);
            }
            if (rect.bottom != -999) {
                layoutParams3.bottomMargin = C7717af.m26267b(m25238g, rect.bottom);
            }
            if (i2 > 0) {
                layoutParams3.width = C7717af.m26267b(m25238g, i2);
            }
            if (i3 > 0) {
                layoutParams3.height = C7717af.m26267b(m25238g, i3);
            }
            return layoutParams3;
        }
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams = new LinearLayout.LayoutParams(-1, -1);
            if (rect.left != -999) {
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = C7717af.m26267b(m25238g, rect.left);
            }
            if (rect.top != -999) {
                ((LinearLayout.LayoutParams) layoutParams).topMargin = C7717af.m26267b(m25238g, rect.top);
            }
            if (rect.right != -999) {
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = C7717af.m26267b(m25238g, rect.right);
            }
            if (rect.bottom != -999) {
                ((LinearLayout.LayoutParams) layoutParams).bottomMargin = C7717af.m26267b(m25238g, rect.bottom);
            }
            if (i2 > 0) {
                ((LinearLayout.LayoutParams) layoutParams).width = C7717af.m26267b(m25238g, i2);
            }
            if (i3 > 0) {
                ((LinearLayout.LayoutParams) layoutParams).height = C7717af.m26267b(m25238g, i3);
            }
        }
        return layoutParams;
    }

    /* renamed from: h */
    public final void m27959h(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null && view.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(view);
                        m27937a(obj, optString2);
                        m27914a(obj, "onRemoveFromView", optString2);
                        C7712aa.m26192a("OperateViews", "removeFromSuperView instanceId = " + optString2);
                        return;
                    }
                    m27916c(obj, "parent is null");
                    C7712aa.m26192a("OperateViews", "removeFromSuperView failed: parent is null instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view is null");
                C7712aa.m26192a("OperateViews", "removeFromSuperView failed: view is null instanceId = " + optString2);
                return;
            }
            m27916c(obj, "params not enough");
            C7712aa.m26192a("OperateViews", "removeFromSuperView failed: params not enough instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "removeFromSuperView failed: " + th.getMessage());
        }
    }

    /* renamed from: i */
    public final void m27960i(Object obj, JSONObject jSONObject) {
        int optInt;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("id");
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString3) && m27945b.containsKey(optString2)) {
                ViewGroup viewGroup = (ViewGroup) m27945b.get(optString2);
                View view = m27945b.get(optString3);
                C7726ao.m26337a(view);
                if (viewGroup != null && view != null) {
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
                    int i2 = 0;
                    if (view instanceof MBTempContainer) {
                        C7712aa.m26198d("OperateViews", "OperateViews setNotchString = " + String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(f23108l), Integer.valueOf(f23109m), Integer.valueOf(f23110n), Integer.valueOf(f23111o), Integer.valueOf(f23112p)));
                        ((MBTempContainer) view).setNotchPadding(f23108l, f23109m, f23110n, f23111o, f23112p);
                        Iterator<View> it = m27945b.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            View next = it.next();
                            if (next instanceof MBridgeBTContainer) {
                                C7726ao.m26337a(view);
                                ((MBridgeBTContainer) next).appendSubView((MBridgeBTContainer) next, (MBTempContainer) view, optJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (optJSONObject2 == null) {
                            if (view instanceof BTBaseView) {
                                rect = ((BTBaseView) view).getRect();
                                i2 = ((BTBaseView) view).getViewWidth();
                                optInt = ((BTBaseView) view).getViewHeight();
                            } else {
                                rect = null;
                                optInt = 0;
                            }
                        } else {
                            Rect rect2 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                            i2 = optJSONObject2.optInt("width");
                            optInt = optJSONObject2.optInt("height");
                            rect = rect2;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        ViewGroup.LayoutParams m27911a = m27911a(layoutParams, rect, i2, optInt);
                        C7726ao.m26337a(view);
                        viewGroup.addView(view, m27911a);
                    }
                    m27937a(obj, optString2);
                    m27914a(obj, "onAppendView", optString2);
                    C7712aa.m26192a("OperateViews", "appendSubView parentId = " + optString2 + " childId = " + optString3);
                    return;
                }
                m27916c(obj, "view is not exist");
                return;
            }
            m27916c(obj, "instanceId is not exist");
            C7712aa.m26192a("OperateViews", "appendSubView failed: instanceId is not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "appendSubView failed: " + th.getMessage());
        }
    }

    /* renamed from: j */
    public final void m27961j(Object obj, JSONObject jSONObject) {
        int optInt;
        int optInt2;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null && !TextUtils.isEmpty(optString)) {
                String optString3 = optJSONObject.optString("id");
                LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
                if (m27945b.containsKey(optString2) && m27945b.containsKey(optString3)) {
                    ViewGroup viewGroup = (ViewGroup) m27945b.get(optString3);
                    View view = m27945b.get(optString2);
                    C7726ao.m26337a(view);
                    if (viewGroup != null && view != null) {
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
                        if (view instanceof MBTempContainer) {
                            Iterator<View> it = m27945b.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                View next = it.next();
                                if (next instanceof MBridgeBTContainer) {
                                    C7726ao.m26337a(view);
                                    ((MBridgeBTContainer) next).appendSubView((MBridgeBTContainer) next, (MBTempContainer) view, optJSONObject2);
                                    break;
                                }
                            }
                        } else {
                            if (optJSONObject2 == null) {
                                if (view instanceof BTBaseView) {
                                    rect = ((BTBaseView) view).getRect();
                                    optInt = ((BTBaseView) view).getViewWidth();
                                    optInt2 = ((BTBaseView) view).getViewHeight();
                                } else {
                                    optInt = 0;
                                    rect = null;
                                    optInt2 = 0;
                                }
                            } else {
                                Rect rect2 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                                optInt = optJSONObject2.optInt("width");
                                optInt2 = optJSONObject2.optInt("height");
                                rect = rect2;
                            }
                            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                            if (viewGroup instanceof FrameLayout) {
                                layoutParams = new FrameLayout.LayoutParams(-1, -1);
                            } else if (viewGroup instanceof RelativeLayout) {
                                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                            } else if (viewGroup instanceof LinearLayout) {
                                layoutParams = new LinearLayout.LayoutParams(-1, -1);
                            }
                            ViewGroup.LayoutParams m27911a = m27911a(layoutParams, rect, optInt, optInt2);
                            C7726ao.m26337a(view);
                            viewGroup.addView(view, m27911a);
                        }
                        m27937a(obj, optString2);
                        m27914a(obj, "onAppendViewTo", optString2);
                        C7712aa.m26192a("OperateViews", "appendViewTo parentId = " + optString3 + " childId = " + optString2);
                        return;
                    }
                    m27916c(obj, "view is not exist");
                    return;
                }
                m27916c(obj, "instanceId is not exist");
                C7712aa.m26192a("OperateViews", "appendViewTo failed: instanceId is not exist");
                return;
            }
            m27916c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "appendViewTo failed: " + th.getMessage());
        }
    }

    /* renamed from: k */
    public final void m27962k(Object obj, JSONObject jSONObject) {
        int optInt;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("id");
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString3) && m27945b.containsKey(optString2)) {
                ViewGroup viewGroup = (ViewGroup) m27945b.get(optString2);
                View view = m27945b.get(optString3);
                if (viewGroup != null && view != null) {
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
                    int i2 = 0;
                    if (view instanceof MBTempContainer) {
                        C7712aa.m26198d("OperateViews", "OperateViews setNotchString = " + String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(f23108l), Integer.valueOf(f23109m), Integer.valueOf(f23110n), Integer.valueOf(f23111o), Integer.valueOf(f23112p)));
                        ((MBTempContainer) view).setNotchPadding(f23108l, f23109m, f23110n, f23111o, f23112p);
                        Iterator<View> it = m27945b.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            View next = it.next();
                            if (next instanceof MBridgeBTContainer) {
                                C7726ao.m26337a(view);
                                ((MBridgeBTContainer) next).appendSubView((MBridgeBTContainer) next, (MBTempContainer) view, optJSONObject2);
                                break;
                            }
                        }
                    } else {
                        if (optJSONObject2 == null) {
                            if (view instanceof BTBaseView) {
                                rect = ((BTBaseView) view).getRect();
                                i2 = ((BTBaseView) view).getViewWidth();
                                optInt = ((BTBaseView) view).getViewHeight();
                            } else {
                                rect = null;
                                optInt = 0;
                            }
                        } else {
                            Rect rect2 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                            i2 = optJSONObject2.optInt("width");
                            optInt = optJSONObject2.optInt("height");
                            rect = rect2;
                        }
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                        if (viewGroup instanceof FrameLayout) {
                            layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof RelativeLayout) {
                            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        } else if (viewGroup instanceof LinearLayout) {
                            layoutParams = new LinearLayout.LayoutParams(-1, -1);
                        }
                        viewGroup.addView(view, m27911a(layoutParams, rect, i2, optInt));
                    }
                    m27937a(obj, optString2);
                    m27914a(obj, "onAppendView", optString2);
                    C7712aa.m26192a("OperateViews", "appendSubView parentId = " + optString2 + " childId = " + optString3);
                    return;
                }
                m27916c(obj, "view is not exist");
                return;
            }
            m27916c(obj, "instanceId is not exist");
            C7712aa.m26192a("OperateViews", "appendSubView failed: instanceId is not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "appendSubView failed: " + th.getMessage());
        }
    }

    /* renamed from: l */
    public final void m27963l(Object obj, JSONObject jSONObject) {
        int optInt;
        int optInt2;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null && !TextUtils.isEmpty(optString)) {
                String optString3 = optJSONObject.optString("id");
                LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
                if (m27945b.containsKey(optString2) && m27945b.containsKey(optString3)) {
                    ViewGroup viewGroup = (ViewGroup) m27945b.get(optString3);
                    View view = m27945b.get(optString2);
                    if (viewGroup != null && view != null) {
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
                        if (view instanceof MBTempContainer) {
                            Iterator<View> it = m27945b.values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                View next = it.next();
                                if (next instanceof MBridgeBTContainer) {
                                    C7726ao.m26337a(view);
                                    ((MBridgeBTContainer) next).appendSubView((MBridgeBTContainer) next, (MBTempContainer) view, optJSONObject2);
                                    break;
                                }
                            }
                        } else {
                            if (optJSONObject2 == null) {
                                if (view instanceof BTBaseView) {
                                    rect = ((BTBaseView) view).getRect();
                                    optInt = ((BTBaseView) view).getViewWidth();
                                    optInt2 = ((BTBaseView) view).getViewHeight();
                                } else {
                                    optInt = 0;
                                    rect = null;
                                    optInt2 = 0;
                                }
                            } else {
                                Rect rect2 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                                optInt = optJSONObject2.optInt("width");
                                optInt2 = optJSONObject2.optInt("height");
                                rect = rect2;
                            }
                            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                            if (viewGroup instanceof FrameLayout) {
                                layoutParams = new FrameLayout.LayoutParams(-1, -1);
                            } else if (viewGroup instanceof RelativeLayout) {
                                layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                            } else if (viewGroup instanceof LinearLayout) {
                                layoutParams = new LinearLayout.LayoutParams(-1, -1);
                            }
                            viewGroup.addView(view, m27911a(layoutParams, rect, optInt, optInt2));
                        }
                        m27937a(obj, optString2);
                        m27914a(obj, "onAppendViewTo", optString2);
                        C7712aa.m26192a("OperateViews", "appendViewTo parentId = " + optString3 + " childId = " + optString2);
                        return;
                    }
                    m27916c(obj, "view is not exist");
                    return;
                }
                m27916c(obj, "instanceId is not exist");
                C7712aa.m26192a("OperateViews", "appendViewTo failed: instanceId is not exist");
                return;
            }
            m27916c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "appendViewTo failed: " + th.getMessage());
        }
    }

    /* renamed from: m */
    public final void m27964m(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null && view.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        viewGroup.bringChildToFront(view);
                        m27937a(obj, optString2);
                        m27914a(obj, "onBringViewToFront", optString2);
                        C7712aa.m26192a("OperateViews", "bringViewToFront instanceId = " + optString2);
                        return;
                    }
                    m27916c(obj, "parent is null");
                    C7712aa.m26192a("OperateViews", "bringViewToFront failed: parent is null");
                    return;
                }
                m27916c(obj, "view is null");
                C7712aa.m26192a("OperateViews", "bringViewToFront failed: view is null");
                return;
            }
            m27916c(obj, "instanceId is not exist");
            C7712aa.m26192a("OperateViews", "bringViewToFront failed: instanceId is not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "bringViewToFront failed: " + th.getMessage());
        }
    }

    /* renamed from: n */
    public final void m27965n(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null) {
                    view.setVisibility(8);
                    m27937a(obj, optString2);
                    m27914a(obj, "onHideView", optString2);
                    C7712aa.m26192a("OperateViews", "hideView instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "hideView failed: view not exist");
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "hideView failed: instanceId not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "hideView failed: + " + th.getMessage());
        }
    }

    /* renamed from: o */
    public final void m27966o(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null) {
                    view.setVisibility(0);
                    m27937a(obj, optString2);
                    m27914a(obj, "onShowView", optString2);
                    C7712aa.m26192a("OperateViews", "showView instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "showView failed: view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "showView failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "showView failed: " + th.getMessage());
        }
    }

    /* renamed from: p */
    public final void m27967p(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("color");
            if (TextUtils.isEmpty(optString3)) {
                m27916c(obj, "color is not exist");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null) {
                    m27937a(obj, optString2);
                    view.setBackgroundColor(Color.parseColor(optString3));
                    m27914a(obj, "onViewBgColorChanged", optString2);
                    C7712aa.m26192a("OperateViews", "setViewBgColor instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "setViewBgColor failed: view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "setViewBgColor failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "setViewBgColor failed: " + th.getMessage());
        }
    }

    /* renamed from: q */
    public final void m27968q(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            double optDouble = optJSONObject.optDouble("alpha", 1.0d);
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null) {
                    view.setAlpha((float) optDouble);
                    m27937a(obj, optString2);
                    m27914a(obj, "onViewAlphaChanged", optString2);
                    C7712aa.m26192a("OperateViews", "setViewAlpha instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "setViewAlpha failed: view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "setViewAlpha failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "setViewAlpha failed: " + th.getMessage());
        }
    }

    /* renamed from: r */
    public final void m27969r(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            double optDouble = optJSONObject.optDouble("vertical", 1.0d);
            double optDouble2 = optJSONObject.optDouble("horizon", 1.0d);
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view != null) {
                    view.setScaleX((float) optDouble2);
                    view.setScaleY((float) optDouble);
                    m27937a(obj, optString2);
                    m27914a(obj, "onViewScaleChanged", optString2);
                    C7712aa.m26192a("OperateViews", "setViewScale instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "setViewScale failed: view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "setViewScale failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "setViewScale failed: " + th.getMessage());
        }
    }

    /* renamed from: a */
    public final void m27939a(Object obj, JSONObject jSONObject, boolean z) {
        int optInt;
        int optInt2;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("targetComponentId");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2) && m27945b.containsKey(optString3)) {
                View view = m27945b.get(optString2);
                View view2 = m27945b.get(optString3);
                if (view2 != null && view2.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) view2.getParent();
                    int indexOfChild = viewGroup.indexOfChild(view2);
                    if (optJSONObject2 == null) {
                        if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            optInt = ((BTBaseView) view).getViewWidth();
                            optInt2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            optInt = 0;
                            rect = null;
                            optInt2 = 0;
                        }
                    } else {
                        Rect rect2 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                        optInt = optJSONObject2.optInt("width");
                        optInt2 = optJSONObject2.optInt("height");
                        rect = rect2;
                    }
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (viewGroup instanceof FrameLayout) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof RelativeLayout) {
                        layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof LinearLayout) {
                        layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    }
                    ViewGroup.LayoutParams m27911a = m27911a(layoutParams, rect, optInt, optInt2);
                    if (z) {
                        C7726ao.m26337a(view);
                    }
                    viewGroup.addView(view, indexOfChild + 1, m27911a);
                    m27937a(obj, optString2);
                    m27914a(obj, "onInsertViewAbove", optString2);
                    C7712aa.m26192a("OperateViews", "insertViewAbove instanceId = " + optString2 + " brotherId = " + optString3);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "insertViewAbove failed: view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "insertViewAbove failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "insertViewAbove failed: " + th.getMessage());
        }
    }

    /* renamed from: b */
    public final void m27948b(Object obj, JSONObject jSONObject, boolean z) {
        int optInt;
        int optInt2;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("targetComponentId");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2) && m27945b.containsKey(optString3)) {
                View view = m27945b.get(optString2);
                View view2 = m27945b.get(optString3);
                if (view2 != null && view2.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) view2.getParent();
                    int indexOfChild = viewGroup.indexOfChild(view2);
                    if (optJSONObject2 == null) {
                        if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            optInt = ((BTBaseView) view).getViewWidth();
                            optInt2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            rect = null;
                            optInt = 0;
                            optInt2 = 0;
                        }
                    } else {
                        Rect rect2 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                        optInt = optJSONObject2.optInt("width");
                        optInt2 = optJSONObject2.optInt("height");
                        rect = rect2;
                    }
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (viewGroup instanceof FrameLayout) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof RelativeLayout) {
                        layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof LinearLayout) {
                        layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    }
                    ViewGroup.LayoutParams m27911a = m27911a(layoutParams, rect, optInt, optInt2);
                    if (z) {
                        C7726ao.m26337a(view);
                    }
                    int i2 = indexOfChild - 1;
                    viewGroup.addView(view, i2 > -1 ? i2 : 0, m27911a);
                    m27937a(obj, optString2);
                    m27914a(obj, "onInsertViewBelow", optString2);
                    C7712aa.m26192a("OperateViews", "insertViewBelow instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "insertViewBelow failed: view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "insertViewBelow failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "insertViewBelow failed: " + th.getMessage());
        }
    }

    /* renamed from: s */
    public final void m27970s(Object obj, JSONObject jSONObject) {
        int optInt;
        int optInt2;
        Rect rect;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            String optString3 = optJSONObject.optString("targetComponentId");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("rect");
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2) && m27945b.containsKey(optString3)) {
                View view = m27945b.get(optString2);
                View view2 = m27945b.get(optString3);
                if (view2 != null && view2.getParent() != null) {
                    ViewGroup viewGroup = (ViewGroup) view2.getParent();
                    int indexOfChild = viewGroup.indexOfChild(view2);
                    if (optJSONObject2 == null) {
                        if (view instanceof BTBaseView) {
                            rect = ((BTBaseView) view).getRect();
                            optInt = ((BTBaseView) view).getViewWidth();
                            optInt2 = ((BTBaseView) view).getViewHeight();
                        } else {
                            optInt = 0;
                            rect = null;
                            optInt2 = 0;
                        }
                    } else {
                        Rect rect2 = new Rect(optJSONObject2.optInt(TtmlNode.LEFT, -999), optJSONObject2.optInt("top", -999), optJSONObject2.optInt(TtmlNode.RIGHT, -999), optJSONObject2.optInt("bottom", -999));
                        optInt = optJSONObject2.optInt("width");
                        optInt2 = optJSONObject2.optInt("height");
                        rect = rect2;
                    }
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    if (viewGroup instanceof FrameLayout) {
                        layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof RelativeLayout) {
                        layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    } else if (viewGroup instanceof LinearLayout) {
                        layoutParams = new LinearLayout.LayoutParams(-1, -1);
                    }
                    viewGroup.addView(view, indexOfChild + 1, m27911a(layoutParams, rect, optInt, optInt2));
                    m27937a(obj, optString2);
                    m27914a(obj, "onInsertViewAbove", optString2);
                    C7712aa.m26192a("OperateViews", "insertViewAbove instanceId = " + optString2 + " brotherId = " + optString3);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "insertViewAbove failed: view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "insertViewAbove failed: instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "insertViewAbove failed: " + th.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* renamed from: t */
    public final void m27971t(Object obj, JSONObject jSONObject) {
        Rect rect;
        String str;
        int optInt;
        Object obj2 = obj;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj2;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj2, "data is empty");
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            if (optJSONObject2 == null) {
                m27916c(obj2, "content is empty");
                return;
            }
            String optString3 = optJSONObject2.optString("fileURL");
            String optString4 = optJSONObject2.optString(C7252a.c.f18375c);
            String optString5 = optJSONObject2.optString("html");
            if (TextUtils.isEmpty(optString3) && TextUtils.isEmpty(optString4) && TextUtils.isEmpty(optString5)) {
                m27916c(obj2, "url is empty");
                return;
            }
            JSONArray optJSONArray = optJSONObject2.optJSONArray("campaigns");
            List<CampaignEx> arrayList = new ArrayList<>();
            if (optJSONArray != null && optJSONArray.length() > 0) {
                int length = optJSONArray.length();
                int i2 = 0;
                while (i2 < length) {
                    JSONArray jSONArray = optJSONArray;
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONArray.getJSONObject(i2));
                    if (parseCampaignWithBackData != null) {
                        parseCampaignWithBackData.setCampaignUnitId(optString);
                        arrayList.add(parseCampaignWithBackData);
                    }
                    i2++;
                    optJSONArray = jSONArray;
                }
            }
            String optString6 = optJSONObject2.optString("unitId");
            C8521c m28773a = C8521c.m28773a(optJSONObject2.optJSONObject("unitSetting"));
            if (m28773a != null) {
                m28773a.m28788a(optString6);
            }
            JSONObject optJSONObject3 = jSONObject.optJSONObject("rect");
            Rect rect2 = new Rect(-999, -999, -999, -999);
            if (optJSONObject3 != null) {
                try {
                    str = "OperateViews";
                } catch (Throwable th) {
                    th = th;
                    obj2 = obj;
                    rect = "OperateViews";
                    m27916c(obj2, th.getMessage());
                    C7712aa.m26192a(rect, "webviewLoad failed: " + th.getMessage());
                }
                try {
                    Rect rect3 = new Rect(optJSONObject3.optInt(TtmlNode.LEFT, -999), optJSONObject3.optInt("top", -999), optJSONObject3.optInt(TtmlNode.RIGHT, -999), optJSONObject3.optInt("bottom", -999));
                    int optInt2 = optJSONObject3.optInt("width");
                    optInt = optJSONObject3.optInt("height");
                    rect = rect3;
                    obj2 = optInt2;
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = obj;
                    rect = str;
                    m27916c(obj2, th.getMessage());
                    C7712aa.m26192a(rect, "webviewLoad failed: " + th.getMessage());
                }
            } else {
                str = "OperateViews";
                optInt = 0;
                obj2 = 0;
                rect = rect2;
            }
            int optInt3 = optJSONObject2.optInt("refreshCache", 0);
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            try {
                if (m27945b.containsKey(optString2)) {
                    View view = m27945b.get(optString2);
                    if (view instanceof MBridgeBTWebView) {
                        MBridgeBTWebView mBridgeBTWebView = (MBridgeBTWebView) view;
                        mBridgeBTWebView.setHtml(optString5);
                        mBridgeBTWebView.setFilePath(optString4);
                        mBridgeBTWebView.setFileURL(optString3);
                        mBridgeBTWebView.setRect(rect);
                        mBridgeBTWebView.setLayout(obj2, optInt);
                        mBridgeBTWebView.setCampaigns(arrayList);
                        mBridgeBTWebView.setRewardUnitSetting(m28773a);
                        mBridgeBTWebView.webviewLoad(optInt3);
                        Object obj3 = obj;
                        try {
                            m27937a(obj3, optString2);
                            String str2 = str;
                            C7712aa.m26192a(str2, "webviewLoad instanceId = " + optString2);
                            obj2 = obj3;
                            rect = str2;
                        } catch (Throwable th3) {
                            th = th3;
                            obj2 = obj3;
                            rect = str;
                            m27916c(obj2, th.getMessage());
                            C7712aa.m26192a(rect, "webviewLoad failed: " + th.getMessage());
                        }
                    } else {
                        Object obj4 = obj;
                        String str3 = str;
                        m27916c(obj4, "view not exist");
                        C7712aa.m26192a(str3, "webviewLoad failed: view not exist instanceId = " + optString2);
                        obj2 = obj4;
                        rect = str3;
                    }
                } else {
                    Object obj5 = obj;
                    String str4 = str;
                    m27916c(obj5, "instanceId not exist");
                    C7712aa.m26192a(str4, "webviewLoad failed: instanceId not exist instanceId = " + optString2);
                    obj2 = obj5;
                    rect = str4;
                }
            } catch (Throwable th4) {
                th = th4;
                m27916c(obj2, th.getMessage());
                C7712aa.m26192a(rect, "webviewLoad failed: " + th.getMessage());
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: u */
    public final void m27972u(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTWebView) {
                    if (((MBridgeBTWebView) view).webviewReload()) {
                        m27937a(obj, optString2);
                        C7712aa.m26192a("OperateViews", "webviewReload instanceId = " + optString2);
                        return;
                    }
                    m27916c(obj, "reload failed");
                    C7712aa.m26192a("OperateViews", "webviewReload failed reload failed instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "webviewReload failed view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "webviewReload failed instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "webviewReload failed: " + th.getMessage());
        }
    }

    /* renamed from: v */
    public final void m27973v(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTWebView) {
                    if (((MBridgeBTWebView) view).webviewGoBack()) {
                        m27937a(obj, optString2);
                        C7712aa.m26192a("OperateViews", "webviewGoBack instanceId = " + optString2);
                        return;
                    }
                    m27916c(obj, "webviewGoBack failed");
                    C7712aa.m26192a("OperateViews", "webviewGoBack failed instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "webviewGoBack failed view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "webviewGoBack failed instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "webviewGoBack failed: " + th.getMessage());
        }
    }

    /* renamed from: w */
    public final void m27974w(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTWebView) {
                    if (((MBridgeBTWebView) view).webviewGoForward()) {
                        m27937a(obj, optString2);
                        C7712aa.m26192a("OperateViews", "webviewGoForward instanceId = " + optString2);
                        return;
                    }
                    m27916c(obj, "webviewGoForward failed");
                    C7712aa.m26192a("OperateViews", "webviewGoForward failed instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "view not exist");
                C7712aa.m26192a("OperateViews", "webviewGoForward failed view not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "webviewGoForward failed instanceId not exist instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "webviewGoForward failed: " + th.getMessage());
        }
    }

    /* renamed from: x */
    public final void m27975x(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).play();
                    m27937a(obj, optString2);
                    C7712aa.m26192a("OperateViews", "playerPlay success");
                    return;
                } else {
                    m27916c(obj, "instanceId is not player");
                    C7712aa.m26192a("OperateViews", "playerPlay failed instanceId is not player instanceId = " + optString2);
                    return;
                }
            }
            m27916c(obj, "instanceId not exit");
            C7712aa.m26192a("OperateViews", "playerPlay failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "playerPlay failed: " + th.getMessage());
        }
    }

    /* renamed from: y */
    public final void m27976y(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).pause();
                    m27937a(obj, optString2);
                    C7712aa.m26192a("OperateViews", "playerPause success");
                    return;
                } else {
                    m27916c(obj, "instanceId is not player");
                    C7712aa.m26192a("OperateViews", "playerPause failed instanceId is not player instanceId = " + optString2);
                    return;
                }
            }
            m27916c(obj, "instanceId not exit");
            C7712aa.m26192a("OperateViews", "playerPause failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "playerPause failed: " + th.getMessage());
        }
    }

    /* renamed from: z */
    public final void m27977z(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).resume();
                    m27937a(obj, optString2);
                    C7712aa.m26192a("OperateViews", "playerResume success");
                    return;
                } else {
                    m27916c(obj, "instanceId is not player");
                    C7712aa.m26192a("OperateViews", "playerResume failed instanceId is not player instanceId = " + optString2);
                    return;
                }
            }
            m27916c(obj, "instanceId not exit");
            C7712aa.m26192a("OperateViews", "playerResume failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "playerResume failed: " + th.getMessage());
        }
    }

    /* renamed from: A */
    public final void m27918A(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    ((MBridgeBTVideoView) view).stop();
                    m27937a(obj, optString2);
                    C7712aa.m26192a("OperateViews", "playerStop success");
                    return;
                } else {
                    m27916c(obj, "instanceId is not player");
                    C7712aa.m26192a("OperateViews", "playerStop failed instanceId is not player instanceId = " + optString2);
                    return;
                }
            }
            m27916c(obj, "instanceId not exit");
            C7712aa.m26192a("OperateViews", "playerStop failed instanceId not exit instanceId = " + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "playerStop failed: " + th.getMessage());
        }
    }

    /* renamed from: B */
    public final void m27919B(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
            }
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
        }
    }

    /* renamed from: C */
    public final void m27920C(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    if (((MBridgeBTVideoView) view).playMute()) {
                        m27937a(obj, optString2);
                        C7712aa.m26192a("OperateViews", "playerMute success");
                        return;
                    } else {
                        m27916c(obj, "set mute failed");
                        C7712aa.m26192a("OperateViews", "playerMute failed set mute failed");
                        return;
                    }
                }
                m27916c(obj, "instanceId is not player");
                C7712aa.m26192a("OperateViews", "playerMute failed: instanceId is not player");
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "playerMute failed: instanceId is not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "playerMute failed: " + th.getMessage());
        }
    }

    /* renamed from: D */
    public final void m27921D(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    if (((MBridgeBTVideoView) view).playUnMute()) {
                        m27937a(obj, optString2);
                        m27914a(obj, "onUnmute", optString2);
                        C7712aa.m26192a("OperateViews", "playerUnmute successed");
                        return;
                    } else {
                        m27937a(obj, "set unmute failed");
                        C7712aa.m26192a("OperateViews", "playerUnmute failed: set unmute failed");
                        return;
                    }
                }
                m27916c(obj, "instanceId is not player");
                C7712aa.m26192a("OperateViews", "playerUnmute failed: instanceId is not player");
                return;
            }
            m27916c(obj, "instanceId not exit");
            C7712aa.m26192a("OperateViews", "playerUnmute failed: instanceId not exit");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "playerUnmute failed: " + th.getMessage());
        }
    }

    /* renamed from: E */
    public final void m27922E(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBridgeBTVideoView) {
                    int mute = ((MBridgeBTVideoView) view).getMute();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", f23105i);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("id", optString2);
                    jSONObject3.put(CampaignEx.JSON_NATIVE_VIDEO_MUTE, mute);
                    jSONObject2.put("data", jSONObject3);
                    C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    C7712aa.m26192a("OperateViews", "playerGetMuteState successed mute = " + mute);
                    return;
                }
                m27916c(obj, "instanceId is not player");
                C7712aa.m26192a("OperateViews", "playerGetMuteState failed instanceId is not player");
                return;
            }
            m27916c(obj, "instanceId not exist");
            C7712aa.m26192a("OperateViews", "playerGetMuteState failed instanceId not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "playerGetMuteState failed: " + th.getMessage());
        }
    }

    /* renamed from: F */
    public final void m27923F(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
            }
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
        }
    }

    /* renamed from: G */
    public final void m27924G(Object obj, JSONObject jSONObject) {
        try {
            jSONObject.optString("unitId");
            jSONObject.optString("id");
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
            } else {
                m27916c(obj, "android mediaPlayer not support setScaleType");
            }
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
        }
    }

    /* renamed from: H */
    public final void m27925H(Object obj, JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBTempContainer) {
                    ((MBTempContainer) view).preload();
                    m27937a(obj, optString2);
                    return;
                } else {
                    m27916c(obj, "view not exist");
                    return;
                }
            }
            m27916c(obj, "instanceId not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "preloadSubPlayTemplateView failed: " + th.getMessage());
        }
    }

    /* renamed from: I */
    public final void m27926I(Object obj, JSONObject jSONObject) {
        C8219a unused;
        try {
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            String m27917h = m27917h(optString2);
            if (TextUtils.isEmpty(m27917h)) {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    m27917h = c7877a.f21918a.getRid();
                }
            }
            if (jSONObject.optJSONObject("data") == null) {
                m27916c(obj, "data is empty");
                return;
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, m27917h);
            if (m27945b.size() > 0) {
                MBridgeBTContainer mBridgeBTContainer = null;
                for (View view : m27945b.values()) {
                    if (view instanceof MBridgeBTContainer) {
                        mBridgeBTContainer = (MBridgeBTContainer) view;
                    } else if (view instanceof MBridgeBTWebView) {
                        ((MBridgeBTWebView) view).onDestory();
                    } else if (view instanceof MBridgeBTVideoView) {
                        ((MBridgeBTVideoView) view).getInstanceId();
                        unused = C8219a.a.f23092a;
                        ((MBridgeBTVideoView) view).onDestory();
                    } else if (view instanceof MBTempContainer) {
                        ((MBTempContainer) view).onDestroy();
                    }
                }
                if (mBridgeBTContainer != null) {
                    mBridgeBTContainer.onAdClose();
                    f23097a.remove(m27945b);
                    m27945b.clear();
                    f23097a.remove(optString + "_" + m27917h);
                    m27937a(obj, optString2);
                    return;
                }
                m27916c(obj, "not found MBridgeBTContainer");
                C7712aa.m26192a("OperateViews", "closeAd successed");
                return;
            }
            m27916c(obj, "unitId or instanceId not exist");
            C7712aa.m26192a("OperateViews", "closeAd failed: unitId or instanceId not exist unitId = " + optString);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "closeAd failed: " + th.getMessage());
        }
    }

    /* renamed from: J */
    public final void m27927J(Object obj, JSONObject jSONObject) {
        try {
            C7877a c7877a = (C7877a) obj;
            String rid = c7877a.f21918a != null ? c7877a.f21918a.getRid() : "";
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString(C7198a.h.f17604k0);
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            LinkedHashMap<String, View> m27945b = m27945b(optString, rid);
            if (m27945b != null && m27945b.size() > 0) {
                for (View view : m27945b.values()) {
                    if (view instanceof MBridgeBTWebView) {
                        ((MBridgeBTWebView) view).broadcast(optString2, optJSONObject);
                    }
                    if (view instanceof MBridgeBTLayout) {
                        ((MBridgeBTLayout) view).broadcast(optString2, optJSONObject);
                    }
                }
                m27937a(obj, "");
                return;
            }
            m27916c(obj, "unitId not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "broadcast failed: " + th.getMessage());
        }
    }

    /* renamed from: K */
    public final void m27928K(Object obj, JSONObject jSONObject) {
        String str;
        C8515c c8515c;
        String str2;
        try {
            C7877a c7877a = (C7877a) obj;
            String rid = c7877a.f21918a != null ? c7877a.f21918a.getRid() : "";
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            String optString3 = optJSONObject.optString("userId");
            boolean optBoolean = optJSONObject.optBoolean("expired");
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("reward");
            String optString4 = optJSONObject.optString("extra");
            if (optJSONObject2 != null) {
                str = "setSubPlayTemplateInfo failed: unitId not exist instanceId = ";
                c8515c = new C8515c(optJSONObject2.optString("name"), optJSONObject2.optInt("amount"));
                str2 = optJSONObject2.optString("id");
            } else {
                str = "setSubPlayTemplateInfo failed: unitId not exist instanceId = ";
                c8515c = null;
                str2 = "";
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, rid);
            if (m27945b.size() > 0 && f23101e.containsKey(optString2)) {
                View view = m27945b.get(optString2);
                if (view instanceof MBTempContainer) {
                    MBTempContainer mBTempContainer = (MBTempContainer) view;
                    mBTempContainer.setReward(c8515c);
                    mBTempContainer.setUserId(optString3);
                    mBTempContainer.setRewardId(str2);
                    mBTempContainer.setCampaignExpired(optBoolean);
                    if (!TextUtils.isEmpty(optString4)) {
                        mBTempContainer.setDeveloperExtraData(optString4);
                    }
                    m27937a(obj, optString2);
                    C7712aa.m26192a("OperateViews", "setSubPlayTemplateInfo success instanceId = " + optString2);
                    return;
                }
                m27916c(obj, "instanceId not exist");
                C7712aa.m26192a("OperateViews", "setSubPlayTemplateInfo failed: instanceId not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "unitId not exist");
            C7712aa.m26192a("OperateViews", str + optString2);
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "setSubPlayTemplateInfo failed: " + th.getMessage());
        }
    }

    /* renamed from: L */
    public final void m27929L(Object obj, JSONObject jSONObject) {
        try {
            C7877a c7877a = (C7877a) obj;
            String rid = c7877a.f21918a != null ? c7877a.f21918a.getRid() : "";
            String optString = jSONObject.optString("unitId");
            String optString2 = jSONObject.optString("id");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            String optString3 = optJSONObject.optString(C7198a.h.f17604k0);
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("eventData");
            if (optJSONObject2 == null) {
                optJSONObject2 = new JSONObject();
            }
            LinkedHashMap<String, View> m27945b = m27945b(optString, rid);
            if (m27945b.size() > 0) {
                View view = m27945b.get(optString2);
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt instanceof WindVaneWebView) {
                            C7883g.m27078a().m27080a((WebView) childAt, optString3, Base64.encodeToString(optJSONObject2.toString().getBytes(), 2));
                            m27937a(obj, optString2);
                            C7712aa.m26192a("OperateViews", "webviewFireEvent instanceId = " + optString2);
                            return;
                        }
                    }
                }
                m27916c(obj, "instanceId not exist");
                C7712aa.m26192a("OperateViews", "webviewFireEvent failed: instanceId not exist instanceId = " + optString2);
                return;
            }
            m27916c(obj, "unitId not exist");
            C7712aa.m26192a("OperateViews", "webviewFireEvent failed: unitId not exist");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "webviewFireEvent failed: " + th.getMessage());
        }
    }

    /* renamed from: M */
    public final void m27930M(Object obj, JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27916c(obj, "data is empty");
                return;
            }
            final CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject);
            if (parseCampaignWithBackData == null) {
                m27916c(obj, "data camapign is empty");
            } else {
                new Thread(new Runnable() { // from class: com.mbridge.msdk.video.bt.a.c.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C7549k m25353a = C7549k.m25353a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                            if (m25353a != null) {
                                if (!m25353a.m25356a(parseCampaignWithBackData.getId())) {
                                    C7594g c7594g = new C7594g();
                                    c7594g.m25485a(parseCampaignWithBackData.getId());
                                    c7594g.m25483a(parseCampaignWithBackData.getFca());
                                    c7594g.m25487b(parseCampaignWithBackData.getFcb());
                                    c7594g.m25491d(0);
                                    c7594g.m25489c(1);
                                    c7594g.m25484a(System.currentTimeMillis());
                                    m25353a.m25355a(c7594g);
                                } else {
                                    m25353a.m25359b(parseCampaignWithBackData.getId());
                                }
                            }
                            C8221c.m27913a(C8221c.this, parseCampaignWithBackData.getCampaignUnitId(), parseCampaignWithBackData);
                        } catch (Throwable th) {
                            C7712aa.m26196b("OperateViews", th.getMessage(), th);
                        }
                    }
                }).start();
                m27937a(obj, "");
            }
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
        }
    }

    /* renamed from: N */
    public final void m27931N(Object obj, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        File file;
        JSONObject jSONObject2 = new JSONObject();
        String str6 = "message";
        String str7 = "code";
        int i3 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "params is null");
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e2) {
                C7712aa.m26192a("OperateViews", e2.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put("message", "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray != null && jSONArray.length() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                int i4 = 0;
                while (i4 < length) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
                    String optString = jSONObject3.optString("ref", "");
                    int i5 = jSONObject3.getInt("type");
                    JSONObject jSONObject4 = new JSONObject();
                    JSONArray jSONArray3 = jSONArray;
                    if (i5 == i3 && !TextUtils.isEmpty(optString)) {
                        JSONObject jSONObject5 = new JSONObject();
                        C7600m m25385a = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25385a(optString);
                        if (m25385a != null) {
                            i2 = length;
                            C7712aa.m26192a("OperateViews", "VideoBean not null");
                            jSONObject5.put("type", 1);
                            str3 = str6;
                            try {
                                jSONObject5.put("videoDataLength", m25385a.m25581c());
                                String m25583e = m25385a.m25583e();
                                str4 = str7;
                                if (TextUtils.isEmpty(m25583e)) {
                                    try {
                                        C7712aa.m26192a("OperateViews", "VideoPath null");
                                        jSONObject5.put("path", "");
                                        jSONObject5.put("path4Web", "");
                                    } catch (Throwable th) {
                                        th = th;
                                        str = str3;
                                        str2 = str4;
                                        jSONObject2.put(str2, 1);
                                        jSONObject2.put(str, th.getLocalizedMessage());
                                        C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                    }
                                } else {
                                    C7712aa.m26192a("OperateViews", "VideoPath not null");
                                    jSONObject5.put("path", m25583e);
                                    jSONObject5.put("path4Web", m25583e);
                                }
                                if (m25385a.m25582d() == 5) {
                                    jSONObject5.put("downloaded", 1);
                                } else {
                                    jSONObject5.put("downloaded", 0);
                                }
                                jSONObject4.put(optString, jSONObject5);
                                jSONArray2.put(jSONObject4);
                            } catch (Throwable th2) {
                                th = th2;
                                str2 = str7;
                                str = str3;
                                jSONObject2.put(str2, 1);
                                jSONObject2.put(str, th.getLocalizedMessage());
                                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                            }
                        } else {
                            str3 = str6;
                            str4 = str7;
                            i2 = length;
                            C7712aa.m26192a("OperateViews", "VideoBean null");
                        }
                        i4++;
                        jSONArray = jSONArray3;
                        length = i2;
                        str6 = str3;
                        str7 = str4;
                        i3 = 1;
                    } else {
                        str3 = str6;
                        str4 = str7;
                        i2 = length;
                        if (i5 == 2 && !TextUtils.isEmpty(optString)) {
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("type", 2);
                            jSONObject6.put("path", C8528g.m28933a().m28939b(optString) == null ? "" : C8528g.m28933a().m28939b(optString));
                            jSONObject4.put(optString, jSONObject6);
                            jSONArray2.put(jSONObject4);
                        } else if (i5 == 3 && !TextUtils.isEmpty(optString)) {
                            try {
                                file = new File(optString);
                            } catch (Throwable th3) {
                                if (MBridgeConstans.DEBUG) {
                                    th3.printStackTrace();
                                }
                            }
                            if (file.exists() && file.isFile() && file.canRead()) {
                                C7712aa.m26192a("OperateViews", "getFileInfo Mraid file " + optString);
                                str5 = "file:////" + optString;
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("type", 3);
                                jSONObject7.put("path", str5);
                                jSONObject4.put(optString, jSONObject7);
                                jSONArray2.put(jSONObject4);
                            }
                            str5 = "";
                            JSONObject jSONObject72 = new JSONObject();
                            jSONObject72.put("type", 3);
                            jSONObject72.put("path", str5);
                            jSONObject4.put(optString, jSONObject72);
                            jSONArray2.put(jSONObject4);
                        } else if (i5 == 4 && !TextUtils.isEmpty(optString)) {
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("type", 4);
                            jSONObject8.put("path", C7716ae.m26226a(optString) == null ? "" : C7716ae.m26226a(optString));
                            jSONObject4.put(optString, jSONObject8);
                            jSONArray2.put(jSONObject4);
                        }
                        i4++;
                        jSONArray = jSONArray3;
                        length = i2;
                        str6 = str3;
                        str7 = str4;
                        i3 = 1;
                    }
                }
                str3 = str6;
                str4 = str7;
                jSONObject2.put("resource", jSONArray2);
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            }
            str3 = "message";
            str2 = "code";
            try {
                jSONObject2.put(str2, 1);
                str = str3;
                try {
                    try {
                        jSONObject2.put(str, "resource is null");
                        C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    } catch (JSONException e3) {
                        e = e3;
                        C7712aa.m26192a("OperateViews", e.getMessage());
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        jSONObject2.put(str2, 1);
                        jSONObject2.put(str, th.getLocalizedMessage());
                        C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    } catch (JSONException e4) {
                        C7712aa.m26192a("OperateViews", e4.getMessage());
                    }
                }
            } catch (JSONException e5) {
                e = e5;
                str = str3;
            } catch (Throwable th5) {
                th = th5;
                str = str3;
                jSONObject2.put(str2, 1);
                jSONObject2.put(str, th.getLocalizedMessage());
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th6) {
            th = th6;
            str = str6;
            str2 = str7;
        }
    }

    /* renamed from: b */
    public final void m27946b(Object obj, String str) {
        C7712aa.m26192a("OperateViews", "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                int optInt = jSONObject.optInt("type");
                String m26251a = C7717af.m26251a(jSONObject.optString("url"), "&tun=", C7748w.m26470y() + "");
                int optInt2 = jSONObject.optInt("report");
                if (optInt2 == 0) {
                    C7357a.m24457a(C7535b.m25216d().m25238g(), (CampaignEx) null, "", m26251a, false, optInt != 0);
                } else {
                    C7357a.m24458a(C7535b.m25216d().m25238g(), null, "", m26251a, false, optInt != 0, optInt2);
                }
            }
            try {
                m27937a(obj, "");
            } catch (Throwable th) {
                th = th;
                C7712aa.m26196b("OperateViews", "reportUrls", th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: O */
    public final void m27932O(Object obj, JSONObject jSONObject) {
        C7712aa.m26192a("OperateViews", "createNativeEC:" + jSONObject);
        try {
            String optString = jSONObject.optString("unitId");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject != null && !TextUtils.isEmpty(optString)) {
                String str = "";
                CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                if (parseCampaignWithBackData != null && !TextUtils.isEmpty(optString)) {
                    parseCampaignWithBackData.setCampaignUnitId(optString);
                    str = parseCampaignWithBackData.getRequestId();
                }
                C8521c m28773a = C8521c.m28773a(optJSONObject.optJSONObject("unitSetting"));
                if (m28773a != null) {
                    m28773a.m28788a(optString);
                }
                MBridgeBTNativeEC mBridgeBTNativeEC = new MBridgeBTNativeEC(C7535b.m25216d().m25238g());
                mBridgeBTNativeEC.setCampaign(parseCampaignWithBackData);
                C8404j c8404j = new C8404j(null, parseCampaignWithBackData);
                c8404j.mo28513a(optString);
                mBridgeBTNativeEC.setJSCommon(c8404j);
                mBridgeBTNativeEC.setUnitId(optString);
                mBridgeBTNativeEC.setRewardUnitSetting(m28773a);
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    str = windVaneWebView.getRid();
                    mBridgeBTNativeEC.setCreateWebView(windVaneWebView);
                }
                LinkedHashMap<String, View> m27945b = m27945b(optString, str);
                String m27944b = m27944b();
                f23098b.put(m27944b, str);
                mBridgeBTNativeEC.setInstanceId(m27944b);
                m27945b.put(m27944b, mBridgeBTNativeEC);
                mBridgeBTNativeEC.preLoadData();
                if (parseCampaignWithBackData == null) {
                    m27916c(obj, "campaign is null");
                    C7712aa.m26192a("OperateViews", "createNativeEC failed");
                    return;
                } else {
                    m27937a(obj, m27944b);
                    C7712aa.m26192a("OperateViews", "createNativeEC instanceId = " + m27944b);
                    return;
                }
            }
            m27916c(obj, "unitId or data is empty");
        } catch (Throwable th) {
            m27916c(obj, th.getMessage());
            C7712aa.m26192a("OperateViews", "createNativeEC failed：" + th.getMessage());
        }
    }

    /* renamed from: a */
    public final void m27934a(int i2, int i3, int i4, int i5, int i6) {
        C7712aa.m26192a("OperateViews", "OperateViews setNotchString = " + String.format("%1$s-%2$s-%3$s-%4$s-%5$s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        f23107k = C7740o.m26386a(i2, i3, i4, i5, i6);
        f23108l = i2;
        f23109m = i3;
        f23110n = i4;
        f23111o = i5;
        f23112p = i6;
    }

    /* renamed from: a */
    static /* synthetic */ void m27913a(C8221c c8221c, String str, CampaignEx campaignEx) {
        if (C7608d.f20512d == null || TextUtils.isEmpty(campaignEx.getId())) {
            return;
        }
        C7608d.m25660a(str, campaignEx, "reward");
    }
}
