package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzhbp extends zzgwm implements zzgxx {
    private static final zzhbp zzb;
    private int zzd;
    private int zze;
    private zzhbo zzf;
    private zzhbo zzg;

    static {
        zzhbp zzhbpVar = new zzhbp();
        zzb = zzhbpVar;
        zzgwm.zzaU(zzhbp.class, zzhbpVar);
    }

    private zzhbp() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", zzhbm.zza, "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzhbp();
        }
        zzhag zzhagVar = null;
        if (i3 == 4) {
            return new zzhbl(zzhagVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
