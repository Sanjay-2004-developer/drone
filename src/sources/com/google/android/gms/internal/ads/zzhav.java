package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzhav extends zzgwm implements zzgxx {
    private static final zzhav zzb;
    private int zzd;
    private zzgve zze = zzgve.zzb;

    static {
        zzhav zzhavVar = new zzhav();
        zzb = zzhavVar;
        zzgwm.zzaU(zzhav.class, zzhavVar);
    }

    private zzhav() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzhav();
        }
        zzhag zzhagVar = null;
        if (i3 == 4) {
            return new zzhau(zzhagVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
