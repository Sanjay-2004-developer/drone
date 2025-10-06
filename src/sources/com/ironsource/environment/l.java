package com.ironsource.environment;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static final String f8963a = "com.google.market";

    /* renamed from: b, reason: collision with root package name */
    public static final String f8964b = "com.android.vending";

    /* renamed from: c, reason: collision with root package name */
    public static final String f8965c = "isInstalled";

    /* renamed from: d, reason: collision with root package name */
    private static final String f8966d = "l";

    /* renamed from: e, reason: collision with root package name */
    private static final ArrayList<String> f8967e = new a();

    class a extends ArrayList<String> {
        a() {
            add(l.f8963a);
            add("com.android.vending");
        }
    }

    class b extends JSONObject {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f8968a;

        b(boolean z) throws JSONException {
            this.f8968a = z;
            put("isInstalled", z);
        }
    }

    private enum c {
        GOOGLE_PLAY(2, new String[]{"com.android.vending"}),
        GOOGLE_MARKET(4, new String[]{l.f8963a}),
        SAMSUNG(5, new String[]{"com.sec.android.app.samsungapps"}),
        AMAZON(6, new String[]{"com.amazon.venezia"}),
        HUAWEI(7, new String[]{"com.huawei.appmarket"});


        /* renamed from: h, reason: collision with root package name */
        private static final Map<String, c> f8974h = new HashMap();

        /* renamed from: a, reason: collision with root package name */
        private final int f8976a;

        /* renamed from: b, reason: collision with root package name */
        private final String[] f8977b;

        static {
            for (c cVar : values()) {
                for (String str : cVar.d()) {
                    f8974h.put(str, cVar);
                }
            }
        }

        c(int i2, String[] strArr) {
            this.f8976a = i2;
            this.f8977b = strArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ArrayList<String> b() {
            return new ArrayList<>(f8974h.keySet());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int c() {
            return this.f8976a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String[] d() {
            return this.f8977b;
        }
    }

    private static JSONObject a(Context context) {
        return a(context, f8967e);
    }

    private static JSONObject a(Context context, ArrayList<String> arrayList) {
        JSONObject jSONObject = new JSONObject();
        try {
            ArrayList<String> b2 = b(context);
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                jSONObject.put(next, a(b2.contains(next.trim().toLowerCase())));
            }
        } catch (Exception unused) {
            Log.d(f8966d, "Error while extracting packages installation data");
        }
        return jSONObject;
    }

    private static JSONObject a(boolean z) throws JSONException {
        return new b(z);
    }

    private static ArrayList<String> b(Context context) {
        List<ApplicationInfo> s2 = com.ironsource.services.a.s(context);
        ArrayList<String> arrayList = new ArrayList<>();
        for (ApplicationInfo applicationInfo : s2) {
            if (applicationInfo != null) {
                arrayList.add(applicationInfo.packageName.toLowerCase());
            }
        }
        return arrayList;
    }

    public static Integer c(Context context) {
        JSONObject a2 = a(context, c.b());
        int i2 = 0;
        for (c cVar : c.values()) {
            String[] d2 = cVar.d();
            int length = d2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                JSONObject optJSONObject = a2.optJSONObject(d2[i3]);
                if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                    i2 = (int) (i2 + Math.pow(2.0d, r5.c() - 1));
                    break;
                }
                i3++;
            }
        }
        return Integer.valueOf(i2);
    }

    public static boolean d(Context context) {
        JSONObject a2 = a(context);
        Iterator<String> keys = a2.keys();
        while (keys.hasNext()) {
            JSONObject optJSONObject = a2.optJSONObject(keys.next());
            if (optJSONObject != null && optJSONObject.optBoolean("isInstalled")) {
                return true;
            }
        }
        return false;
    }
}
