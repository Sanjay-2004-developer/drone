package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.LinkedHashMap;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzejn implements zzgax {
    final /* synthetic */ long zza;
    final /* synthetic */ zzfdy zzb;
    final /* synthetic */ zzfdu zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzfkw zze;
    final /* synthetic */ zzfeh zzf;
    final /* synthetic */ zzejp zzg;

    zzejn(zzejp zzejpVar, long j2, zzfdy zzfdyVar, zzfdu zzfduVar, String str, zzfkw zzfkwVar, zzfeh zzfehVar) {
        this.zzg = zzejpVar;
        this.zza = j2;
        this.zzb = zzfdyVar;
        this.zzc = zzfduVar;
        this.zzd = str;
        this.zze = zzfkwVar;
        this.zzf = zzfehVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.Throwable r17) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzejn.zza(java.lang.Throwable):void");
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    public final void zzb(Object obj) {
        Clock clock;
        boolean z;
        boolean z2;
        boolean zzq;
        LinkedHashMap linkedHashMap;
        zzega zzegaVar;
        LinkedHashMap linkedHashMap2;
        zzejr zzejrVar;
        clock = this.zzg.zza;
        long elapsedRealtime = clock.elapsedRealtime() - this.zza;
        synchronized (this.zzg) {
            zzejp zzejpVar = this.zzg;
            z = zzejpVar.zze;
            if (z) {
                zzejrVar = zzejpVar.zzb;
                zzejrVar.zza(this.zzb, this.zzc, 0, null, elapsedRealtime);
            }
            zzejp zzejpVar2 = this.zzg;
            z2 = zzejpVar2.zzg;
            if (z2) {
                return;
            }
            zzq = zzejpVar2.zzq(this.zzc);
            if (zzq) {
                linkedHashMap2 = this.zzg.zzd;
                ((zzejo) linkedHashMap2.get(this.zzc)).zzd = elapsedRealtime;
            } else {
                linkedHashMap = this.zzg.zzd;
                zzfdu zzfduVar = this.zzc;
                linkedHashMap.put(zzfduVar, new zzejo(this.zzd, zzfduVar.zzag, 0, elapsedRealtime, null));
            }
            zzegaVar = this.zzg.zzf;
            zzegaVar.zzg(this.zzc, elapsedRealtime, null);
        }
    }
}
