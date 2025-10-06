package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.data.d;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface r {

    public interface a {
        void a(l.a aVar);
    }

    public interface b {
        void a(v vVar);
    }

    void a(Activity activity);

    void a(Context context);

    void a(l.c cVar, a aVar);

    void a(com.ironsource.sdk.data.c cVar);

    void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.b bVar);

    void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2);

    void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.b bVar);

    void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.c cVar2);

    void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.d dVar);

    void a(String str, String str2, Map<String, String> map, q.e eVar);

    void a(String str, String str2, q.e eVar);

    void a(String str, r.c cVar);

    void a(Map<String, String> map, q.e eVar);

    void a(JSONObject jSONObject);

    void a(JSONObject jSONObject, r.b bVar);

    void a(JSONObject jSONObject, r.c cVar);

    void a(JSONObject jSONObject, r.d dVar);

    boolean a(String str);

    void b();

    void b(Context context);

    void b(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2);

    void b(JSONObject jSONObject);

    @Deprecated
    void c();

    void d();

    void destroy();

    void e();

    d.c getType();
}
