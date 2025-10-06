package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgqt extends zzgwm implements zzgxx {
    private static final zzgqt zzb;
    private int zzd;
    private zzgve zze = zzgve.zzb;

    static {
        zzgqt zzgqtVar = new zzgqt();
        zzb = zzgqtVar;
        zzgwm.zzaU(zzgqt.class, zzgqtVar);
    }

    private zzgqt() {
    }

    public static zzgqs zzc() {
        return (zzgqs) zzb.zzaA();
    }

    public static zzgqt zze(zzgve zzgveVar, zzgvy zzgvyVar) throws zzgwy {
        return (zzgqt) zzgwm.zzaG(zzb, zzgveVar, zzgvyVar);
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
            return zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzgqt();
        }
        zzgqr zzgqrVar = null;
        if (i3 == 4) {
            return new zzgqs(zzgqrVar);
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
