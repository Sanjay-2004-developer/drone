package com.ironsource.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.data.d;
import com.ironsource.sdk.data.f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    private static final String f11973b = "b";

    /* renamed from: c, reason: collision with root package name */
    private static final String f11974c = "supersonic_shared_preferen";

    /* renamed from: d, reason: collision with root package name */
    private static final String f11975d = "version";

    /* renamed from: e, reason: collision with root package name */
    private static final String f11976e = "back_button_state";

    /* renamed from: f, reason: collision with root package name */
    private static final String f11977f = "search_keys";

    /* renamed from: g, reason: collision with root package name */
    private static final String f11978g = "^\\d+_\\d+$";

    /* renamed from: h, reason: collision with root package name */
    private static b f11979h;

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f11980a;

    private b(Context context) {
        this.f11980a = context.getSharedPreferences(f11974c, 0);
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            if (f11979h == null) {
                f11979h = new b(context);
            }
            bVar = f11979h;
        }
        return bVar;
    }

    private boolean b(String str) {
        return str.matches(f11978g);
    }

    public static synchronized b e() {
        b bVar;
        synchronized (b.class) {
            bVar = f11979h;
        }
        return bVar;
    }

    public String a(String str) {
        String string = this.f11980a.getString(str, null);
        return string != null ? string : JsonUtils.EMPTY_JSON;
    }

    public ArrayList<String> a() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = (String[]) this.f11980a.getAll().keySet().toArray(new String[0]);
        SharedPreferences.Editor edit = this.f11980a.edit();
        for (String str : strArr) {
            if (b(str)) {
                arrayList.add(str);
                edit.remove(str);
            }
        }
        edit.apply();
        return arrayList;
    }

    public void a(String str, String str2) {
        SharedPreferences.Editor edit = this.f11980a.edit();
        edit.putString(str, str2);
        edit.apply();
    }

    public boolean a(String str, String str2, String str3) {
        String string = this.f11980a.getString("ssaUserData", null);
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
            SharedPreferences.Editor edit = this.f11980a.edit();
            edit.putString("ssaUserData", jSONObject.toString());
            edit.apply();
            return true;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public d.a b() {
        int parseInt = Integer.parseInt(this.f11980a.getString(f11976e, "2"));
        return parseInt == 0 ? d.a.None : parseInt == 1 ? d.a.Device : parseInt == 2 ? d.a.Controller : d.a.Controller;
    }

    public String c() {
        return this.f11980a.getString(f11975d, "-1");
    }

    public void c(String str) {
        SharedPreferences.Editor edit = this.f11980a.edit();
        edit.putString(f11976e, str);
        edit.apply();
    }

    public List<String> d() {
        String string = this.f11980a.getString(f11977f, null);
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            f fVar = new f(string);
            if (fVar.a(a.h.R)) {
                try {
                    arrayList.addAll(fVar.a((JSONArray) fVar.b(a.h.R)));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    public void d(String str) {
        if (c().equalsIgnoreCase(str)) {
            return;
        }
        SharedPreferences.Editor edit = this.f11980a.edit();
        edit.putString(f11975d, str);
        edit.apply();
    }

    public void e(String str) {
        SharedPreferences.Editor edit = this.f11980a.edit();
        edit.putString(f11977f, str);
        edit.apply();
    }
}
