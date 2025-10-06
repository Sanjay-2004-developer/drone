package com.google.android.gms.internal.ads;

import libcore.io.Memory;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgzn extends zzgzp {
    zzgzn(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final byte zza(long j2) {
        return Memory.peekByte((int) j2);
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final double zzb(Object obj, long j2) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j2));
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final float zzc(Object obj, long j2) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j2));
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final void zzd(long j2, byte[] bArr, long j3, long j4) {
        Memory.peekByteArray((int) j2, bArr, (int) j3, (int) j4);
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final void zze(Object obj, long j2, boolean z) {
        if (zzgzq.zzb) {
            zzgzq.zzG(obj, j2, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzgzq.zzH(obj, j2, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final void zzf(Object obj, long j2, byte b2) {
        if (zzgzq.zzb) {
            zzgzq.zzG(obj, j2, b2);
        } else {
            zzgzq.zzH(obj, j2, b2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final void zzg(Object obj, long j2, double d2) {
        this.zza.putLong(obj, j2, Double.doubleToLongBits(d2));
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final void zzh(Object obj, long j2, float f2) {
        this.zza.putInt(obj, j2, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.ads.zzgzp
    public final boolean zzi(Object obj, long j2) {
        return zzgzq.zzb ? zzgzq.zzw(obj, j2) : zzgzq.zzx(obj, j2);
    }
}
