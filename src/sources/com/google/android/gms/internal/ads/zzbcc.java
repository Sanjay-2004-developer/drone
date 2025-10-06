package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbcc extends zzgwm implements zzgxx {
    private static final zzbcc zzb;
    private int zzd;
    private int zze = 1000;
    private zzbbw zzf;
    private zzbbn zzg;

    static {
        zzbcc zzbccVar = new zzbcc();
        zzb = zzbccVar;
        zzgwm.zzaU(zzbcc.class, zzbccVar);
    }

    private zzbcc() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", zzbac.zza, "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzbcc();
        }
        zzayw zzaywVar = null;
        if (i3 == 4) {
            return new zzbcb(zzaywVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
