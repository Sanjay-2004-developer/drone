package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzcx {
    public Object zzb;
    public Object zzc;
    public int zzd;
    public long zze;
    public long zzf;
    public boolean zzg;
    private zzd zzm = zzd.zza;
    private static final String zzh = Integer.toString(0, 36);
    private static final String zzi = Integer.toString(1, 36);
    private static final String zzj = Integer.toString(2, 36);
    private static final String zzk = Integer.toString(3, 36);
    private static final String zzl = Integer.toString(4, 36);
    public static final zzn zza = new zzn() { // from class: com.google.android.gms.internal.ads.zzcw
    };

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass().equals(obj.getClass())) {
            zzcx zzcxVar = (zzcx) obj;
            if (zzfs.zzF(this.zzb, zzcxVar.zzb) && zzfs.zzF(this.zzc, zzcxVar.zzc) && this.zzd == zzcxVar.zzd && this.zze == zzcxVar.zze && this.zzg == zzcxVar.zzg && zzfs.zzF(this.zzm, zzcxVar.zzm)) {
                return true;
            }
        }
        return false;
    }

    public final int zza(int i2) {
        return this.zzm.zza(i2).zzc;
    }

    public final int zzb() {
        int i2 = this.zzm.zzc;
        return 0;
    }

    public final int zzc(long j2) {
        return -1;
    }

    public final int zzd(long j2) {
        this.zzm.zzb(-1);
        return -1;
    }

    public final int zze(int i2) {
        return this.zzm.zza(i2).zza(-1);
    }

    public final int zzf(int i2, int i3) {
        return this.zzm.zza(i2).zza(i3);
    }

    public final int zzg() {
        int i2 = this.zzm.zze;
        return 0;
    }

    public final long zzh(int i2, int i3) {
        zzc zza2 = this.zzm.zza(i2);
        return zza2.zzc != -1 ? zza2.zzf[i3] : C7963C.TIME_UNSET;
    }

    public final long zzi(int i2) {
        long j2 = this.zzm.zza(i2).zzb;
        return 0L;
    }

    public final long zzj() {
        long j2 = this.zzm.zzd;
        return 0L;
    }

    public final long zzk(int i2) {
        long j2 = this.zzm.zza(i2).zzg;
        return 0L;
    }

    public final zzcx zzl(Object obj, Object obj2, int i2, long j2, long j3, zzd zzdVar, boolean z) {
        this.zzb = obj;
        this.zzc = obj2;
        this.zzd = i2;
        this.zze = j2;
        this.zzf = 0L;
        this.zzm = zzdVar;
        this.zzg = z;
        return this;
    }

    public final boolean zzm(int i2) {
        zzb();
        if (i2 != -1) {
            return false;
        }
        this.zzm.zzb(-1);
        return false;
    }

    public final boolean zzn(int i2) {
        boolean z = this.zzm.zza(i2).zzh;
        return false;
    }

    public final int hashCode() {
        Object obj = this.zzb;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzc;
        int hashCode2 = ((((hashCode + 217) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.zzd;
        long j2 = this.zze;
        return (((((hashCode2 * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 961) + (this.zzg ? 1 : 0)) * 31) + this.zzm.hashCode();
    }
}
