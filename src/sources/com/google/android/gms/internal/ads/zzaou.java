package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzaou extends zzgwm implements zzgxx {
    private static final zzaou zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        zzaou zzaouVar = new zzaou();
        zzb = zzaouVar;
        zzgwm.zzaU(zzaou.class, zzaouVar);
    }

    private zzaou() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new zzaou();
        }
        zzaor zzaorVar = null;
        if (i3 == 4) {
            return new zzaot(zzaorVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
