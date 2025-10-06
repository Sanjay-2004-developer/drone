package com.mbridge.msdk.advanced.js;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.p;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NativeAdvancedJsUtils.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static String f12215a = "NativeAdvancedJsUtils";

    public static void a(Object obj, JSONObject jSONObject) {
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
                g.a().a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e2) {
                aa.a(f12215a, e2.getMessage());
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
                            m a2 = p.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g())).a(optString);
                            if (a2 != null) {
                                jSONArray = jSONArray2;
                                i2 = length;
                                aa.a(f12215a, "VideoBean not null");
                                jSONObject5.put("type", 1);
                                jSONObject5.put("videoDataLength", a2.c());
                                String e3 = a2.e();
                                str3 = str6;
                                if (TextUtils.isEmpty(e3)) {
                                    aa.a(f12215a, "VideoPath null");
                                    jSONObject5.put("path", str5);
                                    jSONObject5.put("path4Web", str5);
                                    str2 = str5;
                                } else {
                                    str2 = str5;
                                    aa.a(f12215a, "VideoPath not null");
                                    jSONObject5.put("path", e3);
                                    jSONObject5.put("path4Web", e3);
                                }
                                if (a2.d() == 5) {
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
                                aa.a(f12215a, "VideoBean null");
                            }
                        } else {
                            str2 = str5;
                            str3 = str6;
                            jSONArray = jSONArray2;
                            i2 = length;
                            if (i5 == 2 && !TextUtils.isEmpty(optString)) {
                                JSONObject jSONObject6 = new JSONObject();
                                jSONObject6.put("type", 2);
                                jSONObject6.put("path", com.mbridge.msdk.videocommon.download.g.a().b(optString) == null ? str2 : com.mbridge.msdk.videocommon.download.g.a().b(optString));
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
                                    aa.a(f12215a, "getFileInfo Mraid file " + optString);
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
                                jSONObject8.put("path", ae.a(optString) == null ? str2 : ae.a(optString));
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
                    g.a().a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    return;
                }
                try {
                    jSONObject2.put("code", 1);
                    str = "message";
                    try {
                        try {
                            jSONObject2.put(str, "resource is null");
                            g.a().a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        } catch (JSONException e4) {
                            e = e4;
                            aa.a(f12215a, e.getMessage());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            jSONObject2.put("code", 1);
                            jSONObject2.put(str, th.getLocalizedMessage());
                            g.a().a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        } catch (JSONException e5) {
                            aa.a(f12215a, e5.getMessage());
                        }
                    }
                } catch (JSONException e6) {
                    e = e6;
                    str = "message";
                }
            } catch (Throwable th3) {
                th = th3;
                str = str3;
                jSONObject2.put("code", 1);
                jSONObject2.put(str, th.getLocalizedMessage());
                g.a().a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th4) {
            th = th4;
            str = str6;
        }
    }

    public static void a(WebView webView, String str, String str2) {
        g.a().a(webView, str, str2);
    }

    public static void a(WebView webView, String str, String str2, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sq", 1);
            jSONObject.put(a.h.f11160h, str);
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(str2, obj);
                jSONObject.put("params", jSONObject2);
            }
            if (TextUtils.isEmpty(str2) && obj != null) {
                jSONObject.put("params", obj);
            }
            g.a().a(webView, "thirdPartyCalled", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static void a(WebView webView) {
        aa.d(f12215a, "fireOnSignalCommunication");
        g.a().a(webView);
    }

    public static void a(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", com.mbridge.msdk.mbsignalcommon.communication.b.f14895b);
            g.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            aa.a(f12215a, e2.getMessage());
        }
    }
}
