package com.ironsource.sdk;

import android.app.Activity;
import java.util.Map;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes3.dex */
public interface g {
    void a(Activity activity);

    void a(Activity activity, Map<String, String> map);

    void a(String str, String str2, int i2);

    void a(String str, String str2, String str3, Map<String, String> map, q.c cVar);

    void a(String str, String str2, String str3, Map<String, String> map, q.f fVar);

    void a(String str, String str2, Map<String, String> map, q.e eVar);

    void a(String str, String str2, q.e eVar);

    void a(JSONObject jSONObject);

    boolean a(String str);

    void b(JSONObject jSONObject);

    void c(JSONObject jSONObject);

    void d(JSONObject jSONObject);

    void onPause(Activity activity);

    void onResume(Activity activity);
}
