package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzbjt implements zzbkd {
    zzbjt() {
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcgv zzcgvVar = (zzcgv) obj;
        try {
            JSONArray jSONArray = new JSONArray((String) map.get("args"));
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(zzcgvVar.getContext()).edit();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                edit.remove(jSONArray.getString(i2));
            }
            edit.apply();
        } catch (JSONException e2) {
            com.google.android.gms.ads.internal.zzt.zzo().zzw(e2, "GMSG clear local storage keys handler");
        }
    }
}
