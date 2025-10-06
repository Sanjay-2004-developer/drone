package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzgzh {
    private static final zzgzh zza = new zzgzh(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzgzh() {
        this(0, new int[8], new Object[8], true);
    }

    private zzgzh(int i2, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzgzh zzc() {
        return zza;
    }

    static zzgzh zze(zzgzh zzgzhVar, zzgzh zzgzhVar2) {
        int i2 = zzgzhVar.zzb + zzgzhVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzgzhVar.zzc, i2);
        System.arraycopy(zzgzhVar2.zzc, 0, copyOf, zzgzhVar.zzb, zzgzhVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzgzhVar.zzd, i2);
        System.arraycopy(zzgzhVar2.zzd, 0, copyOf2, zzgzhVar.zzb, zzgzhVar2.zzb);
        return new zzgzh(i2, copyOf, copyOf2, true);
    }

    static zzgzh zzf() {
        return new zzgzh(0, new int[8], new Object[8], true);
    }

    private final void zzl(int i2) {
        int[] iArr = this.zzc;
        if (i2 > iArr.length) {
            int i3 = this.zzb;
            int i4 = i3 + (i3 / 2);
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i2);
            this.zzd = Arrays.copyOf(this.zzd, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzgzh)) {
            return false;
        }
        zzgzh zzgzhVar = (zzgzh) obj;
        int i2 = this.zzb;
        if (i2 == zzgzhVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzgzhVar.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzgzhVar.zzd;
                    int i4 = this.zzb;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (objArr[i5].equals(objArr2[i5])) {
                        }
                    }
                    return true;
                }
                if (iArr[i3] != iArr2[i3]) {
                    break;
                }
                i3++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzb;
        int i3 = i2 + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        int[] iArr = this.zzc;
        int i4 = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i2; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = ((i3 * 31) + i5) * 31;
        Object[] objArr = this.zzd;
        int i8 = this.zzb;
        for (int i9 = 0; i9 < i8; i9++) {
            i4 = (i4 * 31) + objArr[i9].hashCode();
        }
        return i7 + i4;
    }

    public final int zza() {
        int zzB;
        int zzA;
        int i2;
        int i3 = this.zze;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzb; i5++) {
            int i6 = this.zzc[i5];
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i8 != 0) {
                if (i8 == 1) {
                    ((Long) this.zzd[i5]).longValue();
                    i2 = zzgvt.zzA(i7 << 3) + 8;
                } else if (i8 == 2) {
                    int i9 = i7 << 3;
                    zzgve zzgveVar = (zzgve) this.zzd[i5];
                    int i10 = zzgvt.zzf;
                    int zzd = zzgveVar.zzd();
                    i2 = zzgvt.zzA(i9) + zzgvt.zzA(zzd) + zzd;
                } else if (i8 == 3) {
                    int i11 = i7 << 3;
                    int i12 = zzgvt.zzf;
                    zzB = ((zzgzh) this.zzd[i5]).zza();
                    int zzA2 = zzgvt.zzA(i11);
                    zzA = zzA2 + zzA2;
                } else {
                    if (i8 != 5) {
                        throw new IllegalStateException(zzgwy.zza());
                    }
                    ((Integer) this.zzd[i5]).intValue();
                    i2 = zzgvt.zzA(i7 << 3) + 4;
                }
                i4 += i2;
            } else {
                int i13 = i7 << 3;
                zzB = zzgvt.zzB(((Long) this.zzd[i5]).longValue());
                zzA = zzgvt.zzA(i13);
            }
            i2 = zzA + zzB;
            i4 += i2;
        }
        this.zze = i4;
        return i4;
    }

    public final int zzb() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzb; i4++) {
            int i5 = this.zzc[i4] >>> 3;
            zzgve zzgveVar = (zzgve) this.zzd[i4];
            int i6 = zzgvt.zzf;
            int zzd = zzgveVar.zzd();
            int zzA = zzgvt.zzA(zzd) + zzd;
            int zzA2 = zzgvt.zzA(16);
            int zzA3 = zzgvt.zzA(i5);
            int zzA4 = zzgvt.zzA(8);
            i3 += zzA4 + zzA4 + zzA2 + zzA3 + zzgvt.zzA(24) + zzA;
        }
        this.zze = i3;
        return i3;
    }

    final zzgzh zzd(zzgzh zzgzhVar) {
        if (zzgzhVar.equals(zza)) {
            return this;
        }
        zzg();
        int i2 = this.zzb + zzgzhVar.zzb;
        zzl(i2);
        System.arraycopy(zzgzhVar.zzc, 0, this.zzc, this.zzb, zzgzhVar.zzb);
        System.arraycopy(zzgzhVar.zzd, 0, this.zzd, this.zzb, zzgzhVar.zzb);
        this.zzb = i2;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    final void zzi(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzgxy.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    final void zzj(int i2, Object obj) {
        zzg();
        zzl(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final void zzk(zzgvu zzgvuVar) throws IOException {
        if (this.zzb != 0) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                int i3 = this.zzc[i2];
                Object obj = this.zzd[i2];
                int i4 = i3 & 7;
                int i5 = i3 >>> 3;
                if (i4 == 0) {
                    zzgvuVar.zzt(i5, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzgvuVar.zzm(i5, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzgvuVar.zzd(i5, (zzgve) obj);
                } else if (i4 == 3) {
                    zzgvuVar.zzE(i5);
                    ((zzgzh) obj).zzk(zzgvuVar);
                    zzgvuVar.zzh(i5);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(zzgwy.zza());
                    }
                    zzgvuVar.zzk(i5, ((Integer) obj).intValue());
                }
            }
        }
    }
}
