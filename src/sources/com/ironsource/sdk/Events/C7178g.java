package com.ironsource.sdk.Events;

import android.content.Context;
import android.util.Pair;
import com.ironsource.eventsTracker.C6918a;
import com.ironsource.sdk.Events.C7175d;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.data.C7245c;
import com.ironsource.sdk.data.C7246d;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.Events.g */
/* loaded from: classes3.dex */
public class C7178g {
    /* renamed from: a */
    public static C6918a m22892a(JSONObject jSONObject) {
        return new C6918a.a(jSONObject.optString(C7199b.f17740q)).m20671b().m20672b(jSONObject.optBoolean(C7199b.f17741r)).m20667a(new C7176e()).m20668a(m22895a()).m20669a(false).m20670a();
    }

    /* renamed from: a */
    public static C7175d m22893a(Context context, String str, String str2, Map<String, String> map) throws Exception {
        C7175d.b bVar = new C7175d.b();
        if (map != null && map.containsKey("sessionid")) {
            bVar.m22886c(map.get("sessionid"));
        }
        bVar.m22882a(context);
        return bVar.m22887d(str).m22883a(str2).m22884a();
    }

    /* renamed from: a */
    public static C7246d.e m22894a(C7245c c7245c, C7246d.e eVar) {
        return (c7245c == null || c7245c.m23518g() == null || c7245c.m23518g().get("rewarded") == null) ? eVar : Boolean.parseBoolean(c7245c.m23518g().get("rewarded")) ? C7246d.e.RewardedVideo : C7246d.e.Interstitial;
    }

    /* renamed from: a */
    private static ArrayList<Pair<String, String>> m22895a() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        arrayList.add(new Pair<>("Content-Type", C7199b.f17714J));
        arrayList.add(new Pair<>(C7199b.f17715K, C7199b.f17716L));
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m22896a(C7245c c7245c) {
        if (c7245c == null || c7245c.m23518g().get("inAppBidding") == null) {
            return false;
        }
        return Boolean.parseBoolean(c7245c.m23518g().get("inAppBidding"));
    }
}
