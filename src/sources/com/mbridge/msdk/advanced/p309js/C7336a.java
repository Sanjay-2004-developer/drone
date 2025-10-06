package com.mbridge.msdk.advanced.p309js;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7600m;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7554p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7716ae;
import com.mbridge.msdk.mbsignalcommon.communication.C7868b;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import com.mbridge.msdk.videocommon.download.C8528g;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NativeAdvancedJsUtils.java */
/* renamed from: com.mbridge.msdk.advanced.js.a */
/* loaded from: classes3.dex */
public final class C7336a {

    /* renamed from: a */
    private static String f18866a = "NativeAdvancedJsUtils";

    /* renamed from: a */
    public static void m24169a(Object obj, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        JSONArray jSONArray;
        int i2;
        String str4;
        File file;
        String str5 = "";
        JSONObject jSONObject2 = new JSONObject();
        String str6 = "message";
        int i3 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "params is null");
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e2) {
                C7712aa.m26192a(f18866a, e2.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put("message", "");
            JSONArray jSONArray2 = jSONObject.getJSONArray("resource");
            try {
                if (jSONArray2 != null && jSONArray2.length() > 0) {
                    JSONArray jSONArray3 = new JSONArray();
                    int length = jSONArray2.length();
                    int i4 = 0;
                    while (i4 < length) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i4);
                        String optString = jSONObject3.optString("ref", str5);
                        int i5 = jSONObject3.getInt("type");
                        JSONObject jSONObject4 = new JSONObject();
                        if (i5 == i3 && !TextUtils.isEmpty(optString)) {
                            JSONObject jSONObject5 = new JSONObject();
                            C7600m m25385a = C7554p.m25381a(C7546h.m25341a(C7535b.m25216d().m25238g())).m25385a(optString);
                            if (m25385a != null) {
                                jSONArray = jSONArray2;
                                i2 = length;
                                C7712aa.m26192a(f18866a, "VideoBean not null");
                                jSONObject5.put("type", 1);
                                jSONObject5.put("videoDataLength", m25385a.m25581c());
                                String m25583e = m25385a.m25583e();
                                str3 = str6;
                                if (TextUtils.isEmpty(m25583e)) {
                                    C7712aa.m26192a(f18866a, "VideoPath null");
                                    jSONObject5.put("path", str5);
                                    jSONObject5.put("path4Web", str5);
                                    str2 = str5;
                                } else {
                                    str2 = str5;
                                    C7712aa.m26192a(f18866a, "VideoPath not null");
                                    jSONObject5.put("path", m25583e);
                                    jSONObject5.put("path4Web", m25583e);
                                }
                                if (m25385a.m25582d() == 5) {
                                    jSONObject5.put("downloaded", 1);
                                } else {
                                    jSONObject5.put("downloaded", 0);
                                }
                                jSONObject4.put(optString, jSONObject5);
                                jSONArray3.put(jSONObject4);
                            } else {
                                str2 = str5;
                                str3 = str6;
                                jSONArray = jSONArray2;
                                i2 = length;
                                C7712aa.m26192a(f18866a, "VideoBean null");
                            }
                        } else {
                            str2 = str5;
                            str3 = str6;
                            jSONArray = jSONArray2;
                            i2 = length;
                            if (i5 == 2 && !TextUtils.isEmpty(optString)) {
                                JSONObject jSONObject6 = new JSONObject();
                                jSONObject6.put("type", 2);
                                jSONObject6.put("path", C8528g.m28933a().m28939b(optString) == null ? str2 : C8528g.m28933a().m28939b(optString));
                                jSONObject4.put(optString, jSONObject6);
                                jSONArray3.put(jSONObject4);
                            } else if (i5 == 3 && !TextUtils.isEmpty(optString)) {
                                try {
                                    file = new File(optString);
                                } catch (Throwable th) {
                                    if (MBridgeConstans.DEBUG) {
                                        th.printStackTrace();
                                    }
                                }
                                if (file.exists() && file.isFile() && file.canRead()) {
                                    C7712aa.m26192a(f18866a, "getFileInfo Mraid file " + optString);
                                    str4 = "file:////" + optString;
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("type", 3);
                                    jSONObject7.put("path", str4);
                                    jSONObject4.put(optString, jSONObject7);
                                    jSONArray3.put(jSONObject4);
                                }
                                str4 = str2;
                                JSONObject jSONObject72 = new JSONObject();
                                jSONObject72.put("type", 3);
                                jSONObject72.put("path", str4);
                                jSONObject4.put(optString, jSONObject72);
                                jSONArray3.put(jSONObject4);
                            } else if (i5 == 4 && !TextUtils.isEmpty(optString)) {
                                JSONObject jSONObject8 = new JSONObject();
                                jSONObject8.put("type", 4);
                                jSONObject8.put("path", C7716ae.m26226a(optString) == null ? str2 : C7716ae.m26226a(optString));
                                jSONObject4.put(optString, jSONObject8);
                                jSONArray3.put(jSONObject4);
                            }
                        }
                        i4++;
                        jSONArray2 = jSONArray;
                        length = i2;
                        str6 = str3;
                        str5 = str2;
                        i3 = 1;
                    }
                    jSONObject2.put("resource", jSONArray3);
                    C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    return;
                }
                try {
                    jSONObject2.put("code", 1);
                    str = "message";
                    try {
                        try {
                            jSONObject2.put(str, "resource is null");
                            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        } catch (JSONException e3) {
                            e = e3;
                            C7712aa.m26192a(f18866a, e.getMessage());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            jSONObject2.put("code", 1);
                            jSONObject2.put(str, th.getLocalizedMessage());
                            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        } catch (JSONException e4) {
                            C7712aa.m26192a(f18866a, e4.getMessage());
                        }
                    }
                } catch (JSONException e5) {
                    e = e5;
                    str = "message";
                }
            } catch (Throwable th3) {
                th = th3;
                str = str3;
                jSONObject2.put("code", 1);
                jSONObject2.put(str, th.getLocalizedMessage());
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th4) {
            th = th4;
            str = str6;
        }
    }

    /* renamed from: a */
    public static void m24166a(WebView webView, String str, String str2) {
        C7883g.m27078a().m27080a(webView, str, str2);
    }

    /* renamed from: a */
    public static void m24167a(WebView webView, String str, String str2, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sq", 1);
            jSONObject.put(C7198a.h.f17597h, str);
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(str2, obj);
                jSONObject.put("params", jSONObject2);
            }
            if (TextUtils.isEmpty(str2) && obj != null) {
                jSONObject.put("params", obj);
            }
            C7883g.m27078a().m27080a(webView, "thirdPartyCalled", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m24165a(WebView webView) {
        C7712aa.m26198d(f18866a, "fireOnSignalCommunication");
        C7883g.m27078a().m27079a(webView);
    }

    /* renamed from: a */
    public static void m24168a(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", C7868b.f21881b);
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            C7712aa.m26192a(f18866a, e2.getMessage());
        }
    }
}
