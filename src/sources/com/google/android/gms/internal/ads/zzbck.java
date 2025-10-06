package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbck extends zzgwm implements zzgxx {
    private static final zzbck zzb;
    private int zzd;
    private boolean zze;
    private int zzf;

    static {
        zzbck zzbckVar = new zzbck();
        zzb = zzbckVar;
        zzgwm.zzaU(zzbck.class, zzbckVar);
    }

    private zzbck() {
    }

    public static zzbcj zza() {
        return (zzbcj) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzbck zzbckVar, boolean z) {
        zzbckVar.zzd |= 1;
        zzbckVar.zze = z;
    }

    static /* synthetic */ void zze(zzbck zzbckVar, int i2) {
        zzbckVar.zzd |= 2;
        zzbckVar.zzf = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new zzbck();
        }
        zzayw zzaywVar = null;
        if (i3 == 4) {
            return new zzbcj(zzaywVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final boolean zzf() {
        return this.zze;
    }
}
