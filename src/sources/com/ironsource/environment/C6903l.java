package com.ironsource.environment;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.ironsource.services.C7300a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.environment.l */
/* loaded from: classes3.dex */
public class C6903l {

    /* renamed from: a */
    public static final String f14745a = "com.google.market";

    /* renamed from: b */
    public static final String f14746b = "com.android.vending";

    /* renamed from: c */
    public static final String f14747c = "isInstalled";

    /* renamed from: d */
    private static final String f14748d = "l";

    /* renamed from: e */
    private static final ArrayList<String> f14749e = new a();

    /* renamed from: com.ironsource.environment.l$a */
    class a extends ArrayList<String> {
        a() {
            add(C6903l.f14745a);
            add("com.android.vending");
        }
    }

    /* renamed from: com.ironsource.environment.l$b */
    class b extends JSONObject {

        /* renamed from: a */
        final /* synthetic */ boolean f14750a;

        b(boolean z) throws JSONException {
            this.f14750a = z;
            put("isInstalled", z);
        }
    }

    /* renamed from: com.ironsource.environment.l$c */
    private enum c {
        GOOGLE_PLAY(2, new String[]{"com.android.vending"}),
        GOOGLE_MARKET(4, new String[]{C6903l.f14745a}),
        SAMSUNG(5, new String[]{"com.sec.android.app.samsungapps"}),
        AMAZON(6, new String[]{"com.amazon.venezia"}),
        HUAWEI(7, new String[]{"com.huawei.appmarket"});


        /* renamed from: h */
        private static final Map<String, c> f14756h = new HashMap();

        /* renamed from: a */
        private final int f14758a;

        /* renamed from: b */
        private final String[] f14759b;

        static {
            for (c cVar : values()) {
                for (String str : cVar.m20620d()) {
                    f14756h.put(str, cVar);
                }
            }
        }

        c(int i2, String[] strArr) {
            this.f14758a = i2;
            this.f14759b = strArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static ArrayList<String> m20618b() {
            return new ArrayList<>(f14756h.keySet());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public int m20619c() {
            return this.f14758a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public String[] m20620d() {
            return this.f14759b;
        }
    }

    /* renamed from: a */
    private static JSONObject m20609a(Context context) {
        return m20610a(context, f14749e);
    }

    /* renamed from: a */
    private static JSONObject m20610a(Context context, ArrayList<String> arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            ArrayList<String> m20612b = m20612b(context);
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                jSONObject.put(next, m20611a(m20612b.contains(next.trim().toLowerCase())));
            }
        } catch (Exception unused) {
            Log.d(f14748d, "Error while extracting packages installation data");
        }
        return jSONObject;
    }

    /* renamed from: a */
    private static JSONObject m20611a(boolean z) throws JSONException {
        return new b(z);
    }

    /* renamed from: b */
    private static ArrayList<String> m20612b(Context context) {
        List<ApplicationInfo> m23938s = C7300a.m23938s(context);
        ArrayList<String> arrayList = new ArrayList<>();
        for (ApplicationInfo applicationInfo : m23938s) {
            if (applicationInfo != null) {
                arrayList.add(applicationInfo.packageName.toLowerCase());
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static Integer m20613c(Context context) {
        JSONObject m20610a = m20610a(context, c.m20618b());
        int i2 = 0;
        for (c cVar : c.values()) {
            String[] m20620d = cVar.m20620d();
            int length = m20620d.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                JSONObject optJSONObject = m20610a.optJSONObject(m20620d[i3]);
                if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                    i2 = (int) (i2 + Math.pow(2.0d, r5.m20619c() - 1));
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    /* renamed from: d */
    public static boolean m20614d(Context context) {
        JSONObject m20609a = m20609a(context);
        Iterator<String> keys = m20609a.keys();
        while (keys.hasNext()) {
            JSONObject optJSONObject = m20609a.optJSONObject(keys.next());
            if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                return true;
            }
        }
        return false;
    }
}
