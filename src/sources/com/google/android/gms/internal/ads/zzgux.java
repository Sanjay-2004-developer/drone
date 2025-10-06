package com.google.android.gms.internal.ads;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgux extends zzgva {
    private final int zzc;
    private final int zzd;

    zzgux(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzq(i2, i2 + i3, bArr.length);
        this.zzc = i2;
        this.zzd = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgva, com.google.android.gms.internal.ads.zzgve
    public final byte zza(int i2) {
        zzy(i2, this.zzd);
        return this.zza[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.ads.zzgva, com.google.android.gms.internal.ads.zzgve
    final byte zzb(int i2) {
        return this.zza[this.zzc + i2];
    }

    @Override // com.google.android.gms.internal.ads.zzgva
    protected final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgva, com.google.android.gms.internal.ads.zzgve
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgva, com.google.android.gms.internal.ads.zzgve
    protected final void zze(byte[] bArr, int i2, int i3, int i4) {
        System.arraycopy(this.zza, this.zzc + i2, bArr, i3, i4);
    }
}
