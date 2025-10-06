package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbbw extends zzgwm implements zzgxx {
    private static final zzbbw zzb;
    private int zzd;
    private int zze;

    static {
        zzbbw zzbbwVar = new zzbbw();
        zzb = zzbbwVar;
        zzgwm.zzaU(zzbbw.class, zzbbwVar);
    }

    private zzbbw() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzbbv.zza});
        }
        if (i3 == 3) {
            return new zzbbw();
        }
        zzayw zzaywVar = null;
        if (i3 == 4) {
            return new zzbbu(zzaywVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
