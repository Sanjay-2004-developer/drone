package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbbn extends zzgwm implements zzgxx {
    private static final zzbbn zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzbbn zzbbnVar = new zzbbn();
        zzb = zzbbnVar;
        zzgwm.zzaU(zzbbn.class, zzbbnVar);
    }

    private zzbbn() {
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new zzbbn();
        }
        zzayw zzaywVar = null;
        if (i3 == 4) {
            return new zzbbm(zzaywVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
