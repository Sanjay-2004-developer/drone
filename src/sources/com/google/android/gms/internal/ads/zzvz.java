package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;
import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzvz implements zzadk {
    private boolean zzB;
    private zzrs zzC;
    private final zzvt zza;
    private final zzrr zzd;
    private final zzrl zze;
    private zzvy zzf;
    private zzam zzg;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private boolean zzv;
    private zzam zzy;
    private zzam zzz;
    private final zzvv zzb = new zzvv();
    private int zzh = 1000;
    private long[] zzi = new long[1000];
    private long[] zzj = new long[1000];
    private long[] zzm = new long[1000];
    private int[] zzl = new int[1000];
    private int[] zzk = new int[1000];
    private zzadj[] zzn = new zzadj[1000];
    private final zzwg zzc = new zzwg(new zzej() { // from class: com.google.android.gms.internal.ads.zzvu
    });
    private long zzs = Long.MIN_VALUE;
    private long zzt = Long.MIN_VALUE;
    private long zzu = Long.MIN_VALUE;
    private boolean zzx = true;
    private boolean zzw = true;
    private boolean zzA = true;

    protected zzvz(zzyn zzynVar, zzrr zzrrVar, zzrl zzrlVar) {
        this.zzd = zzrrVar;
        this.zze = zzrlVar;
        this.zza = new zzvt(zzynVar);
    }

    private final int zzB(int i2, int i3, long j2, boolean z) {
        int i4 = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            long j3 = this.zzm[i2];
            if (j3 > j2) {
                break;
            }
            if (!z || (this.zzl[i2] & 1) != 0) {
                i4 = i5;
                if (j3 == j2) {
                    break;
                }
            }
            i2++;
            if (i2 == this.zzh) {
                i2 = 0;
            }
        }
        return i4;
    }

    private final int zzC(int i2) {
        int i3 = this.zzq + i2;
        int i4 = this.zzh;
        return i3 < i4 ? i3 : i3 - i4;
    }

    private final synchronized int zzD(zzkv zzkvVar, zzib zzibVar, boolean z, boolean z2, zzvv zzvvVar) {
        zzibVar.zzd = false;
        if (!zzL()) {
            if (!z2 && !this.zzv) {
                zzam zzamVar = this.zzz;
                if (zzamVar == null || (!z && zzamVar == this.zzg)) {
                    return -3;
                }
                zzI(zzamVar, zzkvVar);
                return -5;
            }
            zzibVar.zzc(4);
            zzibVar.zze = Long.MIN_VALUE;
            return -4;
        }
        zzam zzamVar2 = ((zzvx) this.zzc.zza(this.zzp + this.zzr)).zza;
        if (!z && zzamVar2 == this.zzg) {
            int zzC = zzC(this.zzr);
            if (!zzM(zzC)) {
                zzibVar.zzd = true;
                return -3;
            }
            zzibVar.zzc(this.zzl[zzC]);
            if (this.zzr == this.zzo - 1 && (z2 || this.zzv)) {
                zzibVar.zza(536870912);
            }
            long j2 = this.zzm[zzC];
            zzibVar.zze = j2;
            if (j2 < this.zzs) {
                zzibVar.zza(Integer.MIN_VALUE);
            }
            zzvvVar.zza = this.zzk[zzC];
            zzvvVar.zzb = this.zzj[zzC];
            zzvvVar.zzc = this.zzn[zzC];
            return -4;
        }
        zzI(zzamVar2, zzkvVar);
        return -5;
    }

    private final synchronized long zzE(long j2, boolean z, boolean z2) {
        int i2;
        int i3 = this.zzo;
        if (i3 != 0) {
            long[] jArr = this.zzm;
            int i4 = this.zzq;
            if (j2 >= jArr[i4]) {
                if (z2 && (i2 = this.zzr) != i3) {
                    i3 = i2 + 1;
                }
                int zzB = zzB(i4, i3, j2, false);
                if (zzB != -1) {
                    return zzG(zzB);
                }
            }
        }
        return -1L;
    }

    private final synchronized long zzF() {
        int i2 = this.zzo;
        if (i2 == 0) {
            return -1L;
        }
        return zzG(i2);
    }

    private final synchronized void zzH(long j2, int i2, long j3, int i3, zzadj zzadjVar) {
        int i4 = this.zzo;
        if (i4 > 0) {
            int zzC = zzC(i4 - 1);
            zzef.zzd(this.zzj[zzC] + ((long) this.zzk[zzC]) <= j3);
        }
        this.zzv = (536870912 & i2) != 0;
        this.zzu = Math.max(this.zzu, j2);
        int zzC2 = zzC(this.zzo);
        this.zzm[zzC2] = j2;
        this.zzj[zzC2] = j3;
        this.zzk[zzC2] = i3;
        this.zzl[zzC2] = i2;
        this.zzn[zzC2] = zzadjVar;
        this.zzi[zzC2] = 0;
        if (this.zzc.zzf() || !((zzvx) this.zzc.zzb()).zza.equals(this.zzz)) {
            zzam zzamVar = this.zzz;
            zzamVar.getClass();
            this.zzc.zzc(this.zzp + this.zzo, new zzvx(zzamVar, zzrq.zzb, null));
        }
        int i5 = this.zzo + 1;
        this.zzo = i5;
        int i6 = this.zzh;
        if (i5 == i6) {
            int i7 = i6 + 1000;
            long[] jArr = new long[i7];
            long[] jArr2 = new long[i7];
            long[] jArr3 = new long[i7];
            int[] iArr = new int[i7];
            int[] iArr2 = new int[i7];
            zzadj[] zzadjVarArr = new zzadj[i7];
            int i8 = this.zzq;
            int i9 = i6 - i8;
            System.arraycopy(this.zzj, i8, jArr2, 0, i9);
            System.arraycopy(this.zzm, this.zzq, jArr3, 0, i9);
            System.arraycopy(this.zzl, this.zzq, iArr, 0, i9);
            System.arraycopy(this.zzk, this.zzq, iArr2, 0, i9);
            System.arraycopy(this.zzn, this.zzq, zzadjVarArr, 0, i9);
            System.arraycopy(this.zzi, this.zzq, jArr, 0, i9);
            int i10 = this.zzq;
            System.arraycopy(this.zzj, 0, jArr2, i9, i10);
            System.arraycopy(this.zzm, 0, jArr3, i9, i10);
            System.arraycopy(this.zzl, 0, iArr, i9, i10);
            System.arraycopy(this.zzk, 0, iArr2, i9, i10);
            System.arraycopy(this.zzn, 0, zzadjVarArr, i9, i10);
            System.arraycopy(this.zzi, 0, jArr, i9, i10);
            this.zzj = jArr2;
            this.zzm = jArr3;
            this.zzl = iArr;
            this.zzk = iArr2;
            this.zzn = zzadjVarArr;
            this.zzi = jArr;
            this.zzq = 0;
            this.zzh = i7;
        }
    }

    private final void zzI(zzam zzamVar, zzkv zzkvVar) {
        zzam zzamVar2 = this.zzg;
        zzad zzadVar = zzamVar2 == null ? null : zzamVar2.zzp;
        this.zzg = zzamVar;
        zzad zzadVar2 = zzamVar.zzp;
        zzkvVar.zza = zzamVar.zzc(this.zzd.zza(zzamVar));
        zzkvVar.zzb = this.zzC;
        if (zzamVar2 == null || !zzfs.zzF(zzadVar, zzadVar2)) {
            zzrs zzrsVar = zzamVar.zzp != null ? new zzrs(new zzrj(new zzru(1), AdError.MEDIAVIEW_MISSING_ERROR_CODE)) : null;
            this.zzC = zzrsVar;
            zzkvVar.zzb = zzrsVar;
        }
    }

    private final void zzJ() {
        if (this.zzC != null) {
            this.zzC = null;
            this.zzg = null;
        }
    }

    private final synchronized void zzK() {
        this.zzr = 0;
        this.zza.zzg();
    }

    private final boolean zzL() {
        return this.zzr != this.zzo;
    }

    private final boolean zzM(int i2) {
        if (this.zzC != null) {
            return (this.zzl[i2] & 1073741824) != 0 ? false : false;
        }
        return true;
    }

    private final synchronized boolean zzN(zzam zzamVar) {
        this.zzx = false;
        if (zzfs.zzF(zzamVar, this.zzz)) {
            return false;
        }
        if (this.zzc.zzf() || !((zzvx) this.zzc.zzb()).zza.equals(zzamVar)) {
            this.zzz = zzamVar;
        } else {
            this.zzz = ((zzvx) this.zzc.zzb()).zza;
        }
        boolean z = this.zzA;
        zzam zzamVar2 = this.zzz;
        this.zzA = z & zzce.zze(zzamVar2.zzm, zzamVar2.zzj);
        this.zzB = false;
        return true;
    }

    static /* synthetic */ void zzm(zzvx zzvxVar) {
        zzrq zzrqVar = zzvxVar.zzb;
        int i2 = zzrp.zza;
    }

    public final synchronized boolean zzA(long j2, boolean z) {
        int zzB;
        zzK();
        int i2 = this.zzr;
        int zzC = zzC(i2);
        if (zzL() && j2 >= this.zzm[zzC]) {
            if (j2 > this.zzu) {
                if (z) {
                    z = true;
                }
            }
            if (this.zzA) {
                zzB = this.zzo - i2;
                int i3 = 0;
                while (true) {
                    if (i3 < zzB) {
                        if (this.zzm[zzC] >= j2) {
                            zzB = i3;
                            break;
                        }
                        zzC++;
                        if (zzC == this.zzh) {
                            zzC = 0;
                        }
                        i3++;
                    } else if (!z) {
                        zzB = -1;
                    }
                }
            } else {
                zzB = zzB(zzC, this.zzo - i2, j2, true);
            }
            if (zzB != -1) {
                this.zzs = j2;
                this.zzr += zzB;
                return true;
            }
        }
        return false;
    }

    public final int zza() {
        return this.zzp;
    }

    public final int zzb() {
        return this.zzp + this.zzr;
    }

    public final synchronized int zzc(long j2, boolean z) {
        int i2 = this.zzr;
        int zzC = zzC(i2);
        if (zzL() && j2 >= this.zzm[zzC]) {
            if (j2 > this.zzu && z) {
                return this.zzo - i2;
            }
            int zzB = zzB(zzC, this.zzo - i2, j2, true);
            if (zzB == -1) {
                return 0;
            }
            return zzB;
        }
        return 0;
    }

    public final int zzd() {
        return this.zzp + this.zzo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r9 != 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int zze(com.google.android.gms.internal.ads.zzkv r9, com.google.android.gms.internal.ads.zzib r10, int r11, boolean r12) {
        /*
            r8 = this;
            r0 = r11 & 2
            r1 = 1
            if (r0 == 0) goto L7
            r5 = 1
            goto L9
        L7:
            r0 = 0
            r5 = 0
        L9:
            com.google.android.gms.internal.ads.zzvv r7 = r8.zzb
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            int r9 = r2.zzD(r3, r4, r5, r6, r7)
            r12 = -4
            if (r9 != r12) goto L3e
            boolean r9 = r10.zzf()
            if (r9 != 0) goto L3d
            r9 = r11 & 1
            r11 = r11 & 4
            if (r11 != 0) goto L34
            if (r9 == 0) goto L2c
            com.google.android.gms.internal.ads.zzvt r9 = r8.zza
            com.google.android.gms.internal.ads.zzvv r11 = r8.zzb
            r9.zzd(r10, r11)
            goto L3d
        L2c:
            com.google.android.gms.internal.ads.zzvt r9 = r8.zza
            com.google.android.gms.internal.ads.zzvv r11 = r8.zzb
            r9.zze(r10, r11)
            goto L37
        L34:
            if (r9 == 0) goto L37
            goto L3d
        L37:
            int r9 = r8.zzr
            int r9 = r9 + r1
            r8.zzr = r9
            return r12
        L3d:
            r9 = -4
        L3e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvz.zze(com.google.android.gms.internal.ads.zzkv, com.google.android.gms.internal.ads.zzib, int, boolean):int");
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final /* synthetic */ int zzf(zzt zztVar, int i2, boolean z) {
        return zzadi.zza(this, zztVar, i2, z);
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final int zzg(zzt zztVar, int i2, boolean z, int i3) throws IOException {
        return this.zza.zza(zztVar, i2, z);
    }

    public final synchronized long zzh() {
        return this.zzu;
    }

    public final synchronized zzam zzi() {
        if (this.zzx) {
            return null;
        }
        return this.zzz;
    }

    public final void zzj(long j2, boolean z, boolean z2) {
        this.zza.zzc(zzE(j2, false, z2));
    }

    public final void zzk() {
        this.zza.zzc(zzF());
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final void zzl(zzam zzamVar) {
        this.zzy = zzamVar;
        boolean zzN = zzN(zzamVar);
        zzvy zzvyVar = this.zzf;
        if (zzvyVar == null || !zzN) {
            return;
        }
        zzvyVar.zzM(zzamVar);
    }

    public final void zzn() throws IOException {
        zzrs zzrsVar = this.zzC;
        if (zzrsVar != null) {
            throw zzrsVar.zza();
        }
    }

    public final void zzo() {
        zzk();
        zzJ();
    }

    public final void zzp() {
        zzq(true);
        zzJ();
    }

    public final void zzq(boolean z) {
        this.zza.zzf();
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzw = true;
        this.zzs = Long.MIN_VALUE;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzv = false;
        this.zzc.zzd();
        if (z) {
            this.zzy = null;
            this.zzz = null;
            this.zzx = true;
            this.zzA = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final /* synthetic */ void zzr(zzfj zzfjVar, int i2) {
        zzadi.zzb(this, zzfjVar, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final void zzs(zzfj zzfjVar, int i2, int i3) {
        this.zza.zzh(zzfjVar, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzadk
    public final void zzt(long j2, int i2, int i3, int i4, zzadj zzadjVar) {
        if (this.zzw) {
            if ((i2 & 1) == 0) {
                return;
            } else {
                this.zzw = false;
            }
        }
        if (this.zzA) {
            if (j2 < this.zzs) {
                return;
            }
            if ((i2 & 1) == 0) {
                if (!this.zzB) {
                    zzez.zzf("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(String.valueOf(this.zzz))));
                    this.zzB = true;
                }
                i2 |= 1;
            }
        }
        zzH(j2, i2, (this.zza.zzb() - i3) - i4, i3, zzadjVar);
    }

    public final void zzu(long j2) {
        this.zzs = j2;
    }

    public final void zzv(zzvy zzvyVar) {
        this.zzf = zzvyVar;
    }

    public final synchronized void zzw(int i2) {
        boolean z = false;
        if (i2 >= 0) {
            try {
                if (this.zzr + i2 <= this.zzo) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzef.zzd(z);
        this.zzr += i2;
    }

    public final synchronized boolean zzx() {
        return this.zzv;
    }

    public final synchronized boolean zzy(boolean z) {
        boolean z2 = true;
        if (zzL()) {
            if (((zzvx) this.zzc.zza(this.zzp + this.zzr)).zza != this.zzg) {
                return true;
            }
            return zzM(zzC(this.zzr));
        }
        if (!z && !this.zzv) {
            zzam zzamVar = this.zzz;
            if (zzamVar == null) {
                z2 = false;
            } else if (zzamVar == this.zzg) {
                return false;
            }
        }
        return z2;
    }

    public final synchronized boolean zzz(int i2) {
        zzK();
        int i3 = this.zzp;
        if (i2 >= i3 && i2 <= this.zzo + i3) {
            this.zzs = Long.MIN_VALUE;
            this.zzr = i2 - i3;
            return true;
        }
        return false;
    }

    private final long zzG(int i2) {
        long j2 = this.zzt;
        long j3 = Long.MIN_VALUE;
        if (i2 != 0) {
            int zzC = zzC(i2 - 1);
            for (int i3 = 0; i3 < i2; i3++) {
                j3 = Math.max(j3, this.zzm[zzC]);
                if ((this.zzl[zzC] & 1) != 0) {
                    break;
                }
                zzC--;
                if (zzC == -1) {
                    zzC = this.zzh - 1;
                }
            }
        }
        this.zzt = Math.max(j2, j3);
        this.zzo -= i2;
        int i4 = this.zzp + i2;
        this.zzp = i4;
        int i5 = this.zzq + i2;
        this.zzq = i5;
        int i6 = this.zzh;
        if (i5 >= i6) {
            this.zzq = i5 - i6;
        }
        int i7 = this.zzr - i2;
        this.zzr = i7;
        if (i7 < 0) {
            this.zzr = 0;
        }
        this.zzc.zze(i4);
        if (this.zzo != 0) {
            return this.zzj[this.zzq];
        }
        int i8 = this.zzq;
        if (i8 == 0) {
            i8 = this.zzh;
        }
        return this.zzj[i8 - 1] + this.zzk[r12];
    }
}
