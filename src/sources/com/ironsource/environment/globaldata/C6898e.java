package com.ironsource.environment.globaldata;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.globaldata.C6894a;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.environment.globaldata.e */
/* loaded from: classes3.dex */
public class C6898e {

    /* renamed from: a */
    private static final String f14715a = "adunit_data";

    /* renamed from: a */
    public void m20597a(Context context) {
        C6895b.m20568a().m20582c(context);
    }

    /* renamed from: a */
    public void m20598a(String str, C6894a.a aVar) {
        JSONObject optJSONObject;
        try {
            String name = aVar.name();
            C6895b m20568a = C6895b.m20568a();
            JSONObject optJSONObject2 = m20568a.m20579b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f14715a);
            if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject(name)) == null || optJSONObject.remove(str) == null) {
                return;
            }
            m20568a.m20581b(f14715a, optJSONObject2.put(name, optJSONObject));
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    public void m20599a(String str, Object obj) {
        C6895b.m20568a().m20581b(str, obj);
    }

    /* renamed from: a */
    public void m20600a(String str, Object obj, C6894a.a aVar) {
        try {
            String name = aVar.name();
            C6895b m20568a = C6895b.m20568a();
            JSONObject optJSONObject = m20568a.m20579b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f14715a);
            if (optJSONObject == null) {
                m20568a.m20581b(f14715a, new JSONObject().put(name, new JSONObject().put(str, obj)));
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(name);
            if (optJSONObject2 == null) {
                m20568a.m20581b(f14715a, optJSONObject.put(name, new JSONObject().put(str, obj)));
            } else {
                m20568a.m20581b(f14715a, optJSONObject.put(name, optJSONObject2.put(str, obj)));
            }
        } catch (JSONException unused) {
        }
    }

    /* renamed from: a */
    public void m20601a(String str, JSONObject jSONObject) {
        C6895b.m20568a().m20577a(str, jSONObject);
    }

    /* renamed from: a */
    public void m20602a(Map<String, Object> map) {
        C6895b.m20568a().m20578a(map);
    }
}
