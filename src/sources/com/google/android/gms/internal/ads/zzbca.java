package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbca extends zzgwm implements zzgxx {
    private static final zzbca zzb;
    private int zzd;
    private int zze = 1000;
    private zzbbw zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzbca zzbcaVar = new zzbca();
        zzb = zzbcaVar;
        zzgwm.zzaU(zzbca.class, zzbcaVar);
    }

    private zzbca() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzd", "zze", zzbac.zza, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i3 == 3) {
            return new zzbca();
        }
        zzayw zzaywVar = null;
        if (i3 == 4) {
            return new zzbbz(zzaywVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
