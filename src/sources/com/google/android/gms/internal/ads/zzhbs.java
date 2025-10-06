package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzhbs extends zzgwm implements zzgxx {
    private static final zzhbs zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    static {
        zzhbs zzhbsVar = new zzhbs();
        zzb = zzhbsVar;
        zzgwm.zzaU(zzhbs.class, zzhbsVar);
    }

    private zzhbs() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဂ\u0002\u0004ဂ\u0003", new Object[]{"zzd", "zze", zzhbr.zza, "zzf", "zzg", "zzh"});
        }
        if (i3 == 3) {
            return new zzhbs();
        }
        zzhag zzhagVar = null;
        if (i3 == 4) {
            return new zzhbq(zzhagVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
