package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgqh extends zzgwm implements zzgxx {
    private static final zzgqh zzb;
    private int zzd;
    private zzgve zze = zzgve.zzb;

    static {
        zzgqh zzgqhVar = new zzgqh();
        zzb = zzgqhVar;
        zzgwm.zzaU(zzgqh.class, zzgqhVar);
    }

    private zzgqh() {
    }

    public static zzgqg zzc() {
        return (zzgqg) zzb.zzaA();
    }

    public static zzgqh zze(zzgve zzgveVar, zzgvy zzgvyVar) throws zzgwy {
        return (zzgqh) zzgwm.zzaG(zzb, zzgveVar, zzgvyVar);
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzgqh();
        }
        zzgqf zzgqfVar = null;
        if (i3 == 4) {
            return new zzgqg(zzgqfVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgve zzf() {
        return this.zze;
    }
}
