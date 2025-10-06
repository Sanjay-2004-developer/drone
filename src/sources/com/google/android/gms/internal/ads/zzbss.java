package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public class zzbss {
    private final zzcgv zza;
    private final String zzb;

    public zzbss(zzcgv zzcgvVar, String str) {
        this.zza = zzcgvVar;
        this.zzb = str;
    }

    public final void zzf(int i2, int i3, int i4, int i5) {
        try {
            this.zza.zze("onDefaultPositionReceived", new JSONObject().put("x", i2).put("y", i3).put("width", i4).put("height", i5));
        } catch (JSONException e2) {
            zzcbn.zzh("Error occurred while dispatching default position.", e2);
        }
    }

    public final void zzg(String str) {
        try {
            JSONObject put = new JSONObject().put("message", str).put(C7198a.h.f17597h, this.zzb);
            zzcgv zzcgvVar = this.zza;
            if (zzcgvVar != null) {
                zzcgvVar.zze("onError", put);
            }
        } catch (JSONException e2) {
            zzcbn.zzh("Error occurred while dispatching error event.", e2);
        }
    }

    public final void zzh(String str) {
        try {
            this.zza.zze("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e2) {
            zzcbn.zzh("Error occurred while dispatching ready Event.", e2);
        }
    }

    public final void zzi(int i2, int i3, int i4, int i5, float f2, int i6) {
        try {
            this.zza.zze("onScreenInfoChanged", new JSONObject().put("width", i2).put("height", i3).put("maxSizeWidth", i4).put("maxSizeHeight", i5).put("density", f2).put("rotation", i6));
        } catch (JSONException e2) {
            zzcbn.zzh("Error occurred while obtaining screen information.", e2);
        }
    }

    public final void zzj(int i2, int i3, int i4, int i5) {
        try {
            this.zza.zze("onSizeChanged", new JSONObject().put("x", i2).put("y", i3).put("width", i4).put("height", i5));
        } catch (JSONException e2) {
            zzcbn.zzh("Error occurred while dispatching size change.", e2);
        }
    }

    public final void zzk(String str) {
        try {
            this.zza.zze("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e2) {
            zzcbn.zzh("Error occurred while dispatching state change.", e2);
        }
    }
}
