package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbi {
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final float zzf;
    public final float zzg;
    public static final zzbi zza = new zzbi(new zzbg());
    private static final String zzh = Integer.toString(0, 36);
    private static final String zzi = Integer.toString(1, 36);
    private static final String zzj = Integer.toString(2, 36);
    private static final String zzk = Integer.toString(3, 36);
    private static final String zzl = Integer.toString(4, 36);
    public static final zzn zzb = new zzn() { // from class: com.google.android.gms.internal.ads.zzbf
    };

    private zzbi(zzbg zzbgVar) {
        this.zzc = C7963C.TIME_UNSET;
        this.zzd = C7963C.TIME_UNSET;
        this.zze = C7963C.TIME_UNSET;
        this.zzf = -3.4028235E38f;
        this.zzg = -3.4028235E38f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbi)) {
            return false;
        }
        zzbi zzbiVar = (zzbi) obj;
        long j2 = zzbiVar.zzc;
        long j3 = zzbiVar.zzd;
        long j4 = zzbiVar.zze;
        float f2 = zzbiVar.zzf;
        float f3 = zzbiVar.zzg;
        return true;
    }

    public final int hashCode() {
        int i2 = (int) (-9223372034707292159L);
        return (((((((i2 * 31) + i2) * 31) + i2) * 31) + Float.floatToIntBits(-3.4028235E38f)) * 31) + Float.floatToIntBits(-3.4028235E38f);
    }
}
