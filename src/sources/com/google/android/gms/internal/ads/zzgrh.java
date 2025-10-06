package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgrh extends zzgwm implements zzgxx {
    private static final zzgrh zzb;
    private int zzd;
    private int zze;

    static {
        zzgrh zzgrhVar = new zzgrh();
        zzb = zzgrhVar;
        zzgwm.zzaU(zzgrh.class, zzgrhVar);
    }

    private zzgrh() {
    }

    public static zzgrg zzd() {
        return (zzgrg) zzb.zzaA();
    }

    public static zzgrh zzf() {
        return zzb;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    protected final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzgrh();
        }
        zzgrf zzgrfVar = null;
        if (i3 == 4) {
            return new zzgrg(zzgrfVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzgqy zzc() {
        int i2 = this.zzd;
        zzgqy zzgqyVar = zzgqy.UNKNOWN_HASH;
        zzgqy zzgqyVar2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? null : zzgqy.SHA224 : zzgqy.SHA512 : zzgqy.SHA256 : zzgqy.SHA384 : zzgqy.SHA1 : zzgqy.UNKNOWN_HASH;
        return zzgqyVar2 == null ? zzgqy.UNRECOGNIZED : zzgqyVar2;
    }
}
