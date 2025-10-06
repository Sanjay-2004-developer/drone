package com.ironsource.environment.globaldata;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.globaldata.C6894a;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.environment.globaldata.c */
/* loaded from: classes3.dex */
public class C6896c {

    /* renamed from: a */
    private static final String f14713a = "adunit_data";

    /* renamed from: a */
    private JSONObject m20583a(Context context, C6894a.a aVar) throws JSONException {
        String name = aVar.name();
        JSONObject m20579b = C6895b.m20568a().m20579b(context);
        JSONObject optJSONObject = m20579b.optJSONObject(f14713a);
        JSONObject m20585a = m20585a(m20579b);
        if (optJSONObject != null && optJSONObject.optJSONObject(name) != null) {
            JSONObject jSONObject = optJSONObject.getJSONObject(name);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                m20585a.putOpt(next, jSONObject.opt(next));
            }
        }
        return m20585a;
    }

    /* renamed from: a */
    private JSONObject m20584a(Context context, List<String> list) throws JSONException {
        return m20586a(m20585a(C6895b.m20568a().m20579b(context)), (String[]) list.toArray(new String[list.size()]));
    }

    /* renamed from: a */
    private JSONObject m20585a(JSONObject jSONObject) {
        jSONObject.remove(f14713a);
        return jSONObject;
    }

    /* renamed from: a */
    private JSONObject m20586a(JSONObject jSONObject, String[] strArr) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        for (String str : strArr) {
            if (jSONObject.has(str)) {
                jSONObject2.put(str, jSONObject.opt(str));
            }
        }
        return jSONObject2;
    }

    /* renamed from: a */
    public JSONObject m20587a(Context context, String[] strArr) throws JSONException {
        return m20586a(m20585a(C6895b.m20568a().m20579b(context)), strArr);
    }

    /* renamed from: a */
    public JSONObject m20588a(List<String> list) throws JSONException {
        return m20584a(ContextProvider.getInstance().getApplicationContext(), list);
    }

    /* renamed from: a */
    public JSONObject m20589a(List<String> list, C6894a.a aVar) throws JSONException {
        return m20586a(m20583a(ContextProvider.getInstance().getApplicationContext(), aVar), (String[]) list.toArray(new String[list.size()]));
    }

    /* renamed from: a */
    public JSONObject m20590a(String[] strArr) throws JSONException {
        return m20586a(m20585a(C6895b.m20568a().m20579b(ContextProvider.getInstance().getApplicationContext())), strArr);
    }
}
