package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzhct extends zzgwm implements zzgxx {
    private static final zzhct zzb;
    private int zzd;
    private String zze = "";

    static {
        zzhct zzhctVar = new zzhct();
        zzb = zzhctVar;
        zzgwm.zzaU(zzhct.class, zzhctVar);
    }

    private zzhct() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzhct();
        }
        zzhag zzhagVar = null;
        if (i3 == 4) {
            return new zzhcs(zzhagVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
