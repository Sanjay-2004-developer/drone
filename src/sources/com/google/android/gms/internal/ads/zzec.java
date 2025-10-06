package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzec extends zzdz {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9 A[ADDED_TO_REGION, LOOP:6: B:43:0x00e9->B:44:0x00eb, LOOP_START, PHI: r0
      0x00e9: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:14:0x003e, B:44:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.ads.zzdy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zze(java.nio.ByteBuffer r12) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzec.zze(java.nio.ByteBuffer):void");
    }

    @Override // com.google.android.gms.internal.ads.zzdz
    public final zzdw zzi(zzdw zzdwVar) throws zzdx {
        int i2 = zzdwVar.zzd;
        if (i2 != 3) {
            if (i2 == 2) {
                return zzdw.zza;
            }
            if (i2 != 268435456 && i2 != 536870912 && i2 != 1342177280 && i2 != 805306368 && i2 != 1610612736 && i2 != 4) {
                throw new zzdx("Unhandled input format:", zzdwVar);
            }
        }
        return new zzdw(zzdwVar.zzb, zzdwVar.zzc, 2);
    }
}
