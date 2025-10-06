package com.ironsource.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.data.C7248f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.utils.b */
/* loaded from: classes3.dex */
public class C7292b {

    /* renamed from: b */
    private static final String f18586b = "b";

    /* renamed from: c */
    private static final String f18587c = "supersonic_shared_preferen";

    /* renamed from: d */
    private static final String f18588d = "version";

    /* renamed from: e */
    private static final String f18589e = "back_button_state";

    /* renamed from: f */
    private static final String f18590f = "search_keys";

    /* renamed from: g */
    private static final String f18591g = "^\\d+_\\d+$";

    /* renamed from: h */
    private static C7292b f18592h;

    /* renamed from: a */
    private SharedPreferences f18593a;

    private C7292b(Context context) {
        this.f18593a = context.getSharedPreferences(f18587c, 0);
    }

    /* renamed from: a */
    public static synchronized C7292b m23824a(Context context) {
        C7292b c7292b;
        synchronized (C7292b.class) {
            if (f18592h == null) {
                f18592h = new C7292b(context);
            }
            c7292b = f18592h;
        }
        return c7292b;
    }

    /* renamed from: b */
    private boolean m23825b(String str) {
        return str.matches(f18591g);
    }

    /* renamed from: e */
    public static synchronized C7292b m23826e() {
        C7292b c7292b;
        synchronized (C7292b.class) {
            c7292b = f18592h;
        }
        return c7292b;
    }

    /* renamed from: a */
    public String m23827a(String str) {
        String string = this.f18593a.getString(str, null);
        return string != null ? string : JsonUtils.EMPTY_JSON;
    }

    /* renamed from: a */
    public ArrayList<String> m23828a() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = (String[]) this.f18593a.getAll().keySet().toArray(new String[0]);
        SharedPreferences.Editor edit = this.f18593a.edit();
        for (String str : strArr) {
            if (m23825b(str)) {
                arrayList.add(str);
                edit.remove(str);
            }
        }
        edit.apply();
        return arrayList;
    }

    /* renamed from: a */
    public void m23829a(String str, String str2) {
        SharedPreferences.Editor edit = this.f18593a.edit();
        edit.putString(str, str2);
        edit.apply();
    }

    /* renamed from: a */
    public boolean m23830a(String str, String str2, String str3) {
        String string = this.f18593a.getString("ssaUserData", null);
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.isNull(str2)) {
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
            if (jSONObject2.isNull(str3)) {
                return false;
            }
            jSONObject2.getJSONObject(str3).put("timestamp", str);
            SharedPreferences.Editor edit = this.f18593a.edit();
            edit.putString("ssaUserData", jSONObject.toString());
            edit.apply();
            return true;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public C7246d.a m23831b() {
        int parseInt = Integer.parseInt(this.f18593a.getString(f18589e, "2"));
        return parseInt == 0 ? C7246d.a.None : parseInt == 1 ? C7246d.a.Device : parseInt == 2 ? C7246d.a.Controller : C7246d.a.Controller;
    }

    /* renamed from: c */
    public String m23832c() {
        return this.f18593a.getString(f18588d, "-1");
    }

    /* renamed from: c */
    public void m23833c(String str) {
        SharedPreferences.Editor edit = this.f18593a.edit();
        edit.putString(f18589e, str);
        edit.apply();
    }

    /* renamed from: d */
    public List<String> m23834d() {
        String string = this.f18593a.getString(f18590f, null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            C7248f c7248f = new C7248f(string);
            if (c7248f.m23536a(C7198a.h.f17575R)) {
                try {
                    arrayList.addAll(c7248f.m23533a((JSONArray) c7248f.m23537b(C7198a.h.f17575R)));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public void m23835d(String str) {
        if (m23832c().equalsIgnoreCase(str)) {
            return;
        }
        SharedPreferences.Editor edit = this.f18593a.edit();
        edit.putString(f18588d, str);
        edit.apply();
    }

    /* renamed from: e */
    public void m23836e(String str) {
        SharedPreferences.Editor edit = this.f18593a.edit();
        edit.putString(f18590f, str);
        edit.apply();
    }
}
