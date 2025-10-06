package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* compiled from: com.google.android.gms:play-services-ads-lite@@22.6.0 */
/* loaded from: classes2.dex */
public abstract class zzbcu {
    private final int zza;
    private final String zzb;
    private final Object zzc;

    /* synthetic */ zzbcu(int i2, String str, Object obj, zzbct zzbctVar) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = obj;
        com.google.android.gms.ads.internal.client.zzba.zza().zzd(this);
    }

    public static zzbcu zzf(int i2, String str, float f2) {
        return new zzbcr(1, str, Float.valueOf(f2));
    }

    public static zzbcu zzg(int i2, String str, int i3) {
        return new zzbcp(1, str, Integer.valueOf(i3));
    }

    public static zzbcu zzh(int i2, String str, long j2) {
        return new zzbcq(1, str, Long.valueOf(j2));
    }

    public static zzbcu zzi(int i2, String str, Boolean bool) {
        return new zzbco(i2, str, bool);
    }

    public static zzbcu zzj(int i2, String str, String str2) {
        return new zzbcs(1, str, str2);
    }

    public static zzbcu zzk(int i2, String str) {
        zzbcu zzj = zzj(1, "gads:sdk_core_constants:experiment_id", null);
        com.google.android.gms.ads.internal.client.zzba.zza().zzc(zzj);
        return zzj;
    }

    protected abstract Object zza(JSONObject jSONObject);

    public abstract Object zzb(Bundle bundle);

    protected abstract Object zzc(SharedPreferences sharedPreferences);

    public abstract void zzd(SharedPreferences.Editor editor, Object obj);

    public final int zze() {
        return this.zza;
    }

    public final Object zzl() {
        return com.google.android.gms.ads.internal.client.zzba.zzc().zza(this);
    }

    public final Object zzm() {
        return this.zzc;
    }

    public final String zzn() {
        return this.zzb;
    }
}
