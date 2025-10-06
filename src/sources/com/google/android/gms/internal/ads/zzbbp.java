package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbbp extends zzgwm implements zzgxx {
    private static final zzbbp zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzbbp zzbbpVar = new zzbbp();
        zzb = zzbbpVar;
        zzgwm.zzaU(zzbbp.class, zzbbpVar);
    }

    private zzbbp() {
    }

    public static zzbbo zza() {
        return (zzbbo) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzbbp zzbbpVar, int i2) {
        zzbbpVar.zzd |= 1;
        zzbbpVar.zze = i2;
    }

    static /* synthetic */ void zze(zzbbp zzbbpVar, int i2) {
        zzbbpVar.zzd |= 2;
        zzbbpVar.zzf = i2;
    }

    static /* synthetic */ void zzf(zzbbp zzbbpVar, int i2) {
        zzbbpVar.zzd |= 4;
        zzbbpVar.zzg = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzbbp();
        }
        zzayw zzaywVar = null;
        if (i3 == 4) {
            return new zzbbo(zzaywVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
