package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.mediationsdk.utils.C7152n;
import com.vungle.ads.internal.p424ui.AdActivity;
import java.io.StringReader;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzdyv {
    private final zzciq zza;
    private final Context zzb;
    private final zzcbt zzc;
    private final zzfeq zzd;
    private final Executor zze;
    private final String zzf;
    private final zzfkh zzg;
    private final zzffd zzh;
    private final zzdtk zzi;

    public zzdyv(zzciq zzciqVar, Context context, zzcbt zzcbtVar, zzfeq zzfeqVar, Executor executor, String str, zzfkh zzfkhVar, zzdtk zzdtkVar) {
        this.zza = zzciqVar;
        this.zzb = context;
        this.zzc = zzcbtVar;
        this.zzd = zzfeqVar;
        this.zze = executor;
        this.zzf = str;
        this.zzg = zzfkhVar;
        this.zzh = zzciqVar.zzw();
        this.zzi = zzdtkVar;
    }

    private final ListenableFuture zzc(final String str, final String str2) {
        zzfjw zza = zzfjv.zza(this.zzb, 11);
        zza.zzh();
        final zzbok zza2 = com.google.android.gms.ads.internal.zzt.zzf().zza(this.zzb, this.zzc, this.zza.zzz()).zza("google.afma.response.normalize", zzbor.zza, zzbor.zza);
        ListenableFuture zzn = zzgbb.zzn(zzgbb.zzn(zzgbb.zzn(zzgbb.zzh(""), new zzgai() { // from class: com.google.android.gms.internal.ads.zzdys
            @Override // com.google.android.gms.internal.ads.zzgai
            public final ListenableFuture zza(Object obj) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str3 = str;
                String str4 = str2;
                try {
                    jSONObject3.put("headers", new JSONObject());
                    jSONObject3.put("body", str3);
                    jSONObject2.put("base_url", "");
                    jSONObject2.put("signals", new JSONObject(str4));
                    jSONObject.put(AdActivity.REQUEST_KEY_EXTRA, jSONObject2);
                    jSONObject.put(C7152n.f16851Y1, jSONObject3);
                    jSONObject.put("flags", new JSONObject());
                    return zzgbb.zzh(jSONObject);
                } catch (JSONException e2) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(String.valueOf(e2.getCause()))));
                }
            }
        }, this.zze), new zzgai() { // from class: com.google.android.gms.internal.ads.zzdyt
            @Override // com.google.android.gms.internal.ads.zzgai
            public final ListenableFuture zza(Object obj) {
                return zzbok.this.zzb((JSONObject) obj);
            }
        }, this.zze), new zzgai() { // from class: com.google.android.gms.internal.ads.zzdyu
            @Override // com.google.android.gms.internal.ads.zzgai
            public final ListenableFuture zza(Object obj) {
                return zzdyv.this.zzb((JSONObject) obj);
            }
        }, this.zze);
        zzfkg.zza(zzn, this.zzg, zza);
        return zzn;
    }

    private final String zzd(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzf));
            }
            return jSONObject.toString();
        } catch (JSONException e2) {
            zzcbn.zzj("Failed to update the ad types for rendering. ".concat(e2.toString()));
            return str;
        }
    }

    private static final String zze(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.common.util.concurrent.ListenableFuture zza() {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdyv.zza():com.google.common.util.concurrent.ListenableFuture");
    }

    final /* synthetic */ ListenableFuture zzb(JSONObject jSONObject) throws Exception {
        return zzgbb.zzh(new zzfeh(new zzfee(this.zzd), zzfeg.zza(new StringReader(jSONObject.toString()))));
    }
}
