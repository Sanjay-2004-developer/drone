package com.google.android.gms.internal.ads;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzcqy {
    private final zzfje zza;
    private final zzdtp zzb;
    private final zzfeh zzc;

    public zzcqy(zzdtp zzdtpVar, zzfeh zzfehVar, zzfje zzfjeVar) {
        this.zza = zzfjeVar;
        this.zzb = zzdtpVar;
        this.zzc = zzfehVar;
    }

    private static String zzb(int i2) {
        int i3 = i2 - 1;
        return i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? ApsMetricsDataMap.APSMETRICS_FIELD_URL : "ac" : "cb" : "cc" : "bb" : ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME;
    }

    public final void zza(long j2, int i2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbdc.zziv)).booleanValue()) {
            zzfje zzfjeVar = this.zza;
            zzfeh zzfehVar = this.zzc;
            zzfjd zzb = zzfjd.zzb("ad_closed");
            zzb.zzg(zzfehVar.zzb.zzb);
            zzb.zza("show_time", String.valueOf(j2));
            zzb.zza("ad_format", "app_open_ad");
            zzb.zza("acr", zzb(i2));
            zzfjeVar.zzb(zzb);
            return;
        }
        zzdtp zzdtpVar = this.zzb;
        zzfeh zzfehVar2 = this.zzc;
        zzdto zza = zzdtpVar.zza();
        zza.zze(zzfehVar2.zzb.zzb);
        zza.zzb(C7198a.h.f17597h, "ad_closed");
        zza.zzb("show_time", String.valueOf(j2));
        zza.zzb("ad_format", "app_open_ad");
        zza.zzb("acr", zzb(i2));
        zza.zzg();
    }
}
